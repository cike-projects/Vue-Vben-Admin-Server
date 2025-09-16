package com.vben.admin.controller;

import com.vben.admin.common.response.ApiResponse;
import com.vben.admin.common.response.PageResponse;
import com.vben.admin.entity.Department;
import com.vben.admin.entity.Role;
import com.vben.admin.repository.RoleRepository;
import com.vben.admin.service.DepartmentService;
import com.vben.admin.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/system")
@RequiredArgsConstructor
@Tag(name = "System Management", description = "System management related endpoints")
public class SystemController {

    private final DepartmentService departmentService;
    private final MenuService menuService;
    private final RoleRepository roleRepository;
    private final Faker faker = new Faker();

    // Menu endpoints
    @GetMapping("/menu/list")
    @Operation(summary = "Get menu list", description = "Get system menu list for management")
    public ApiResponse<List<Map<String, Object>>> getMenuList(@RequestHeader("Authorization") String authorization) {
        try {
            List<Map<String, Object>> menuList = menuService.getSystemMenuList();
            return ApiResponse.success(menuList);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    @GetMapping("/menu/name-exists")
    @Operation(summary = "Check if menu name exists", description = "Check if a menu name already exists")
    public ApiResponse<Boolean> checkMenuNameExists(@RequestParam String name, 
                                                   @RequestParam(required = false) String id,
                                                   @RequestHeader("Authorization") String authorization) {
        try {
            boolean exists = menuService.isNameExists(name, id);
            return ApiResponse.success(exists);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    @GetMapping("/menu/path-exists")
    @Operation(summary = "Check if menu path exists", description = "Check if a menu path already exists")
    public ApiResponse<Boolean> checkMenuPathExists(@RequestParam String path,
                                                   @RequestParam(required = false) String id,
                                                   @RequestHeader("Authorization") String authorization) {
        try {
            boolean exists = menuService.isPathExists(path, id);
            return ApiResponse.success(exists);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    // Department endpoints
    @GetMapping("/dept/list")
    @Operation(summary = "Get department list", description = "Get department list with tree structure")
    public ApiResponse<List<Department>> getDepartmentList(@RequestHeader("Authorization") String authorization) {
        try {
            List<Department> departments = departmentService.getAllDepartments();
            return ApiResponse.success(departments);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    @PostMapping("/dept")
    @Operation(summary = "Create department", description = "Create a new department")
    public ApiResponse<Object> createDepartment(@RequestBody Department department,
                                               @RequestHeader("Authorization") String authorization) {
        try {
            departmentService.createDepartment(department);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    @PutMapping("/dept/{id}")
    @Operation(summary = "Update department", description = "Update an existing department")
    public ApiResponse<Object> updateDepartment(@PathVariable String id,
                                               @RequestBody Department department,
                                               @RequestHeader("Authorization") String authorization) {
        try {
            departmentService.updateDepartment(id, department);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    @DeleteMapping("/dept/{id}")
    @Operation(summary = "Delete department", description = "Delete an existing department")
    public ApiResponse<Object> deleteDepartment(@PathVariable String id,
                                               @RequestHeader("Authorization") String authorization) {
        try {
            departmentService.deleteDepartment(id);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    // Role endpoints
    @GetMapping("/role/list")
    @Operation(summary = "Get role list", description = "Get paginated role list with filtering")
    public PageResponse<Role> getRoleList(@RequestParam(defaultValue = "1") int page,
                                         @RequestParam(defaultValue = "20") int pageSize,
                                         @RequestParam(required = false) String name,
                                         @RequestParam(required = false) String id,
                                         @RequestParam(required = false) String remark,
                                         @RequestParam(required = false) String startTime,
                                         @RequestParam(required = false) String endTime,
                                         @RequestParam(required = false) Integer status,
                                         @RequestHeader("Authorization") String authorization) {
        try {
            // Generate mock data for demo
            List<Role> mockRoles = generateMockRoles(100);
            
            // Apply filters (simplified for demo)
            List<Role> filteredRoles = mockRoles.stream()
                .filter(role -> name == null || role.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(role -> id == null || role.getId().toLowerCase().contains(id.toLowerCase()))
                .filter(role -> remark == null || (role.getRemark() != null && role.getRemark().toLowerCase().contains(remark.toLowerCase())))
                .filter(role -> status == null || role.getStatus().equals(status))
                .toList();

            // Apply pagination
            int start = (page - 1) * pageSize;
            int end = Math.min(start + pageSize, filteredRoles.size());
            List<Role> paginatedRoles = filteredRoles.subList(start, end);

            return PageResponse.success(paginatedRoles, (long) filteredRoles.size());
        } catch (Exception e) {
            return PageResponse.success(List.of(), 0L);
        }
    }

    private List<Role> generateMockRoles(int count) {
        List<Role> roles = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        for (int i = 0; i < count; i++) {
            Role role = new Role();
            role.setId(UUID.randomUUID().toString());
            role.setName(faker.commerce().productName());
            role.setStatus(faker.random().nextInt(0, 2));
            role.setCreateTime(LocalDateTime.parse(
                faker.date().between(
                    java.time.LocalDate.of(2022, 1, 1),
                    java.time.LocalDate.of(2025, 1, 1)
                ).toString() + " 00:00:00",
                formatter
            ));
            role.setPermissions(List.of(1, 2, 201, 202)); // Mock permissions
            role.setRemark(faker.lorem().sentence());
            roles.add(role);
        }

        return roles;
    }
}
