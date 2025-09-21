package org.example.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Getter
    @Setter
    @AllArgsConstructor

    public class User{
        private String name;

        private int age;

        private String address;
    }

    private User user;

    public UserService() {
        user = new User("Raghuvansh", 23, "Bangalore, India");
    }

    public void logIn(){
        System.out.println("Logging user in");
    }

    public void logOut() throws Exception{
        System.out.println("Logging out user");
        throw new Exception("unable to logout the user");
    }
}
