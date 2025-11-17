package br.gov.ce.semace.geosemace.advice.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.util.List;
@Data
@AllArgsConstructor
public class ApiErrors {
    private List<String> erros;

    public ApiErrors(String message){
        this.erros = List.of(message);
    }

}
