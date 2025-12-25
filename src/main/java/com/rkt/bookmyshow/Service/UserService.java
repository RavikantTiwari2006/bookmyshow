package com.rkt.bookmyshow.Service;

import com.rkt.bookmyshow.DTO.Theaterdto;
import com.rkt.bookmyshow.DTO.Userdto;
import com.rkt.bookmyshow.Model.Theater;
import com.rkt.bookmyshow.Model.User;
import com.rkt.bookmyshow.Repository.UserRepository;
import com.rkt.bookmyshow.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public Userdto createTheater(Userdto userdto){
        User user= maptoentity(userdto);
        User savedUser= userRepository.save(user);
        return maptodto(savedUser);
    }
    public Userdto getByUserId(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not Found"));
        return maptodto(user);
    }
    public List<Userdto> getAlluser(){
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }
    public Userdto updateUser(Long id, Userdto userdto){
        User user= userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie not found"));
      user.setId(userdto.getId());
      user.setName(user.getName());
      user.setEmail(userdto.getEmail());
      user.setPhoneNumber(userdto.getPhoneNumber());
      user.setPassword(user.getPassword());
      User upadatedUser = userRepository.save(user);
        return maptodto(upadatedUser);
    }
    public void deleteUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Theater Not Found"));
        userRepository.delete(user);
    }

    public Userdto maptodto(User user){
        Userdto userdto = new Userdto();
        userdto.setId(user.getId());
        userdto.setEmail(user.getEmail());
        userdto.setName(user.getName());
        userdto.setPhoneNumber(user.getPhoneNumber());
        return userdto;
    }
    public User maptoentity(Userdto userdto){
        User user = new User();
        user.setEmail(userdto.getEmail());
        user.setName(userdto.getName());
        user.setPhoneNumber(userdto.getPhoneNumber());
        return user;
    }
}
