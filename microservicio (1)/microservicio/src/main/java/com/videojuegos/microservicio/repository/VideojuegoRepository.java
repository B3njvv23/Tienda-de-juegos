package com.videojuegos.microservicio.repository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VideojuegoRepository {

    private List<String> juegos = new ArrayList<>();

    public VideojuegoRepository(){
        juegos.add("FIFA");
        juegos.add("Minecraft");
        juegos.add("Mario Kart");
        juegos.add("Mortal Combat");             
    }

    public List<String> ObtenerJuegos(){
        return juegos;
    }

    public String buscarJuego(String nombre){
        if (juegos.contains(nombre)){
            return nombre;
        }
        return "No encontrado";
    }

    public void agregarJuego(String nombre){
        juegos.add(nombre);
    }

    public void actualizarJuego(String nombreAntiguo, String nombreNuevo){
        int index = juegos.indexOf(nombreAntiguo);
        if(index != -1){
            juegos.set(index,nombreNuevo);
        }
    }
    
    public void borrarJuego(String nombre){
        juegos.remove(nombre);
    }
}
