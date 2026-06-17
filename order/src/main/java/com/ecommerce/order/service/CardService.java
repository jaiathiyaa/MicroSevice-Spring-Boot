package com.ecommerce.order.service;

import com.ecommerce.order.dto.CardItemRequest;
import com.ecommerce.order.model.CardItem;
//import com.ecommerce.order.model.Product;
//import com.ecommerce.order.model.Student;
import com.ecommerce.order.repositry.CardItemRepositry;
//import com.ecommerce.order.repositry.ProductRepositry;
//import com.ecommerce.order.repositry.StudentRepositry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CardService {
    /*private final ProductRepositry productRepositry;
    private final StudentRepositry studentRepositry;*/
    private final CardItemRepositry cardItemRepositry;


    public Boolean addtoCard(String studentId, CardItemRequest request) {
        /*Optional<Product> productOpt = productRepositry.findById(request.getProductId());
        if(productOpt.isEmpty()){
            return false;
        }
        Product product = productOpt.get();
        if(product.getStockQuantity() < request.getQuantity()){
            return false;
        }
        Optional<Student> studentOpt = studentRepositry.findById(Long.valueOf(studentId));
        if(studentOpt.isEmpty()){
            return false;
        }
        Student student = studentOpt.get();*/
        CardItem existingCardItem = cardItemRepositry.findByStudentIdAndProductId(studentId,request.getProductId());

        if(existingCardItem!=null){
            existingCardItem.setQuantity(existingCardItem.getQuantity()+request.getQuantity());
//            existingCardItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCardItem.getQuantity())));
            existingCardItem.setPrice(BigDecimal.valueOf(1000.00));
            cardItemRepositry.save(existingCardItem);
        }
        else{
            CardItem cardItem = new CardItem();
            cardItem.setStudentId(studentId);
            cardItem.setProductId(request.getProductId());
            cardItem.setQuantity(request.getQuantity());
//            cardItem.setPrice(product.getPrice());
            cardItem.setPrice(BigDecimal.valueOf(499.99));
            cardItemRepositry.save(cardItem);
        }
        return true;

    }

    public boolean deleteItemCard(String studentId, Long productId) {
//        Optional<Product> productOpt = productRepositry.findById(productId);
//        Optional<Student> studentOpt = studentRepositry.findById(Long.valueOf(studentId));
//        if(studentOpt.isPresent() && productOpt.isPresent()){
            CardItem cardItem = cardItemRepositry.findByStudentIdAndProductId(studentId, String.valueOf(productId));
            if(cardItem != null){
                cardItemRepositry.delete(cardItem);
                return true;
            }
            return false;
//            return true;
//        }
//        return false;
    }

    public List<CardItem> getAllCardItems(String studentId) {
        /*return studentRepositry.findById(Long.valueOf(studentId))
                .map(cardItemRepositry::findByStudent)
                .orElseGet(List::of);*/
        return cardItemRepositry.findByStudentId(studentId);
    }

    public void clearCard(String studentId) {
//        studentRepositry.findById(Long.valueOf(studentId)).ifPresent(cardItemRepositry::deleteByStudent);
        cardItemRepositry.deleteByStudentId(studentId);
    }
}
