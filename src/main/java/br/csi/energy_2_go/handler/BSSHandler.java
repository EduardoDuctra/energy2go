package br.csi.energy_2_go.handler;

import br.csi.energy_2_go.model.BSS;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/bss")
public class BSSHandler extends BaseHandler {

    private ObjectMapper mapper = new ObjectMapper();

    @OnMessage
    public String handleMessage(String message) {
        System.out.println("[BSSHandler - funcao handleMessage]: " + message);
        return message;
    }


    @Override
    protected boolean canHandle(String message) {
        // Processa apenas mensagens relacionadas a bss
        return message.contains("BAT");
    }


    @Override
    protected void process(String message) {
        try {

            BSS bss = mapper.readValue(message, BSS.class);


            System.out.println("[BSSHandler - processado] serieNumber: " + bss.getSerieNumber());
            System.out.println("[BSSHandler - processado] model: " + bss.getModel());
            System.out.println("[BSSHandler - processado] vendor: " + bss.getVendor());
            System.out.println("[BSSHandler - processado] firmwareVersion: " + bss.getFirmwareVersion());
            System.out.println("[BSSHandler - processado] power: " + bss.getPower());
            System.out.println("[BSSHandler - processado] stationStatus: " + bss.getStationStatus());
            System.out.println("[BSSHandler - processado] injected: " + bss.getInjected());
            System.out.println("[BSSHandler - processado] received: " + bss.getReceived());

        } catch (JsonProcessingException e) {
            System.out.println("[BSSHandler - erro ao processar JSON]: " + e.getMessage());
        }
    }
}
