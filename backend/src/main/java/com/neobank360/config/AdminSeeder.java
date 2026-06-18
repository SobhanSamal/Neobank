package com.neobank360.config;

import com.neobank360.entity.User;
import com.neobank360.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public AdminSeeder(
            UserRepository userRepository,
            BCryptPasswordEncoder encoder
    ) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {

        createAdminIfNotExists(
                "System",
                "AdminOne",
                "admin1@neobank.com"
        );

        createAdminIfNotExists(
                "System",
                "AdminTwo",
                "admin2@neobank.com"
        );

        createAdminIfNotExists(
                "System",
                "AdminThree",
                "admin3@neobank.com"
        );
    }

    private void createAdminIfNotExists(
            String firstName,
            String lastName,
            String email
    ) {

        if (userRepository.existsByEmail(email)) {
            return; // ✅ Prevent duplicate admins
        }

        User admin = new User();
        admin.setFirstName(firstName);
        admin.setLastName(lastName);
        admin.setEmail(email);
        admin.setUsername(email);
        admin.setPassword(encoder.encode("Admin@123"));
        admin.setRole("ADMIN");
        admin.setBalance(0.0);

        userRepository.save(admin);
    }
}