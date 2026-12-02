package net.yafir.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.yafir.demoescqrsaxon.enums.AccountStatus;


@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private AccountStatus status;
    private  String currency;
}
