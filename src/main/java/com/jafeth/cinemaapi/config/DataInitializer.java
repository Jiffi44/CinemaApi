package com.jafeth.cinemaapi.config;

import com.jafeth.cinemaapi.entity.*;
import com.jafeth.cinemaapi.repository.*;
import com.jafeth.cinemaapi.service.CurrencyService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    //repositorys för att hantera databasen.
    private final AppUserRepository UserRepository;
    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final MovieRepository movieRepository;
    private final RoomRepository roomRepository;
    private final ScreeningRepository screeningRepository;
    private final BookingRepository bookingRepository;
    private final TicketRepository ticketRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrencyService currencyService;

    //konstruktor
    public DataInitializer(AppUserRepository UserRepository,
                           CustomerRepository customerRepository,
                           AddressRepository addressRepository,
                           MovieRepository movieRepository,
                           RoomRepository roomRepository,
                           ScreeningRepository screeningRepository,
                           BookingRepository bookingRepository,
                           TicketRepository ticketRepository,
                           PasswordEncoder passwordEncoder,
                           CurrencyService currencyService) {
        this.UserRepository = UserRepository;
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
        this.movieRepository = movieRepository;
        this.roomRepository = roomRepository;
        this.screeningRepository = screeningRepository;
        this.bookingRepository = bookingRepository;
        this.ticketRepository = ticketRepository;
        this.passwordEncoder = passwordEncoder;
        this.currencyService = currencyService;
    }

    //körs vid uppstart
    @Override
    public void run(String... args) {
        seedUsers();
        seedCinemaData();
    }

    private void seedUsers() {
        if (UserRepository.findByUsername("admin").isEmpty()) {
            UserRepository.save(new AppUser(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    Role.ROLE_ADMIN
            ));
        }

        if (UserRepository.findByUsername("user").isEmpty()) {
            UserRepository.save(new AppUser(
                    "user",
                    passwordEncoder.encode("user123"),
                    Role.ROLE_USER
            ));
        }
    }

    private void seedCinemaData() {
        if (customerRepository.count() > 0) {
            return;
        }

        //skapar kunder
        Customer c1 = customerRepository.save(new Customer("19950101-1111", "Johan12", "Johan Andersson"));
        Customer c2 = customerRepository.save(new Customer("19960202-2222", "tj1", "Theo James"));
        Customer c3 = customerRepository.save(new Customer("19970303-3333", "Hanna", "Hanna Davidson"));
        Customer c4 = customerRepository.save(new Customer("19980404-4444", "david8", "David Smör"));
        Customer c5 = customerRepository.save(new Customer("20060706-9999", "Kris9", "Kris Sala"));

        //kopplar adress till kund
        addressRepository.save(new Address("Eskilstunagatan 9", "12345", "Eskilstuna", c1));
        addressRepository.save(new Address("Bondegatan 1", "13456", "Stockholm", c2));
        addressRepository.save(new Address("Stenbyvägen 2", "36578", "Eskilstuna", c3));
        addressRepository.save(new Address("Kalasgatan 8", "44444", "Uppsala", c4));
        addressRepository.save(new Address("Laandlag 89", "47689", "Antwerpen", c5));


        //skapar filmer
        Movie m1 = movieRepository.save(new Movie("Sinners", "Thriller", 150, 10));
        Movie m2 = movieRepository.save(new Movie("SpiderMan", "Action", 160, 11));
        Movie m3 = movieRepository.save(new Movie("Interstellar", "Sci-Fi", 170, 11));
        Movie m4 = movieRepository.save(new Movie("Avengers", "Action", 120, 9));
        Movie m5 = movieRepository.save(new Movie("Toy Story 3", "Animation", 194, 10));

        //skapar bio salonger
        Room r1 = roomRepository.save(new Room("Salong 1", 120, "Projektor, ljudsystem"));
        Room r2 = roomRepository.save(new Room("Salong 2", 80, "Projektor, ljudsystem"));
        Room r3 = roomRepository.save(new Room("VIP salongen", 40, "Projektor, premiumljud, scenbelysning"));

        //skapar filmvisningar
        Screening s1 = screeningRepository.save(new Screening(m1.getId(), r1.getId(),
                LocalDateTime.now().plusDays(1).withHour(19).withMinute(0), 145.0));
        Screening s2 = screeningRepository.save(new Screening(m2.getId(), r2.getId(),
                LocalDateTime.now().plusDays(2).withHour(20).withMinute(0), 155.0));
        screeningRepository.save(new Screening(m3.getId(), r1.getId(),
                LocalDateTime.now().plusDays(3).withHour(18).withMinute(30), 150.0));
        screeningRepository.save(new Screening(m4.getId(), r3.getId(),
                LocalDateTime.now().plusDays(1).withHour(14).withMinute(0), 95.0));
        screeningRepository.save(new Screening(m5.getId(), r2.getId(),
                LocalDateTime.now().plusDays(4).withHour(21).withMinute(0), 135.0));

        //beräknar pris
        double b1Sek = 2000 + (50 * 50.0) + (r1.getMaxGuests() * 2.0);
        double b2Sek = 2000 + (20 * 50.0) + (r3.getMaxGuests() * 2.0);

        //skapar bokningar
        bookingRepository.save(new Booking(c1.getId(), r1.getId(), 50, "Inception",
                LocalDate.now().plusDays(7), "Extra mikrofon", b1Sek, currencyService.sekToUsd(b1Sek), true));

        bookingRepository.save(new Booking(c2.getId(), r3.getId(), 20, "Egen talare",
                LocalDate.now().plusDays(10), "Scenljus och headset", b2Sek, currencyService.sekToUsd(b2Sek), true));

        //skapar biljetter
        ticketRepository.save(new Ticket(c1.getId(), s1.getId(), s1.getTicketPriceSek()));
        ticketRepository.save(new Ticket(c2.getId(), s2.getId(), s2.getTicketPriceSek()));
    }
}