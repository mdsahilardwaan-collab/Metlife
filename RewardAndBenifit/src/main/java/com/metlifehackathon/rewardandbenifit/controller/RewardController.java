package com.metlifehackathon.rewardandbenifit.controller;


import com.metlifehackathon.rewardandbenifit.model.Reward;
import com.metlifehackathon.rewardandbenifit.service.RewardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }


    @PostMapping("/add")
    public ResponseEntity<String> addReward(@RequestBody Reward reward) {
        rewardService.addReward(reward);
        return ResponseEntity.ok("Reward added successfully");
    }


    @GetMapping("/search")
    public ResponseEntity<List<Reward>> findByName(@RequestParam String name) {
        List<Reward> rewards = rewardService.findByName(name);
        return ResponseEntity.ok(rewards);
    }


    @GetMapping("/active")
    public ResponseEntity<List<Reward>> getActiveRewards() {
        List<Reward> activeRewards = rewardService.findByIsActiveTrue();
        return ResponseEntity.ok(activeRewards);
    }

}
