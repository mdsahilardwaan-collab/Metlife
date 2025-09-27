package com.metlifehackathon.rewardandbenifit.service;

import com.metlifehackathon.rewardandbenifit.model.Reward;
import org.springframework.stereotype.Service;

import java.util.List;

public interface RewardService {

    void addReward(Reward reward);
    List<Reward> findByName(String name);
    List<Reward> findByIsActiveTrue();
}
