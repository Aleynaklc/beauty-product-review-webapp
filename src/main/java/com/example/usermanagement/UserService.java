package com.example.usermanagement;


import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
     UserRepository userRepository;

    
    
    public boolean authenticateUser(String email, String password) {
        Optional<UserInfo> user = userRepository.findByEmailAndPassword(email, password);
        if (user.isPresent()){
        	System.out.println("_____________________________");//for test        
        	}
        return user.isPresent(); 
    }
    

    
    public boolean registerUser(UserInfo userInfo) {
        
        Optional<UserInfo> existingUser = userRepository.findByEmail(userInfo.getEmail());

        if (existingUser.isPresent()) {
            return false; 
        }

        userRepository.save(userInfo);
        return true;
    }
    public UserInfo getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
    
    public UserInfo getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    
    

	
}