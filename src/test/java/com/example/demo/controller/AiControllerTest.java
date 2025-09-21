package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.service.AiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class AiControllerTest {

    private MockMvc mockMvc;

    @Mock
    private AiService aiService;

    @InjectMocks
    private AiController aiController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(aiController).build();
    }

    @Test
    public void testChatSuccess() throws Exception {
        // 准备测试数据
        String userMessage = "Hello!";
        String aiResponse = "Hi there! How can I help you?";

        Map<String, String> request = new HashMap<>();
        request.put("message", userMessage);

        // 模拟服务层返回
        when(aiService.chatWithAI(anyString())).thenReturn(aiResponse);

        // 执行测试
        mockMvc.perform(post("/api/ai/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"message\":\"Hello!\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("success"))
                .andExpect(jsonPath("$.data").value(aiResponse));
    }

    @Test
    public void testChatError() throws Exception {
        // 准备测试数据
        String userMessage = "Hello!";
        String errorMessage = "API调用失败";

        // 模拟服务层抛出异常
        when(aiService.chatWithAI(anyString())).thenThrow(new RuntimeException(errorMessage));

        // 执行测试
        mockMvc.perform(post("/api/ai/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"message\":\"Hello!\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("AI服务调用失败: " + errorMessage))
                .andExpect(jsonPath("$.data").value((String) null));
    }
}