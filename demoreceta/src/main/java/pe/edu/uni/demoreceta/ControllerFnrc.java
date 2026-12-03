package pe.edu.uni.demoreceta;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

/*
./gradlew bootRun
~/artemis-broker/bin/artemis queue stat --user admin --password admin

{
  "paciente": "María Torres",
  "medico": "Dr. Carlos Ramírez",
  "fecha": "2026-11-30",
  "medicamentos": [
    { "nombre": "Amoxicilina 500mg", "dosis": "1 cápsula", "frecuencia": "cada 8 horas", "duracionDias": 7 },
    { "nombre": "Paracetamol 500mg", "dosis": "1 tableta", "frecuencia": "cada 6 horas", "duracionDias": 3 },
    { "nombre": "Ibuprofeno 400mg", "dosis": "1 tableta", "frecuencia": "cada 12 horas", "duracionDias": 5 }
  ]
}
*/

@RestController
public class ControllerFnrc {

    @Autowired
    JmsTemplate jmsTemplate;

    @PostMapping("/enviar-fnrc")
    public Map<String, Object> enviar(@RequestBody Map<String, Object> receta) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(receta);
        jmsTemplate.convertAndSend("fnrc", json);
        System.out.println(">>> Receta enviada a la cola fnrc: " + json);
        return receta;
    }
}