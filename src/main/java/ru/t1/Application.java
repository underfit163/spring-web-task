package ru.t1;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.t1.dto.ProductDto;
import ru.t1.dto.UserDto;
import ru.t1.model.Product;
import ru.t1.model.ProductType;
import ru.t1.service.ProductService;
import ru.t1.service.UserService;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@SpringBootApplication
public class Application implements CommandLineRunner {

    private final UserService userService;
    private final ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("\n========== ЗАПУСК ОПЕРАЦИЙ ==========\n");

        // 1. Создание
        UserDto alice = userService.createUser("alice");
        UserDto bob = userService.createUser("bob");
        System.out.printf("Созданы: %s, %s%n", alice, bob);

        // 2. Получение по ID
        System.out.println("Пользователь с ID 1: " + userService.getUserById(1L));

        // 3. Все пользователи
        List<UserDto> allUsers = userService.getAllUsers();
        System.out.println("Все пользователи: " + allUsers);

        // 4. Обновление
        alice.setUsername("alice_wonderland");
        UserDto updated = userService.updateUser(alice);
        System.out.println("Обновлён: " + updated);

        // 5. Поиск по шаблону
        List<UserDto> found = userService.searchUsers("alice");
        System.out.println("Найдено по 'alice': " + found);

        // 6. Удаление
        boolean deleted = userService.deleteUser(bob.getId());
        System.out.printf("Удалён пользователь с ID %s: %s%n", bob.getId(), deleted);

        // 7. Финальный список
        System.out.println("Финальные пользователи: " + userService.getAllUsers());

        UserDto user = userService.createUser("john_doe");

        ProductDto account = new ProductDto(null,
                        "ACC-001",
                        new BigDecimal("10000.00"),
                        ProductType.ACCOUNT,
                        user.getId());
        productService.saveProduct(account);

        ProductDto card = new ProductDto();
        card.setAccountNumber("CARD-001");
        card.setBalance(new BigDecimal("5000.00"));
        card.setProductType(ProductType.CARD);
        card.setUserId(user.getId());
        productService.saveProduct(card);

        System.out.println("Продукты пользователя: " + productService.getProductsByUserId(user.getId()));

        System.out.println("\n========== КОНЕЦ ==========\n");
    }
}