package com.ecommerce.order.repositry;

import com.ecommerce.order.model.CardItem;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@Transactional
public interface CardItemRepositry extends JpaRepository<CardItem,Long> {
    CardItem findByStudentIdAndProductId(String studentId, String productId);

    void deleteByStudentIdAndProductId(String studentId, String productId);

    List<CardItem> findByStudentId(String studentId);

    void deleteByStudentId(String studentId);
}
