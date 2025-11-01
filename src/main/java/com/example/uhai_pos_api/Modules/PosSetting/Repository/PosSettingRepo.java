package com.example.uhai_pos_api.Modules.PosSetting.Repository;


import com.example.uhai_pos_api.Modules.PosSetting.Entity.PosSettingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PosSettingRepo extends JpaRepository<PosSettingEntity, Integer> {

    PosSettingEntity findFirstByPosAccountId(Integer posAccountId);

}
