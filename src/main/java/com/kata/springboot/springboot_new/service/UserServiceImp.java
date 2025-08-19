package com.kata.springboot.springboot_new.service;

import com.kata.springboot.springboot_new.dao.UserRepository;
import com.kata.springboot.springboot_new.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImp implements UserService {

   private final UserRepository userRepository;

   @Autowired
   public UserServiceImp(UserRepository userRepository) {
      this.userRepository = userRepository;
   }

   @Override
   public List<User> getAllUsers() {
      return userRepository.findAll();
   }

   @Override
   public void saveUser(User user) {
      userRepository.save(user);
   }

   @Override
   public User getUser(int id) {
      User user = null;
      Optional<User> optional = userRepository.findById(id);
      if(optional.isPresent()){
         user = optional.get();
      }
      return user;
   }

   @Override
   public void deleteUser(int id) {
      userRepository.deleteAllById(Collections.singleton(id));
   }

   @Override
   public void updateUser(int id, User updatedUser) {
      User existingUser = userRepository.findById(id).orElseThrow();
      existingUser.setFirstName(updatedUser.getFirstName());
      existingUser.setLastName(updatedUser.getLastName());
      existingUser.setEmail(updatedUser.getEmail());
      userRepository.save(existingUser);
   }
}