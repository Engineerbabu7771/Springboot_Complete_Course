package com.demo.first.app.service;

import com.demo.first.app.exceptions.UserNotFoundException;
import com.demo.first.app.model.User;
import com.demo.first.app.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.*;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    private final Map<Integer, User> userDB = new HashMap<>();
    private final Logger logger = LoggerFactory.getLogger(UserService.class);

    public boolean createUser(User user){

            logger.info("Trying to create new user with email ::-> "+user.getEmail() + "...INFO");
            logger.debug("Trying to create new user with email ::-> "+user.getEmail() + "...DEBUG");
            logger.trace("Trying to create new user with email ::-> "+user.getEmail() + "...TRACE");
            userRepository.save(user);
            return true;
    }


    public boolean updateUser(User user){
        System.out.println("Trying to update existing user with email ::-> " + user.getEmail());

            Optional<User> userOptional = userRepository.findById(user.getId());
            User existing = userOptional.orElseThrow(() -> new UserNotFoundException("User with this ID "+ user.getId() + " not exists"));

            existing.setName(user.getName());
            existing.setEmail(user.getEmail());

            userRepository.save(existing);

            return true;

    }

    public Collection<User> getUsers(){
        System.out.println("Trying to retrieve users ::-> ");
        return userRepository.findAll().stream().toList();
    }

    public boolean deleteUser(int userId){
        System.out.println("Trying to delete with id ::-> " + userId);

        if(userRepository.existsById(userId)){
            userRepository.deleteById(userId);
            return true;
        } else {
            throw new UserNotFoundException("User with this ID "+userId + " not exists");
        }
    }

    public User getUser(@PathVariable Integer id){
        Optional<User> userOptional = userRepository.findById(id);
        User existing;
        existing = userOptional.orElseThrow(() -> new UserNotFoundException("User with this ID "+ id + " not exists"));

        return existing;
    }


    public List<User> searchUsers(
            String name,
            String email
    ){
        System.out.println(name);

        return userRepository.findByNameIgnoreCaseAndEmailIgnoreCase(name, email);
    }
}
