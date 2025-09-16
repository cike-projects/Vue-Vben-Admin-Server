package com.vben.admin.service;

import com.vben.admin.entity.Department;
import com.vben.admin.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final Faker faker = new Faker();

    public List<Department> getAllDepartments() {
        // For demo purposes, generate mock data
        return generateMockDepartments();
    }

    public void createDepartment(Department department) {
        // Simulate delay
        try {
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Implementation would save to database
    }

    public void updateDepartment(String id, Department department) {
        // Simulate delay
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Implementation would update in database
    }

    public void deleteDepartment(String id) {
        // Simulate delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Implementation would delete from database
    }

    private List<Department> generateMockDepartments() {
        List<Department> departments = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        for (int i = 0; i < 10; i++) {
            Department dept = new Department();
            dept.setId(UUID.randomUUID().toString());
            dept.setParentId("0");
            dept.setName(faker.company().department());
            dept.setStatus(faker.random().nextInt(0, 2));
            dept.setCreateTime(LocalDateTime.parse(
                faker.date().between(
                    java.time.LocalDate.of(2021, 1, 1),
                    java.time.LocalDate.of(2022, 12, 31)
                ).toString() + " 00:00:00", 
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            ));
            dept.setRemark(faker.lorem().sentence());

            // Add children departments randomly
            if (faker.bool().bool()) {
                List<Department> children = new ArrayList<>();
                int childCount = faker.random().nextInt(1, 6);
                for (int j = 0; j < childCount; j++) {
                    Department child = new Department();
                    child.setId(UUID.randomUUID().toString());
                    child.setParentId(dept.getId());
                    child.setName(faker.company().department());
                    child.setStatus(faker.random().nextInt(0, 2));
                    child.setCreateTime(LocalDateTime.parse(
                        faker.date().between(
                            java.time.LocalDate.of(2023, 1, 1),
                            java.time.LocalDate.of(2023, 12, 31)
                        ).toString() + " 00:00:00",
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                    ));
                    child.setRemark(faker.lorem().sentence());
                    children.add(child);
                }
                dept.setChildren(children);
            }

            departments.add(dept);
        }

        return departments;
    }
}
