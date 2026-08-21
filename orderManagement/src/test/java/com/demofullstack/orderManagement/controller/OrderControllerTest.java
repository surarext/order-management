package com.demofullstack.orderManagement.controller;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.demofullstack.orderManagement.dto.ResponseOrderDetailsDto;
import com.demofullstack.orderManagement.service.OrderDetailsService;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderDetailsService orderDetailsService;

    @Test
    void testPostOrderDetails() throws Exception {

        String requestJson = """
                {
                    "customerName": "John",
                    "amount": 5000.0,
                    "product": "Laptop"
                }
                """;

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(content().string("successfully added"));

        verify(orderDetailsService, times(1))
                .addDetails(org.mockito.ArgumentMatchers.any());
    }

    @Test
    void testGetAllOrders() throws Exception {

        ResponseOrderDetailsDto order1 = new ResponseOrderDetailsDto();
        order1.setCustomerName("John");
        order1.setAmount(5000.0);
        order1.setProduct("Laptop");

        ResponseOrderDetailsDto order2 = new ResponseOrderDetailsDto();
        order2.setCustomerName("David");
        order2.setAmount(3000.0);
        order2.setProduct("Mobile");

        List<ResponseOrderDetailsDto> orders =
                Arrays.asList(order1, order2);

        when(orderDetailsService.getAll()).thenReturn(orders);

        mockMvc.perform(get("/allorders"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [
                            {
                                "customerName": "John",
                                "amount": 5000.0,
                                "product": "Laptop"
                            },
                            {
                                "customerName": "David",
                                "amount": 3000.0,
                                "product": "Mobile"
                            }
                        ]
                        """));

        verify(orderDetailsService, times(1)).getAll();
    }
}