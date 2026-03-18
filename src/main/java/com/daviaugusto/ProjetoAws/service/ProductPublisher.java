package com.daviaugusto.ProjetoAws.service;

import com.amazonaws.services.sns.AmazonSNS;
import com.amazonaws.services.sns.model.Topic;
import com.daviaugusto.ProjetoAws.enums.EventType;
import com.daviaugusto.ProjetoAws.entity.Envelope;
import com.daviaugusto.ProjetoAws.entity.ProductEvent;
import com.daviaugusto.ProjetoAws.entity.Produto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ProductPublisher {


    private AmazonSNS snsClient;
    private Topic productEventsTopic;
    private ObjectMapper objectMapper;

    public ProductPublisher(AmazonSNS snsClient, @Qualifier("productEventsTopic") Topic productEventsTopic,
                            ObjectMapper objectMapper){
        this.snsClient = snsClient;
        this.productEventsTopic = productEventsTopic;
        this.objectMapper = objectMapper;
    }

    public void publishProductEvent(Produto produto, EventType eventType, String nome){
        ProductEvent productEvent = new ProductEvent();
        productEvent.setId(produto.getId());
        productEvent.setCodigo(produto.getCodigo());
        productEvent.setNome(nome);

        Envelope envelope = new Envelope();
        envelope.setEventType(eventType);

        try {
            envelope.setData(objectMapper.writeValueAsString(productEvent));

            snsClient.publish(productEventsTopic.getTopicArn(),
                    objectMapper.writeValueAsString(envelope));

        } catch (JsonProcessingException e) {
        }


    }


}
