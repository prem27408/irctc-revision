package com.substring.irctc.irctc_backend_revision.controllers;

import com.substring.irctc.irctc_backend_revision.config.security.JwtHelper;
import com.substring.irctc.irctc_backend_revision.dto.ErrorResponse;
import com.substring.irctc.irctc_backend_revision.dto.JwtResponse;
import com.substring.irctc.irctc_backend_revision.dto.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private AuthenticationManager authenticationManager;
    private UserDetailsService userDetailsService;
    private JwtHelper jwtHelper;

    public AuthController(AuthenticationManager authenticationManager, JwtHelper jwtHelper, UserDetailsService userDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtHelper = jwtHelper;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){

        //token generate code here
        try{
            UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(loginRequest.username(),loginRequest.password());
            this.authenticationManager.authenticate(authentication);

            //generate token
            UserDetails userDetails=userDetailsService.loadUserByUsername(loginRequest.username());
            String token=this.jwtHelper.generateToken(userDetails);
            JwtResponse jwtResponse=new JwtResponse(token,userDetails.getUsername());
            return new ResponseEntity<>(jwtResponse, HttpStatus.OK);
        }catch(BadCredentialsException ex){
            System.out.println("Inavalid exception");
            ErrorResponse errorResponse=new ErrorResponse("Invalid Credentials","403",false);

            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }

    }
}
