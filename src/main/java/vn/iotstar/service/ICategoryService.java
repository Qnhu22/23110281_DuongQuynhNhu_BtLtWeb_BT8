package vn.iotstar.service;

import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Category;

import java.io.IOException;
import java.util.List;

public interface ICategoryService {
    List<Category> findAll();
    Category findById(Integer id);
    Category createCategory(String name, MultipartFile images, Integer status) throws IOException;
    Category updateCategory(Integer id, String name, MultipartFile images, Integer status) throws IOException;
    boolean deleteCategory(Integer id);
}
