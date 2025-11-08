package ca.gbc.comp3095.wellnessresourceservice.repository;

import ca.gbc.comp3095.wellnessresourceservice.model.WellnessResourceModel;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ResourceRepository extends JpaRepository<WellnessResourceModel, Long> {

    @Override
    @EntityGraph(attributePaths = "category")
    List<WellnessResourceModel> findAll();

    @EntityGraph(attributePaths = "category")
    List<WellnessResourceModel> findByCategory_NameIgnoreCase(String categoryName);

    @EntityGraph(attributePaths = "category")
    @Query("""
       select r from WellnessResourceModel r
       where lower(r.title) like lower(concat('%', :q, '%'))
          or lower(r.description) like lower(concat('%', :q, '%'))
    """)
    List<WellnessResourceModel> search(@Param("q") String q);
}

