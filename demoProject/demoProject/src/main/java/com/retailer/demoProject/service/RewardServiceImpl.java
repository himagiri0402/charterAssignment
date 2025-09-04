package com.retailer.demoProject.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.retailer.demoProject.entity.Customer;
import com.retailer.demoProject.exception.RewardException;
import com.retailer.demoProject.repository.TransactionRepository;

@Service(value = "rewardService")
@Transactional
public class RewardServiceImpl implements RewardService {

	   
	@Autowired
	   private TransactionRepository repository;

	   public int calculatePoints(Integer amount) {
        Integer points = 0;
        if (amount > 100) {
            points += ((amount - 100) * 2);
            points += 50;
        } else if (amount > 50) { 
            points += ((amount - 50) * 1);
        }
        return points;
    }

	   @Override
    public String fetchRewardPointsByCustomerIdForLastThreeMonths(Integer customerId) throws RewardException {

        if (customerId == null) {
            return "Please provide the Customer valid details.";
        }

        List<Customer> list = repository.findByCustomerId(customerId);
        Integer points = 0;
        points = list.stream().filter(customer -> customer.getTransactionDate().isAfter(LocalDate.now().minusMonths(3)))
                .mapToInt(customer -> calculatePoints(customer.getAmount())).sum();

        return "The customer " + customerId + "  earned the points " + points;
    }

}
