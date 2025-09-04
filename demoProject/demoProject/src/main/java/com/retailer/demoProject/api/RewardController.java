package com.retailer.demoProject.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.retailer.demoProject.exception.RewardException;
import com.retailer.demoProject.service.RewardService;

@RestController
@RequestMapping(value = "/api")
public class RewardController {
    @Autowired
    private RewardService rewardService;

    @GetMapping("/rewards/{customerId}")
    public ResponseEntity<String> getRewards(@PathVariable("customerId") Integer customerId) throws RewardException {

        if (customerId == null) {
            return new ResponseEntity<>("Give the valid customerId", HttpStatus.BAD_REQUEST);
        }

        String points = rewardService.fetchRewardPointsByCustomerIdForLastThreeMonths(customerId);
        return new ResponseEntity<>(points, HttpStatus.OK);
    }
}
 
