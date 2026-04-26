package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Booking;
import com.jafeth.cinemaapi.entity.Room;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.BookingRepository;
import com.jafeth.cinemaapi.repository.CustomerRepository;
import com.jafeth.cinemaapi.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private static final Logger logger = LoggerFactory.getLogger(BookingService.class);

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;
    private final CurrencyService currencyService;


    //Constructor injection av repositories och service
    public BookingService(BookingRepository bookingRepository,
                          CustomerRepository customerRepository,
                          RoomRepository roomRepository,
                          CurrencyService currencyService) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.roomRepository = roomRepository;
        this.currencyService = currencyService;
    }
    //Hämtar alla bokningar som tillhör en kund
    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }
    public Booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id " + bookingId));
    }

    //Tar bort en bokning efter id
    public void deleteBooking(Long bookingId) {
        Booking booking = getBookingById(bookingId);
        bookingRepository.delete(booking);
    }

    public Booking createBooking(Booking booking) {
        if (!customerRepository.existsById(booking.getCustomerId())) {
            throw new ResourceNotFoundException("Customer not found with id " + booking.getCustomerId());
        }

        Room room = roomRepository.findById(booking.getRoomId()) // Hämtar rummet som gäller
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id " + booking.getRoomId()));

        // Kontrollerar att antal gäster inte överstiger rummets kapacitet
        if (booking.getNumberOfGuests() > room.getMaxGuests()) {
            throw new IllegalArgumentException("Number of guests exceeds room capacity");
        }

        double sekPrice = calculateBookingPrice(room, booking.getNumberOfGuests());
        booking.setTotalPriceSek(sekPrice);
        booking.setTotalPriceUsd(currencyService.sekToUsd(sekPrice));
        booking.setActive(true);

        Booking saved = bookingRepository.save(booking);
        logger.info("user/admin created booking {}", saved.getId());
        return saved;
    }

    // Uppdaterar vissa fält på en befintlig bokning
    public Booking updateBooking(Long bookingId, Booking patchData) {
        Booking existing = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + bookingId));

        if (patchData.getBookingDate() != null) {
            existing.setBookingDate(patchData.getBookingDate());
        }
        if (patchData.getTechnicalEquipment() != null) {
            existing.setTechnicalEquipment(patchData.getTechnicalEquipment());
        }

        Booking saved = bookingRepository.save(existing);
        logger.info("user/admin updated booking {}", saved.getId());
        return saved;
    }

    private double calculateBookingPrice(Room room, int guests) {
        return 2000 + (guests * 50.0) + (room.getMaxGuests() * 2.0);
    }
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}