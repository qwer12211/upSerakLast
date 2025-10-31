package com.example.pw4.controller;

import com.example.pw4.dto.ProductDto;
import com.example.pw4.dto.CategoryDto;
import com.example.pw4.dto.BrandDto;
import com.example.pw4.dto.OrderDto;
import com.example.pw4.dto.UserDto;
import com.example.pw4.dto.RoleDto;
import com.example.pw4.dto.UserResponseDto;
import com.example.pw4.dto.RoleResponseDto;
import com.example.pw4.exception.ResourceNotFoundException;
import com.example.pw4.model.Product;
import com.example.pw4.model.Category;
import com.example.pw4.model.Brand;
import com.example.pw4.model.Order;
import com.example.pw4.model.User;
import com.example.pw4.model.Role;
import com.example.pw4.service.ProductService;
import com.example.pw4.service.CategoryService;
import com.example.pw4.service.BrandService;
import com.example.pw4.service.OrderService;
import com.example.pw4.service.UserService;
import com.example.pw4.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@RestController
@RequestMapping("/api")
@Tag(name = "E-Commerce API", description = "REST API для интернет-магазина бытовой техники")
public class ApiController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private BrandService brandService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    // Асинхронный executor для улучшения производительности
    private final Executor asyncExecutor = Executors.newFixedThreadPool(10);

    // Health check endpoint
    @GetMapping("/health")
    @Operation(summary = "Проверка работоспособности API", description = "Возвращает статус API")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "API работает корректно")
    })
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "E-Commerce API is running");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(response);
    }

    // ==================== PRODUCTS API ====================

    @GetMapping("/products")
    @Operation(summary = "Получить все товары", description = "Возвращает список товаров с пагинацией")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список товаров получен успешно")
    })
    public CompletableFuture<ResponseEntity<Page<ProductDto>>> getProducts(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        return CompletableFuture.supplyAsync(() -> {
            Pageable pageable = PageRequest.of(page, size);
            // Здесь нужно будет добавить пагинацию в ProductService
            return ResponseEntity.ok(Page.empty());
        }, asyncExecutor);
    }

    @GetMapping("/products/{id}")
    @Operation(summary = "Получить товар по ID", description = "Возвращает информацию о товаре")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Товар найден"),
            @ApiResponse(responseCode = "404", description = "Товар не найден")
    })
    public ResponseEntity<ProductDto> getProduct(@PathVariable Long id) {
        ProductDto product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @PostMapping("/products")
    @Operation(summary = "Создать новый товар", description = "Создает новый товар с валидацией данных")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Товар создан успешно"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody ProductDto productDto) {
        ProductDto createdProduct = productService.createProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @PutMapping("/products/{id}")
    @Operation(summary = "Обновить товар", description = "Обновляет информацию о товаре")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Товар обновлен успешно"),
            @ApiResponse(responseCode = "404", description = "Товар не найден"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<ProductDto> updateProduct(
            @Parameter(description = "ID товара") @PathVariable Long id,
            @Valid @RequestBody ProductDto productDto) {
        ProductDto updatedProduct = productService.updateProduct(id, productDto);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/products/{id}")
    @Operation(summary = "Удалить товар", description = "Логически удаляет товар")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Товар удален успешно"),
            @ApiResponse(responseCode = "404", description = "Товар не найден")
    })
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/products/search")
    @Operation(summary = "Поиск товаров", description = "Выполняет поиск товаров по названию")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Результаты поиска получены успешно")
    })
    public ResponseEntity<Page<ProductDto>> searchProducts(
            @Parameter(description = "Поисковый запрос") @RequestParam String query,
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        // Здесь нужно будет добавить пагинацию в ProductService
        return ResponseEntity.ok(Page.empty());
    }

    // ==================== CATEGORIES API ====================

    @GetMapping("/categories")
    @Operation(summary = "Получить все категории", description = "Возвращает список категорий")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список категорий получен успешно")
    })
    public ResponseEntity<Page<CategoryDto>> getCategories(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        // Здесь нужно будет добавить пагинацию в CategoryService
        return ResponseEntity.ok(Page.empty());
    }

    @GetMapping("/categories/{id}")
    @Operation(summary = "Получить категорию по ID", description = "Возвращает информацию о категории")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Категория найдена"),
            @ApiResponse(responseCode = "404", description = "Категория не найдена")
    })
    public ResponseEntity<CategoryDto> getCategory(@PathVariable Long id) {
        CategoryDto category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    @PostMapping("/categories")
    @Operation(summary = "Создать новую категорию", description = "Создает новую категорию с валидацией данных")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Категория создана успешно"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
        CategoryDto createdCategory = categoryService.createCategory(categoryDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @PutMapping("/categories/{id}")
    @Operation(summary = "Обновить категорию", description = "Обновляет информацию о категории")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Категория обновлена успешно"),
            @ApiResponse(responseCode = "404", description = "Категория не найдена"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<CategoryDto> updateCategory(
            @Parameter(description = "ID категории") @PathVariable Long id,
            @Valid @RequestBody CategoryDto categoryDto) {
        CategoryDto updatedCategory = categoryService.updateCategory(id, categoryDto);
        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/categories/{id}")
    @Operation(summary = "Удалить категорию", description = "Логически удаляет категорию")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Категория удалена успешно"),
            @ApiResponse(responseCode = "404", description = "Категория не найдена")
    })
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== BRANDS API ====================

    @GetMapping("/brands")
    @Operation(summary = "Получить все бренды", description = "Возвращает список брендов")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список брендов получен успешно")
    })
    public ResponseEntity<Page<BrandDto>> getBrands(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        // Здесь нужно будет добавить пагинацию в BrandService
        return ResponseEntity.ok(Page.empty());
    }

    @GetMapping("/brands/{id}")
    @Operation(summary = "Получить бренд по ID", description = "Возвращает информацию о бренде")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бренд найден"),
            @ApiResponse(responseCode = "404", description = "Бренд не найден")
    })
    public ResponseEntity<BrandDto> getBrand(@PathVariable Long id) {
        BrandDto brand = brandService.getBrandById(id);
        return ResponseEntity.ok(brand);
    }

    @PostMapping("/brands")
    @Operation(summary = "Создать новый бренд", description = "Создает новый бренд с валидацией данных")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Бренд создан успешно"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<BrandDto> createBrand(@Valid @RequestBody BrandDto brandDto) {
        BrandDto createdBrand = brandService.createBrand(brandDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBrand);
    }

    @PutMapping("/brands/{id}")
    @Operation(summary = "Обновить бренд", description = "Обновляет информацию о бренде")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бренд обновлен успешно"),
            @ApiResponse(responseCode = "404", description = "Бренд не найден"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<BrandDto> updateBrand(
            @Parameter(description = "ID бренда") @PathVariable Long id,
            @Valid @RequestBody BrandDto brandDto) {
        BrandDto updatedBrand = brandService.updateBrand(id, brandDto);
        return ResponseEntity.ok(updatedBrand);
    }

    @DeleteMapping("/brands/{id}")
    @Operation(summary = "Удалить бренд", description = "Логически удаляет бренд")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Бренд удален успешно"),
            @ApiResponse(responseCode = "404", description = "Бренд не найден")
    })
    public ResponseEntity<Void> deleteBrand(@PathVariable Long id) {
        brandService.deleteBrand(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== ORDERS API ====================

    @GetMapping("/orders")
    @Operation(summary = "Получить все заказы", description = "Возвращает список заказов")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список заказов получен успешно")
    })
    public ResponseEntity<Page<OrderDto>> getOrders(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        // Здесь нужно будет добавить пагинацию в OrderService
        return ResponseEntity.ok(Page.empty());
    }

    @GetMapping("/orders/{id}")
    @Operation(summary = "Получить заказ по ID", description = "Возвращает информацию о заказе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Заказ найден"),
            @ApiResponse(responseCode = "404", description = "Заказ не найден")
    })
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id) {
        OrderDto order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/orders")
    @Operation(summary = "Создать новый заказ", description = "Создает новый заказ с валидацией данных")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Заказ создан успешно"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<OrderDto> createOrder(@Valid @RequestBody OrderDto orderDto) {
        OrderDto createdOrder = orderService.createOrder(orderDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    @PutMapping("/orders/{id}")
    @Operation(summary = "Обновить заказ", description = "Обновляет информацию о заказе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Заказ обновлен успешно"),
            @ApiResponse(responseCode = "404", description = "Заказ не найден"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<OrderDto> updateOrder(
            @Parameter(description = "ID заказа") @PathVariable Long id,
            @Valid @RequestBody OrderDto orderDto) {
        OrderDto updatedOrder = orderService.updateOrder(id, orderDto);
        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/orders/{id}")
    @Operation(summary = "Удалить заказ", description = "Логически удаляет заказ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Заказ удален успешно"),
            @ApiResponse(responseCode = "404", description = "Заказ не найден")
    })
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== USERS API ====================

    @GetMapping("/users")
    @Operation(summary = "Получить всех пользователей", description = "Возвращает список пользователей с пагинацией")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список пользователей получен успешно")
    })
    public ResponseEntity<Page<UserResponseDto>> getUsers(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        // Здесь нужно будет добавить пагинацию в UserService
        return ResponseEntity.ok(Page.empty());
    }

    @GetMapping("/users/{id}")
    @Operation(summary = "Получить пользователя по ID", description = "Возвращает информацию о пользователе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пользователь найден"),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден")
    })
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Long id) {
        UserResponseDto user = userService.getUserById(id);
        if (user == null) {
            throw new ResourceNotFoundException("Пользователь с ID " + id + " не найден");
        }
        return ResponseEntity.ok(user);
    }

    // ==================== ROLES API ====================

    @GetMapping("/roles")
    @Operation(summary = "Получить все роли", description = "Возвращает список ролей")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список ролей получен успешно")
    })
    public ResponseEntity<Page<RoleResponseDto>> getRoles(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Role> rolesPage = roleService.findAll(pageable);
        Page<RoleResponseDto> dtoPage = rolesPage.map(r -> new RoleResponseDto(r.getId(), r.getRoleName()));
        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/roles/{id}")
    @Operation(summary = "Получить роль по ID", description = "Возвращает информацию о роли")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Роль найдена"),
            @ApiResponse(responseCode = "404", description = "Роль не найдена")
    })
    public ResponseEntity<RoleResponseDto> getRole(@PathVariable Long id) {
        RoleResponseDto role = roleService.getRoleById(id);
        if (role == null) {
            throw new ResourceNotFoundException("Роль с ID " + id + " не найдена");
        }
        return ResponseEntity.ok(role);
    }

    @PostMapping("/roles")
    @Operation(summary = "Создать новую роль", description = "Создает новую роль с валидацией данных")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Роль создана успешно"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<RoleResponseDto> createRole(@Valid @RequestBody RoleDto roleDto) {
        Role role = new Role();
        role.setRoleName(roleDto.getRoleName());
        roleService.save(role);
        RoleResponseDto response = new RoleResponseDto(role.getId(), role.getRoleName());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/roles/{id}")
    @Operation(summary = "Обновить роль", description = "Обновляет информацию о роли по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Роль обновлена успешно"),
            @ApiResponse(responseCode = "404", description = "Роль не найдена"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации данных")
    })
    public ResponseEntity<RoleResponseDto> updateRole(
            @Parameter(description = "ID роли") @PathVariable Long id,
            @Valid @RequestBody RoleDto roleDto) {
        Role existing = roleService.findById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Роль не найдена с id: " + id);
        }
        existing.setRoleName(roleDto.getRoleName());
        roleService.update(id, existing);
        RoleResponseDto response = new RoleResponseDto(existing.getId(), existing.getRoleName());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/roles/{id}")
    @Operation(summary = "Удалить роль", description = "Удаляет роль по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Роль удалена успешно"),
            @ApiResponse(responseCode = "404", description = "Роль не найдена")
    })
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        Role existing = roleService.findById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Роль не найдена с id: " + id);
        }
        roleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}