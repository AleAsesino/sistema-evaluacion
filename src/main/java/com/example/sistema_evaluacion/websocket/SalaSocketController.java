package com.example.sistema_evaluacion.websocket;

import com.example.sistema_evaluacion.dto.SalaUsuarioDTO;
import com.example.sistema_evaluacion.service.SalaSocketService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class SalaSocketController {
    private final SalaSocketService salaSocketService;

    public SalaSocketController(SalaSocketService salaSocketService) {
        this.salaSocketService = salaSocketService;
    }

    @MessageMapping("/sala/unirse")
    public void unirse(
            @Payload SalaUsuarioDTO dto,
            SimpMessageHeaderAccessor headers
    ) {
        String sessionId = headers.getSessionId();
        salaSocketService.agregarUsuario(
                dto.codigo(),
                sessionId,
                dto.dto()
        );
    }


}
