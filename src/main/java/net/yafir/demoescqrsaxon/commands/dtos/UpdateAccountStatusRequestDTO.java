package net.yafir.demoescqrsaxon.commands.dtos;

import net.yafir.demoescqrsaxon.enums.AccountStatus;

public record UpdateAccountStatusRequestDTO(
        String accountId, AccountStatus status){
}
