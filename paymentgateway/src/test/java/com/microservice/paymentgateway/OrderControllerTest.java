package com.microservice.paymentgateway;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservice.paymentgateway.Entity.OrderDetails;
import com.microservice.paymentgateway.controller.OrderController;
import com.microservice.paymentgateway.service.OrdersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrdersService ordersService;

    @Autowired
    private ObjectMapper objectMapper;

    private OrderDetails sampleOrder;

    @BeforeEach
    void setUp() {
        sampleOrder = new OrderDetails();
        sampleOrder.setOrderId(55);
        sampleOrder.setOrderStatus("CREATED");
        sampleOrder.setRazorpayOrderId("asda-123-xcv-4534");
        sampleOrder.setEmail("samle.email.gmail.com");
        sampleOrder.setCourse("Test Course");
        sampleOrder.setName("Test Order");
        sampleOrder.setPhone("1234567890");
        // sampleOrder.setAmount(500);
    }

    @Test
    @DisplayName("GET /payment/api/ - It Should return index view")
    void testInit_ReturnsIndexView() throws Exception {
        mockMvc.perform(get("/payment/api/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"));

        verifyNoInteractions(ordersService);
    }
}
