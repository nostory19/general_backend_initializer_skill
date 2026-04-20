package com.demo.controller;

import com.demo.common.response.BaseResponse;
import com.demo.common.util.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public BaseResponse<String> health() {
        return ResultUtils.success("ok");
    }
}
