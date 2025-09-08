package com.tmdb.auth_api.controller;

import com.tmdb.auth_api.dto.StatusDto;
import com.tmdb.auth_api.dto.TokenDto;
import com.tmdb.auth_api.dto.UserDetailDto;
import com.tmdb.auth_api.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth/token")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PutMapping("/get")
    public ResponseEntity<String> generateToken(@RequestBody UserDetailDto userDetails){
        String token = jwtUtil.generateToken(
                userDetails.getEmail(),
                userDetails.getPassword(),
                userDetails.getRole(),
                userDetails.getOrgId()
        );
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    @GetMapping("/verify")
    public ResponseEntity<StatusDto> verifyToken(@RequestHeader String Authorization){
        StatusDto statusDto = new StatusDto();
        String token = Authorization.substring(7);
        String details = jwtUtil.decryptToken(token);
        statusDto.setUserDetail(details);
        return new ResponseEntity<>(statusDto, HttpStatus.OK);
    }

    @GetMapping("/verify/operation/access/{operationName}")
    public ResponseEntity<TokenDto> verifyOperationAccess(@PathVariable String operationName,
                                                          @RequestHeader String Authorization){
        // For demo: allow all operations
        TokenDto statusDto = new TokenDto();
        statusDto.setValid(true);
        return new ResponseEntity<>(statusDto, HttpStatus.OK);
    }
}
