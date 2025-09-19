package vn.iotstar.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import vn.iotstar.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Tìm kiếm theo tên (chứa keyword)
    List<Category> findByNameContaining(String name);

    // Tìm kiếm và phân trang
    Page<Category> findByNameContaining(String name, Pageable pageable);
}
