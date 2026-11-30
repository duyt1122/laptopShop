package com.vn.laptopshop.service;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.vn.laptopshop.domain.Cart;
import com.vn.laptopshop.domain.CartDetail;
import com.vn.laptopshop.domain.Order;
import com.vn.laptopshop.domain.Product;
import com.vn.laptopshop.domain.User;
import com.vn.laptopshop.repository.CartDetailRepository;
import com.vn.laptopshop.repository.CartRepository;
import com.vn.laptopshop.repository.OrderDetailRepository;
import com.vn.laptopshop.repository.OrderRepository;
import com.vn.laptopshop.repository.ProductRepository;

import jakarta.servlet.http.HttpSession;

class ProductServiceTest {

    @Test
    void placingOrderKeepsCartAndUsesManagedUser() {
        ProductRepository productRepository = mock(ProductRepository.class);
        CartRepository cartRepository = mock(CartRepository.class);
        CartDetailRepository cartDetailRepository = mock(CartDetailRepository.class);
        UserService userService = mock(UserService.class);
        OrderRepository orderRepository = mock(OrderRepository.class);
        OrderDetailRepository orderDetailRepository = mock(OrderDetailRepository.class);
        HttpSession session = mock(HttpSession.class);
        ProductService productService = new ProductService(
                productRepository, cartRepository, cartDetailRepository,
                userService, orderRepository, orderDetailRepository);

        User requestUser = new User();
        requestUser.setId(5L);
        User managedUser = new User();
        managedUser.setId(5L);
        when(userService.getUserById(5L)).thenReturn(managedUser);

        Cart cart = new Cart();
        cart.setId(8L);
        cart.setSum(1);
        Product product = new Product();
        CartDetail detail = new CartDetail();
        detail.setPrice(100);
        detail.setQuantity(1);
        detail.setProduct(product);
        List<CartDetail> cartDetails = new ArrayList<>();
        cartDetails.add(detail);
        cart.setCartDetails(cartDetails);
        when(cartRepository.findByUser(managedUser)).thenReturn(cart);
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        productService.handlePlaceOrder(requestUser, session, "Customer", "Address", "0123456789");

        ArgumentCaptor<Order> orderCaptor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(orderCaptor.capture());
        assertSame(managedUser, orderCaptor.getValue().getUser());
        verify(cartDetailRepository).deleteAll(cartDetails);
        verify(cartRepository).save(cart);
        verify(cartRepository, never()).deleteById(8L);
        assertEquals(0, cart.getSum());
        assertEquals(0, cartDetails.size());
        verify(session).setAttribute("sum", 0);
    }
}
