package com.litebank.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.litebank.dtos.DepositRequest;
import com.litebank.models.PaymentMethod;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
class AccountControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testCanDeposit() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        DepositRequest depositRequest = new DepositRequest();
        depositRequest.setAccountNumber("0123456789");
        depositRequest.setAmount(new BigDecimal(20000));
        depositRequest.setPaymentMethod(PaymentMethod.CARD);

       String json = mapper.writeValueAsString(depositRequest);
       String depositEndpoint = "/api/v1/accounts";
       mockMvc.perform(post(depositEndpoint)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json));
    }
}