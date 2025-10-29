package com.example.user_service.service;


import com.example.user_service.entity.User;
import com.example.user_service.feignclient.OrderClient;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.response.OrderResponse;
import com.example.user_service.response.UserResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Spring will create the implementation for this class
    // and will inject the bean here (proxy)
    @Autowired
    private OrderClient orderClient;

    public UserResponse getUserById(Long id) {

        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found with id: " + id);
        }
        UserResponse userResponse = modelMapper.map(user, UserResponse.class);
        ResponseEntity<OrderResponse> orderResponse = orderClient.getOrderByUserId(id);
        userResponse.setOrderResponse(orderResponse.getBody());

        return userResponse;
    }

}
