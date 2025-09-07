package com.saccomizi.account.management.controller;

import com.saccomizi.account.management.dto.DepositTransactionDto;
import com.saccomizi.account.management.service.DepositTxEventService;
import com.saccomizi.account.management.streaming.model.DepositCreditEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deposits")
public class DepositsController {
    private final DepositTxEventService depositTxEventService;

   DepositsController (DepositTxEventService depositTxEventService) {
       this.depositTxEventService = depositTxEventService;
   }

    @PostMapping
    public DepositTransactionDto credit(@RequestBody DepositTransactionDto depositTransactionDto) {
        DepositCreditEvent depositCreditEvent = new DepositCreditEvent();
        depositCreditEvent.setMemberId(depositTransactionDto.getMemberId());
        depositCreditEvent.setAmount(depositTransactionDto.getAmount());
        depositCreditEvent.setAccountNumber(depositTransactionDto.getAccountNumber());

        this.depositTxEventService.dispatchDepositTxEvent(depositCreditEvent);

        return depositTransactionDto;
    }
}
