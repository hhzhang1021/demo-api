package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    @Autowired
    private AiService aiService;

    @PostMapping("/chat")
    public Result<String> chat(@RequestBody Map<String, String> request) {
        try {
            String userMessage = request.get("message");
            String aiResponse = aiService.chatWithAI(userMessage);
            return Result.success(aiResponse);
        } catch (Exception e) {
            return Result.error(500, "AI服务调用失败: " + e.getMessage());
        }
    }
}