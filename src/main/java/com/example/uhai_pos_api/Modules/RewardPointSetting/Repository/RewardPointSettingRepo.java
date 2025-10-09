package com.example.uhai_pos_api.Modules.RewardPointSetting.Repository;


import com.example.uhai_pos_api.Modules.RewardPointSetting.Entity.RewardPointSettingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RewardPointSettingRepo extends JpaRepository<RewardPointSettingEntity, Long> {

    Optional<RewardPointSettingEntity> findFirstByOrderByIdAsc();

}
