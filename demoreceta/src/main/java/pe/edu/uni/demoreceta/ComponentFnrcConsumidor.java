package pe.edu.uni.demoreceta;

import java.util.List;
import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentFnrcConsumidor {

    @JmsListener(destination = "fnrc")
    @SuppressWarnings("unchecked")
    public void recibir(String mensaje) {
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> receta = om.readValue(mensaje, Map.class);

        System.out.println("Receta recibida: ");
        System.out.println("Paciente: " + receta.get("paciente"));
        System.out.println("Médico: " + receta.get("medico"));
        System.out.println("Fecha: " + receta.get("fecha"));

        List<Map<String, Object>> medicamentos =
            (List<Map<String, Object>>) receta.get("medicamentos");

        for (Map<String, Object> m : medicamentos) {
            System.out.println(" - " + m.get("nombre")
                + " | dosis: " + m.get("dosis")
                + " | frecuencia: " + m.get("frecuencia")
                + " | duración: " + m.get("duracionDias") + " días");
        }
    }
}