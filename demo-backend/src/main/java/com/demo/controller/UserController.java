package com.demo.controller;

import com.demo.common.response.BaseResponse;
import com.demo.common.util.ResultUtils;
import com.demo.entity.User;
import com.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public BaseResponse<List<User>> listUsers() {
        return ResultUtils.success(userService.listUsers());
    }
}
