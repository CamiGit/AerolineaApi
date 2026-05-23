package com.prueba.AerolineaApi.controller;

import com.prueba.AerolineaApi.model.Vuelo;
import com.prueba.AerolineaApi.service.VueloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vuelos")
public class VueloController {

    private final VueloService vueloService;

    @Autowired
    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public ResponseEntity<List<Vuelo>> getAll(){
        return ResponseEntity.ok(vueloService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vuelo> findById(@PathVariable Long id){
        Vuelo vuelo = vueloService.findById(id);
        if (vuelo == null) return  ResponseEntity.notFound().build();
        return ResponseEntity.ok(vuelo);
    }

    @PostMapping
    public ResponseEntity<Vuelo> create(@RequestBody Vuelo vuelo){
        return ResponseEntity.status(HttpStatus.CREATED).body(vueloService.save(vuelo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vuelo> update(@PathVariable Long id,
                                        @RequestBody Vuelo datos){
        Vuelo actualizado = vueloService.update(id, datos);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Vuelo> delete(@PathVariable Long id){
        vueloService.delete(id);
        return ResponseEntity.noContent().build();
    }

}

