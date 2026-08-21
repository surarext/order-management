package com.demofullstack.orderManagement.repotests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.demofullstack.orderManagement.model.OrderDetails;
import com.demofullstack.orderManagement.repository.OrderRepo;

@DataJpaTest
class RepositoryTest {

    @Autowired
    private OrderRepo orderRepo;

    @Test
    void testSaveOrder() {

        OrderDetails order = new OrderDetails();

        order.setCustomerName("John");
        order.setAmount(5000.0);
        order.setProduct("Laptop");

        OrderDetails savedOrder = orderRepo.save(order);

        assertNotNull(savedOrder);
        assertNotNull(savedOrder.getId());

        assertEquals("John", savedOrder.getCustomerName());
        assertEquals(5000.0, savedOrder.getAmount());
        assertEquals("Laptop", savedOrder.getProduct());
    }

    @Test
    void testFindById() {

        OrderDetails order = new OrderDetails();

        order.setCustomerName("John");
        order.setAmount(5000.0);
        order.setProduct("Laptop");

        OrderDetails savedOrder = orderRepo.save(order);

        Optional<OrderDetails> result =
                orderRepo.findById(savedOrder.getId());

        assertTrue(result.isPresent());

        assertEquals("John", result.get().getCustomerName());
        assertEquals(5000.0, result.get().getAmount());
        assertEquals("Laptop", result.get().getProduct());
    }

    @Test
    void testFindAll() {

        OrderDetails order1 = new OrderDetails();
        order1.setCustomerName("John");
        order1.setAmount(5000.0);
        order1.setProduct("Laptop");

        OrderDetails order2 = new OrderDetails();
        order2.setCustomerName("David");
        order2.setAmount(3000.0);
        order2.setProduct("Mobile");

        orderRepo.save(order1);
        orderRepo.save(order2);

        List<OrderDetails> result = orderRepo.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void testDeleteOrder() {

        OrderDetails order = new OrderDetails();

        order.setCustomerName("John");
        order.setAmount(5000.0);
        order.setProduct("Laptop");

        OrderDetails savedOrder = orderRepo.save(order);

        Long id = savedOrder.getId();

        orderRepo.deleteById(id);

        Optional<OrderDetails> result =
                orderRepo.findById(id);

        assertTrue(result.isEmpty());
    }
}