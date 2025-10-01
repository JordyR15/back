package org.example.pruebaspring.controller;

import org.example.pruebaspring.dto.CreateSalaCineRequestDto;
import org.example.pruebaspring.dto.DeleteSalaCineRequestDto;
import org.example.pruebaspring.dto.UpdateSalaCineRequestDto;
import org.example.pruebaspring.entity.SalaCine;
import org.example.pruebaspring.services.ISalaCineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/salas")
public class SalaCineController {

    @Autowired
    private ISalaCineService salaCineService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createSalaCine(@Valid @RequestBody CreateSalaCineRequestDto requestDto) {
        SalaCine nuevaSala = salaCineService.createSalaCine(requestDto);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Sala de cine creada exitosamente.");
        response.put("sala", nuevaSala);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/list")
    public ResponseEntity<List<SalaCine>> getAllSalas() {
        List<SalaCine> salas = salaCineService.getAllSalas();
        return ResponseEntity.ok(salas);
    }

    @PostMapping("/update")
    public ResponseEntity<Map<String, Object>> updateSalaCine(@Valid @RequestBody UpdateSalaCineRequestDto requestDto) {
        SalaCine salaActualizada = salaCineService.updateSalaCine(requestDto);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Sala de cine actualizada exitosamente.");
        response.put("sala", salaActualizada);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/delete")
    public ResponseEntity<Map<String, String>> deleteSalaCine(@Valid @RequestBody DeleteSalaCineRequestDto requestDto) {
        salaCineService.deleteSalaCine(requestDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Sala de cine eliminada exitosamente.");
        return ResponseEntity.ok(response);
    }
}