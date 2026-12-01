package pe.edu.uni.demoreceta;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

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