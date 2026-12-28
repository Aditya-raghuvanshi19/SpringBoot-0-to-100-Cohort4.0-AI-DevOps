package com.week4.prod_ready_features.prod_ready_features.Auth;


import org.springframework.data.domain.AuditorAware;

import java.util.Optional;
// to  use this we have to create been of it
public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        //? steps to use in spring security-
        // get security context
        // get authentication
        // get the principle user
        // get the username from the principle
        return Optional.of("Aditya Raghuvanshi"); // write now we are hardcoding the username , but when the spring security setup have been done we will take the username from their and pass in this hard coded place
    }
}
