package com.example.Barbershop.Security.Services.Impl;

import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Security.Entity.Administration;
import com.example.Barbershop.Security.MyUserDetailService.MyUserDetails;
import com.example.Barbershop.Security.Repository.AdministrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private AdministrationRepository administrationRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<Administration> administration = Optional.ofNullable(administrationRepository.findByAdminUsername(username)
                .orElseThrow(() -> new CustomNotFoundException("Администратор : " + username + " не найден.")));


        return administration.map(MyUserDetails::new).orElseThrow(() -> new CustomNotFoundException("My user details exception"));
    }
}
