package net.yafir.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.yafir.demoescqrsaxon.enums.AccountStatus;


@Getter @AllArgsConstructor
public class AccountCreditedEvent {
    private String accountId;
    private double amount;
    private AccountStatus status;
    private  String currency;
}
