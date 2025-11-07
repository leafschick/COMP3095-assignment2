package ca.gbc.comp3095.assignment.repository;

import ca.gbc.comp3095.assignment.model.Resource;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

    @Override
    @EntityGraph(attributePaths = "category")
    List<Resource> findAll();

    @EntityGraph(attributePaths = "category")
    List<Resource> findByCategory_NameIgnoreCase(String categoryName);

    @EntityGraph(attributePaths = "category")
    @Query("""
       select r from Resource r
       where lower(r.title) like lower(concat('%', :q, '%'))
          or lower(r.description) like lower(concat('%', :q, '%'))
    """)
    List<Resource> search(@Param("q") String q);
}

