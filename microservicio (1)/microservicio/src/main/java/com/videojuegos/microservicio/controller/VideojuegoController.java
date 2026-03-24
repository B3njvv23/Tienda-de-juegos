package com.videojuegos.microservicio.controller;

import com.videojuegos.microservicio.service.VideojuegoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/juegos")

public class VideojuegoController {

    private final VideojuegoService service;

    public VideojuegoController(VideojuegoService service){
        this.service = service;
    }

    @GetMapping("/listar")
    public List<String> listar(){
        return service.listar();
    }

    @GetMapping ("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre){
        return service.buscar(nombre);
    }

    @PostMapping("/agregar")
    public String agregar(@RequestBody java.util.Map<String, String> body){
        String nombre = body.get("nombre");
        service.agregar(nombre);
        return "Juego agregado" + " " + nombre;
    }

    @DeleteMapping("/borrar")
    public String borrar(@RequestBody java.util.Map<String, String> body){
        String nombre = body.get("nombre");
        service.borrar(nombre);
        return "Juego eliminado" + " " + nombre;
    }

    /*
    @DeleteMapping("/borrar/{nombre}")
    public String borrar(@PathVariable String nombre){
        service.borrar(nombre);
        return "Juego eliminado" + " " + nombre;
    }    Este metodo borra directamente desde la URL y no mediante JSON
    */
    
    @PutMapping("/actualizar")
    public String modificar(@RequestBody java.util.Map<String, String> body){
        String nombreAntiguo = body.get("nombreAntiguo");
        String nombreNuevo = body.get("nombreNuevo");
        service.modificar(nombreAntiguo,nombreNuevo);
        return "Juego modificado su nombre nuevo es:" + nombreNuevo;
    }


}
