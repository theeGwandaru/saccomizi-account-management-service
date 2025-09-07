package com.saccomizi.account.management.service;

import com.saccomizi.account.management.streaming.model.DepositCreditEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class DepositTxEventService {

    @Autowired
    private KafkaTemplate<Object, Object> kafkaTemplate;

    public void dispatchDepositTxEvent(DepositCreditEvent depositCreditEvent) {
        this.kafkaTemplate.send("deposit-account-topic", depositCreditEvent);
    }
}
