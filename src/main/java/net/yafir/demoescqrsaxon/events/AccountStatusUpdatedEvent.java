package net.yafir.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.yafir.demoescqrsaxon.enums.AccountStatus;


@Getter @AllArgsConstructor
public class AccountStatusUpdatedEvent {
    private String accountId;
    private AccountStatus status;
}
