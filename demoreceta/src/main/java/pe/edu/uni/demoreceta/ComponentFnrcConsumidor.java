package pe.edu.uni.demoreceta;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentFnrcConsumidor {

    @JmsListener(destination = "fnrc")
    public void recibir(String mensaje) {
        ObjectMapper om = new ObjectMapper();
        RecetaMedica r = om.readValue(mensaje, RecetaMedica.class);

        System.out.println("=== Receta recibida ===");
        System.out.println("Paciente: " + r.paciente());
        System.out.println("Médico: " + r.medico());
        System.out.println("Fecha: " + r.fecha());
        for (MedicamentoItem m : r.medicamentos()) {
            System.out.println(" - " + m.nombre()
                + " | dosis: " + m.dosis()
                + " | frecuencia: " + m.frecuencia()
                + " | duración: " + m.duracionDias() + " días");
        }
    }
}