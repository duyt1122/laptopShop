package com.vn.laptopshop.service.specification;

import org.springframework.data.jpa.domain.Specification;

import com.vn.laptopshop.domain.Product;
import com.vn.laptopshop.domain.Product_;

public class ProductSpecs {

    public  static Specification<Product> nameLike(String name){
  return (root, query, criteriaBuilder) 
      -> criteriaBuilder.like(root.get(Product_.NAME), "%"+name+"%");
}

public static Specification<Product> minPrice(double minPrice) {
    return (root, query, criteriaBuilder) -> criteriaBuilder.ge(root.get(Product_.PRICE), minPrice);
    
}
}
