package br.gov.ce.semace.geosemace.controller.api;

import br.gov.ce.semace.geosemace.controller.dto.AuthorizationDTO;
import br.gov.ce.semace.geosemace.service.interfaces.IApiService;
//import org.springframework.security.oauth2.jwt.Jwt;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
// @CrossOrigin("*")
@Tag(name = "API")
public class APIController {

    @Autowired
    private IApiService service;

    @GetMapping("/status")
    public ResponseEntity<String> get(){
        return new ResponseEntity<>("API - Online", HttpStatus.OK);
    }

//    @GetMapping("/authorization")
//    public ResponseEntity<AuthorizationDTO> getAuthorization(@AuthenticationPrincipal Jwt jwt) {
//        return new ResponseEntity<>(service.getAuthorization(jwt),HttpStatus.OK);
//    }

}
