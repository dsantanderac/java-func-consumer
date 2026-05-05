package com.function;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.EventGridTrigger;
import com.microsoft.azure.functions.annotation.FunctionName;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Azure Functions with HTTP Trigger.
 */
public class Function {
    private static final ObjectMapper mapper = new ObjectMapper();

    private final EmailService emailService = new EmailService();

    @FunctionName("usuarioCreadoConsumer")
    public void run(
            @EventGridTrigger(name = "event") String event,
            final ExecutionContext context) {

        try {
            JsonNode root = mapper.readTree(event);

            String eventType = root.get("eventType").asText();
            String subject = root.get("subject").asText();

            JsonNode data = root.get("data");

            if ("Biblioteca.UsuarioCreado".equals(eventType)) {
                String nombre = data.get("nombre").asText();
                String correo = data.get("correo").asText();

                context.getLogger().info("Evento procesado: " + eventType);
                context.getLogger().info("Subject: " + subject);
                context.getLogger().info("Email: " + nombre + " - " + correo);

                emailService.enviarBienvenida(correo, nombre);
            }

        } catch (Exception e) {
            context.getLogger().severe("Error procesando evento: " + e.getMessage());
        }
    }
}
