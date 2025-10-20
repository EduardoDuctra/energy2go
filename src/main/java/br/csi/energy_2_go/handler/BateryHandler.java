package br.csi.energy_2_go.handler;


import br.csi.energy_2_go.model.BSS;
import br.csi.energy_2_go.model.Batery;
import br.csi.energy_2_go.model.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.OnMessage;
import jakarta.websocket.server.ServerEndpoint;

import java.util.List;


@ServerEndpoint("/batery")
public class BateryHandler extends BaseHandler {

    private ObjectMapper mapper = new ObjectMapper();

    @OnMessage
    public String handleMessage(String message) {
        System.out.println("[BateryHandler - funcao handleMessage]: " + message);
        return message;
    }


    @Override
    protected boolean canHandle(String message) {
        // Processa apenas mensagens relacionadas a baterias
        return message.contains("BAT");
    }

    @Override
    protected void process(String message) {

        try {

            Batery batery = mapper.readValue(message, Batery.class);


            System.out.println("[BateryHandler - processado] serieNumber: " + batery.getSerieNumber());
            System.out.println("[BateryHandler - processado] model: " + batery.getModel());
            System.out.println("[BateryHandler - processado] vendor: " + batery.getVendor());
            System.out.println("[BateryHandler - processado] maxCapacity: " + batery.getMaxCapacity());
            System.out.println("[BateryHandler - processado] chargePercentage: " + batery.getChargePercentage());
            System.out.println("[BateryHandler - processado] chargeStatus: " + batery.isChargeStatus());

        } catch (JsonProcessingException e) {
            System.out.println("[BateryHandler - erro ao processar JSON]: " + e.getMessage());
        }
    }
}


