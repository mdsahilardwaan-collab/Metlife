package com.metlifehackathon.rewardandbenifit.repository;

import com.metlifehackathon.rewardandbenifit.model.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Repository
public interface RewardRepository extends JpaRepository<Reward, Long> {

    List<Reward> findByIsActiveTrue();
    List<Reward> findByNameContainingIgnoreCase(String name);


}
