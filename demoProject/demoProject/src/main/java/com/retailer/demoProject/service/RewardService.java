package com.retailer.demoProject.service;

import com.retailer.demoProject.exception.RewardException;

public interface RewardService {

	public String fetchRewardPointsByCustomerIdForLastThreeMonths(Integer amount) throws RewardException;

}
