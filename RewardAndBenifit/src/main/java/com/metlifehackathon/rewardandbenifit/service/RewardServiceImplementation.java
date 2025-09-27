package com.metlifehackathon.rewardandbenifit.service;


import com.metlifehackathon.rewardandbenifit.model.Reward;
import com.metlifehackathon.rewardandbenifit.repository.RewardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class RewardServiceImplementation implements RewardService{

    @Autowired
    private RewardRepository rewardRepository;

    @Override
    public void addReward(Reward reward) {
     rewardRepository.save(reward);
    }

    @Override
    public List<Reward> findByName(String name) {
        return rewardRepository.findByNameContainingIgnoreCase(name);
    }


    @Override
    public List<Reward> findByIsActiveTrue() {
        return rewardRepository.findByIsActiveTrue();
    }
}
