package com.customer.reward.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customer.reward.model.RewardResponse;
import com.customer.reward.service.RewardService;

@RestController
@RequestMapping("/api/rewards")
public class CustomerRewardController {

	private final RewardService rewardService;

	public CustomerRewardController(RewardService rewardService) {
		this.rewardService = rewardService;
	}

	@GetMapping("/{customerId}")
	public RewardResponse getRewards(@PathVariable Long customerId) {
		return rewardService.getRewardsByCustomerId(customerId);
	}

	@GetMapping("/allCustomers")
	public List<RewardResponse> getAllCustomers() {
		return rewardService.getAllCustomerRewards();
	}
}
