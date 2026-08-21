package com.demofullstack.orderManagement.serviceTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demofullstack.orderManagement.dto.OrderDetailsDto;
import com.demofullstack.orderManagement.dto.ResponseOrderDetailsDto;
import com.demofullstack.orderManagement.model.OrderDetails;
import com.demofullstack.orderManagement.repository.OrderRepo;
import com.demofullstack.orderManagement.service.OrderDetailsService;

@ExtendWith(MockitoExtension.class)
class OrderDetailsServiceTest {

    @Mock
    private OrderRepo orderRepo;

    @InjectMocks
    private OrderDetailsService orderDetailsService;

    private OrderDetailsDto request;

    @BeforeEach
    void setUp() {

        request = new OrderDetailsDto();

        request.setCustomerName("John");
        request.setAmount(5000.0);
        request.setProduct("Laptop");
    }

    @Test
    void testAddDetails() {

        orderDetailsService.addDetails(request);

        verify(orderRepo, times(1)).save(any(OrderDetails.class));
    }

    @Test
    void testGetAll() {

        OrderDetails order1 = new OrderDetails();
        order1.setCustomerName("John");
        order1.setAmount(5000.0);
        order1.setProduct("Laptop");

        OrderDetails order2 = new OrderDetails();
        order2.setCustomerName("David");
        order2.setAmount(3000.0);
        order2.setProduct("Mobile");

        List<OrderDetails> orders = Arrays.asList(order1, order2);

        when(orderRepo.findAll()).thenReturn(orders);

        List<ResponseOrderDetailsDto> result =
                orderDetailsService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals("John", result.get(0).getCustomerName());
        assertEquals(5000.0, result.get(0).getAmount());
        assertEquals("Laptop", result.get(0).getProduct());

        assertEquals("David", result.get(1).getCustomerName());
        assertEquals(3000.0, result.get(1).getAmount());
        assertEquals("Mobile", result.get(1).getProduct());

        verify(orderRepo, times(1)).findAll();
    }
}