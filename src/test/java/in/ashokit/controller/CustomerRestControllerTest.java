package in.ashokit.controller;

import in.ashokit.dto.Customer;
import in.ashokit.service.CustomerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(controllers = CustomerRestController.class)
public class CustomerRestControllerTest {

    @MockitoBean
    CustomerService customerService;

    @Autowired
    MockMvc mockMvc;

    @Test
    public void createCustomerMakesCustomerAvailable() throws Exception {
        Customer customer = new Customer();
        customer.setId(101);
        customer.setName("Allen");
        customer.setMobile(9889883131L);

        //convert the Java object to json
        ObjectMapper objectMapper = new ObjectMapper();
        String customerJson = objectMapper.writeValueAsString(customer);

        //train the mock object
        when(customerService.createCustomer(any(Customer.class))).thenReturn(true);

        // preparing HTTP request
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/create")
                .contentType("application/json").content(customerJson);

        // sending HTTP request
        MvcResult mvcResult = mockMvc.perform(requestBuilder).andReturn();

        // capturing the HTTP response
        MockHttpServletResponse response = mvcResult.getResponse();

        // access the message in response
        String message = response.getContentAsString();

        // access the status code
        int statusCode = response.getStatus();

        Assertions.assertEquals("Customer is created", message);
        Assertions.assertEquals(201, statusCode);
    }

}
