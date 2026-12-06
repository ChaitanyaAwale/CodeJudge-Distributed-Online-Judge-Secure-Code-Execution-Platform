package com.example.Coding_Platform.Service.ServicesImpl;


import com.example.Coding_Platform.Entity.User;
import com.example.Coding_Platform.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import static org.springframework.security.core.userdetails.User.withUsername;

@Service
@RequiredArgsConstructor
public class CustomerUserDetailsService implements UserDetailsService {
     private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user= userRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("User doesnt exist" ));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                        .password(user.getPassword())
                .authorities("ROLE_"+user.getRole().name())
                .disabled(!Boolean.TRUE.equals(user.getActive()))
                .build();






    }
}
