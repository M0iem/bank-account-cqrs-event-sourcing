package net.yafir.demoescqrsaxon.commands.dtos;

import net.yafir.demoescqrsaxon.query.entities.Account;
import net.yafir.demoescqrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(
        Account account,
        List<AccountOperation> operations
) {
}