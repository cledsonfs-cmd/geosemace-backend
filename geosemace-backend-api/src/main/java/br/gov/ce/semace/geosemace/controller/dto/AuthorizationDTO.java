package br.gov.ce.semace.geosemace.controller.dto;

import java.util.List;

public record AuthorizationDTO(
    String username,
    String name,
    String email,
    String token,    
    List<String> roles) {    
}
