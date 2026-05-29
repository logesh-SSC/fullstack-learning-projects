package com.logesh.spring_boot_rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.logesh.spring_boot_rest.model.User;
import com.logesh.spring_boot_rest.model.UserDet;
import com.logesh.spring_boot_rest.repo.UserRepo;

@Service
public class UserDetService implements UserDetailsService{

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User usr = repo.findByUsername(username);

        if(usr==null)
        {
            System.out.println("User Not Found...!!!");
            throw new UsernameNotFoundException("User Not Found...!!!");
        }
        
        return new UserDet(usr);
    }

}
