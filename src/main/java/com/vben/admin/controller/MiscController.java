package com.vben.admin.controller;

import com.vben.admin.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Miscellaneous", description = "Other endpoints")
public class MiscController {

    @PostMapping("/upload")
    @Operation(summary = "Upload file", description = "Upload file and get file URL")
    public ApiResponse<UploadResponse> uploadFile(@RequestParam("file") MultipartFile file,
                                                 @RequestHeader("Authorization") String authorization) {
        try {
            // Mock upload response
            UploadResponse response = new UploadResponse();
            response.setUrl("https://unpkg.com/@vbenjs/static-source@0.1.7/source/logo-v1.webp");
            return ApiResponse.success(response);
        } catch (Exception e) {
            return ApiResponse.error("Unauthorized Exception");
        }
    }

    @GetMapping("/demo/bigint")
    @Operation(summary = "Get big integer demo data", description = "Demonstrate handling of big integers in JSON")
    public ResponseEntity<String> getBigIntDemo(@RequestHeader("Authorization") String authorization) {
        try {
            String jsonResponse = """
                {
                    "code": 0,
                    "message": "success",
                    "data": [
                        {
                            "id": "123456789012345678901234567890123456789012345678901234567890",
                            "name": "John Doe",
                            "age": 30,
                            "email": "john-doe@demo.com"
                        },
                        {
                            "id": "987654321098765432109876543210987654321098765432109876543210",
                            "name": "Jane Smith",
                            "age": 25,
                            "email": "jane@demo.com"
                        }
                    ]
                }
                """;
            
            return ResponseEntity.ok()
                    .header("Content-Type", "application/json")
                    .body(jsonResponse);
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }

    @GetMapping("/status")
    @Operation(summary = "Test status endpoint", description = "Test endpoint that returns specified HTTP status code")
    public ResponseEntity<ApiResponse<String>> testStatus(@RequestParam int status) {
        return ResponseEntity.status(status)
                .body(ApiResponse.error(String.valueOf(status)));
    }

    @GetMapping("/test")
    @Operation(summary = "Test GET endpoint", description = "Simple test GET endpoint")
    public ResponseEntity<String> testGet() {
        return ResponseEntity.ok("Test get handler");
    }

    @PostMapping("/test")
    @Operation(summary = "Test POST endpoint", description = "Simple test POST endpoint")
    public ResponseEntity<String> testPost() {
        return ResponseEntity.ok("Test post handler");
    }
}

@Data
class UploadResponse {
    private String url;
}
