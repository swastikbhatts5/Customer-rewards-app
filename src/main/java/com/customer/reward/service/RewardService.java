package com.customer.reward.service;

import java.util.List;

import com.customer.reward.model.RewardResponse;

public interface RewardService {

	RewardResponse getRewardsByCustomerId(Long customerId);

	List<RewardResponse> getAllCustomerRewards();
}
