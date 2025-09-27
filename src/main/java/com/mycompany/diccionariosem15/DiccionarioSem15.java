/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diccionariosem15;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author SERVER
 */
public class DiccionarioSem15 {

    public static void main(String[] args) {
        
        // 1. Crear un diccionario con informacion personal
        Map<String, Object> informacionPersonal = new LinkedHashMap<>();
        
        informacionPersonal.put("Nombre", "Klever Monteros");
        informacionPersonal.put("Edad", 28);
        informacionPersonal.put("Ciudad", "Cayambe");
        informacionPersonal.put("Profesion", "Ing. TIC");
        
        // 2. Acceder y modificar el valor de la clave "Ciudad"
        String ciudadActual = (String) informacionPersonal.get("Ciudad");
        System.out.println("Ciudad actual: " + ciudadActual);
        informacionPersonal.put("Ciudad", "Quito");
        System.out.println("Nueva ciudad: " + informacionPersonal.get("Ciudad"));
        
        // 3. Agregar una nueva clave-valor (ejemplo: especialidad)
        informacionPersonal.put("Especialidad", "Programacion");
        System.out.println("Se agrego la especialidad.");
        
        // 4. Verificar si la clave "Telefono" existe
        if (!informacionPersonal.containsKey("Telefono")) {
            informacionPersonal.put("Telefono", "0987654321");
            System.out.println("Se agrego el telefono.");
        }
        
        // 5. Eliminar la clave "Edad"
        informacionPersonal.remove("Edad");
        System.out.println("La clave 'Edad' ha sido eliminada.");
        
        // 6. Imprimir el diccionario final
        System.out.println("\nDiccionario final:");
        for (Map.Entry<String, Object> entry : informacionPersonal.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
