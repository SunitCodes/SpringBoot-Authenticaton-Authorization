package com.Sunit.SpringSecurityyDemo.controller;

import com.Sunit.SpringSecurityyDemo.entity.AuthRequest;
import com.Sunit.SpringSecurityyDemo.utility.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JWTUtil jwtUtil;

    @PostMapping("/authenticate")
    public String getJwtToken(@RequestBody AuthRequest authrequest){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authrequest.getUsername(),
                            authrequest.getPassword())
            );
            return jwtUtil.generateToken(authrequest.getUsername());
        }catch(Exception e){
            throw e;
        }
    }

}
