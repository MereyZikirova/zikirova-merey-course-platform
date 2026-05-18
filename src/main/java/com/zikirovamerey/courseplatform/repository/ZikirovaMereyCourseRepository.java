package com.zikirovamerey.courseplatform.repository;

import com.zikirovamerey.courseplatform.model.ZikirovaMereyCourse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ZikirovaMereyCourseRepository extends JpaRepository<ZikirovaMereyCourse, Long> {

    /**
     * Search with pagination, filter and case-insensitive title match.
     * Empty :search ("") matches everything because LIKE '%%' is always true.
     */
    @Query("SELECT c FROM ZikirovaMereyCourse c WHERE " +
           "LOWER(c.title) LIKE LOWER(CONCAT('%', :search, '%')) AND " +
           "(:categoryId IS NULL OR c.category.id = :categoryId)")
    Page<ZikirovaMereyCourse> search(@Param("search") String search,
                                     @Param("categoryId") Long categoryId,
                                     Pageable pageable);
}
