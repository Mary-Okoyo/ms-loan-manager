package com.example.uhai_pos_api.Category.Repository;


import com.example.uhai_pos_api.Category.Entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepo extends JpaRepository<CategoryEntity, Long> {

   List<CategoryEntity> searchByIsActiveAndPosAccountIdAndNameNot(boolean isActive, int posAccountId, String name);

}
