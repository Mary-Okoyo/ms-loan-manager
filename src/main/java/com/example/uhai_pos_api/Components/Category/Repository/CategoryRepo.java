package com.example.uhai_pos_api.Components.Category.Repository;


import com.example.uhai_pos_api.Components.Category.Entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepo extends JpaRepository<CategoryEntity, Long> {

   List<CategoryEntity> searchByActiveAndPosAccountIdAndNameNot(boolean isActive, int posAccountId, String name);

}
