package org.example.athena.repository;


import org.example.athena.entity.FormData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormDataRepository extends JpaRepository<FormData, Integer> {
    // 可以添加自定义查询方法
    // 例如：List<FormData> findByFormNameContaining(String name);
}