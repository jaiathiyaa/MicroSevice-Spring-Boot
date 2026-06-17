package com.ecommerce.user.repositry;

import com.ecommerce.user.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepositry extends JpaRepository<Student, Long> {
}
