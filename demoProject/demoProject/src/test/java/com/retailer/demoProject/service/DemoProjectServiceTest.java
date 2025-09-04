package com.retailer.demoProject.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.retailer.demoProject.entity.Customer;
import com.retailer.demoProject.exception.RewardException;
import com.retailer.demoProject.repository.TransactionRepository;

@SpringBootTest
public class DemoProjectServiceTest {

    @InjectMocks
    private RewardServiceImpl rewardService;

    @Mock
    private TransactionRepository repository;

    @Test
    public void testTotalThreeMonthsRewardpoints_ValidCustomer() throws RewardException {
        Integer customerId = 1;
        List<Customer> transactions = new ArrayList<Customer>();
        Customer c1 = new Customer();
        c1.setCustomerId(customerId);
        c1.setTransactionDate(LocalDate.now().minusMonths(1));
        c1.setAmount(120);
        transactions.add(c1);

        Customer c2 = new Customer();
        c2.setCustomerId(customerId);
        c2.setTransactionDate(LocalDate.now().minusMonths(2));
        c2.setAmount(70);
        transactions.add(c2);

        Customer c3 = new Customer();
        c3.setCustomerId(customerId);
        c3.setTransactionDate(LocalDate.now().minusMonths(4));
        c3.setAmount(70);
        transactions.add(c3);

        Mockito.when(repository.findByCustomerId(customerId)).thenReturn(transactions);

        String result = rewardService.fetchRewardPointsByCustomerIdForLastThreeMonths(customerId);
        Assertions.assertEquals("The customer 1  earned the points 110", result);
    }

    @Test
    public void testTotalThreeMonthsRewardpoints_NullCustomerId() throws RewardException {

        String result = rewardService.fetchRewardPointsByCustomerIdForLastThreeMonths(null);
        Assertions.  assertEquals("Please provide the Customer valid details.", result);
    }

    @Test
    public void testCalculatePoints_Between50And100() {
        int points = rewardService.calculatePoints(70);
        Assertions.assertEquals(20, points);
    }

    @Test
    public void testCalculatePoints_GreaterThan100() {
        int points = rewardService.calculatePoints(120);
        Assertions.assertEquals(90, points);
    }

}
 