package com.customer.reward.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.customer.reward.controller.CustomerRewardController;
import com.customer.reward.model.MonthlyReward;
import com.customer.reward.model.RewardResponse;
import com.customer.reward.service.RewardService;

@ExtendWith(MockitoExtension.class)
class CustomerRewardControllerTest {

    @Mock
    private RewardService rewardService;

    @InjectMocks
    private CustomerRewardController rewardController;

    @Test
    void shouldReturnRewardsForValidCustomer() {

        Long customerId = 101L;
        RewardResponse mockResponse = new RewardResponse(
                customerId, "Swastik",
                List.of(new MonthlyReward("MARCH", 90)), 90);

        when(rewardService.getRewardsByCustomerId(customerId)).thenReturn(mockResponse);

        RewardResponse response = rewardController.getRewards(customerId);

        assertNotNull(response);
        assertEquals(customerId, response.getCustomerId());
        assertEquals("Swastik", response.getCustomerName());
        assertEquals(120, response.getTotalPoints());
        assertFalse(response.getMonthlyRewards().isEmpty());
        verify(rewardService).getRewardsByCustomerId(customerId);
    }

    @Test
    void shouldDelegateToServiceForCustomerRewards() {

        Long customerId = 102L;
        when(rewardService.getRewardsByCustomerId(customerId))
                .thenReturn(new RewardResponse(customerId, "Swati", List.of(), 0));

        rewardController.getRewards(customerId);

        verify(rewardService, times(1)).getRewardsByCustomerId(customerId);
    }

    @Test
    void shouldReturnAllCustomerRewards() {

        List<RewardResponse> mockResponses = List.of(
                new RewardResponse(101L, "Swastik", List.of(new MonthlyReward("MARCH", 90)), 90),
                new RewardResponse(102L, "Swati", List.of(new MonthlyReward("MARCH", 210)), 210));

        when(rewardService.getAllCustomerRewards()).thenReturn(mockResponses);

        List<RewardResponse> response = rewardController.getAllCustomers();

        assertNotNull(response);
        assertEquals(2, response.size());
        assertEquals("Swastik", response.get(0).getCustomerName());
        verify(rewardService).getAllCustomerRewards();
    }

    @Test
    void shouldReturnEmptyListWhenNoCustomers() {

        when(rewardService.getAllCustomerRewards()).thenReturn(List.of());

        List<RewardResponse> response = rewardController.getAllCustomers();

        assertNotNull(response);
        assertTrue(response.isEmpty());
    }
}
