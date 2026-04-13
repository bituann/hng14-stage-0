package com.bituan.hng14_stage_0.controller;

import com.bituan.hng14_stage_0.model.ApiResponse;
import com.bituan.hng14_stage_0.service.GenderizeApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class GenderizeApiController {

    private final GenderizeApiService genderizeApiService;

    @GetMapping("/classify")
    public ResponseEntity<ApiResponse> classifyName (@RequestParam String name) {

        ApiResponse result = new ApiResponse("success", genderizeApiService.classifyName(name));

        System.out.println("Result: " + result.getData());
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
