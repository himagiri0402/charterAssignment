package com.retailer.demoProject.api;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.retailer.demoProject.exception.RewardException;
import com.retailer.demoProject.service.RewardService;

@SpringBootTest
public class DemoProjectControllerTest {

	   
	@InjectMocks
	   private RewardController rewardController;

	   
	@Mock
	   private RewardService rewardService;

	   @BeforeEach
	   void setUp() {
		       MockitoAnnotations.openMocks(this);
		   }

	   @Test
	   void testGetRewards_NullCustomerId() throws RewardException {
		       ResponseEntity<String> response = rewardController.getRewards(null);
		       assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		       assertThat(response.getBody()).isEqualTo("Give the valid customerId");
		   }

	   @Test
	   void testGetRewards_InvalidCustomerId() throws RewardException {
		       Integer invalidCustomerId = 999;
		       Mockito.when(rewardService.fetchRewardPointsByCustomerIdForLastThreeMonths(invalidCustomerId))
		               .thenThrow(new RuntimeException("Customer not found"));

		       try {
			           rewardController.getRewards(invalidCustomerId);
			       } catch (RuntimeException ex) {
				           assertThat(ex.getMessage()).isEqualTo("Customer not found");
				       }
		   }

	   @Test
	   void testGetRewards_ValidCustomerId() throws RewardException {
		       Integer validCustomerId = 1;

		       Mockito.when(rewardService.fetchRewardPointsByCustomerIdForLastThreeMonths(validCustomerId)).thenReturn("120");

		       ResponseEntity<String> response = rewardController.getRewards(validCustomerId);

		       assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		       assertThat(response.getBody()).isEqualTo("120");
		   }

}
