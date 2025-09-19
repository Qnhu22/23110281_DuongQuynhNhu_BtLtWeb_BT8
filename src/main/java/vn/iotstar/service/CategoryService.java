package vn.iotstar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import vn.iotstar.entity.Category;

public interface CategoryService {

    // Lưu hoặc cập nhật Category
    <S extends Category> S save(S entity);

    // Tìm tất cả Category (không phân trang)
    List<Category> findAll();

    // Tìm tất cả có sắp xếp
    List<Category> findAll(Sort sort);

    // Tìm tất cả có phân trang
    Page<Category> findAll(Pageable pageable);

    // Tìm theo danh sách id
    List<Category> findAllById(Iterable<Long> ids);

    // Đếm số lượng Category
    long count();

    // Xóa theo id
    void deleteById(Long id);

    // Xóa theo entity
    void delete(Category entity);

    // Xóa tất cả
    void deleteAll();

    // Tìm theo id (trả về Optional)
    Optional<Category> findById(Long id);

    // Tìm theo Example (cách nâng cao)
    <S extends Category> Optional<S> findOne(Example<S> example);

    // Tìm tất cả theo Example (cách nâng cao)
    <S extends Category> List<S> findAll(Example<S> example);

    // Tìm kiếm theo tên (không phân trang)
    List<Category> findByNameContaining(String name);

    // Tìm kiếm theo tên (có phân trang)
    Page<Category> findByNameContaining(String name, Pageable pageable);
}
