package net.yafir.demoescqrsaxon.query.handlers;

import net.yafir.demoescqrsaxon.commands.dtos.AccountStatementResponseDTO;
import net.yafir.demoescqrsaxon.query.entities.Account;
import net.yafir.demoescqrsaxon.query.entities.AccountOperation;
import net.yafir.demoescqrsaxon.query.queries.GetAccountStatementQuery;
import net.yafir.demoescqrsaxon.query.queries.GetAllAccountsQuery;
import net.yafir.demoescqrsaxon.query.queries.WatchEventQuery;
import net.yafir.demoescqrsaxon.query.repository.AccountRepository;
import net.yafir.demoescqrsaxon.query.repository.OperationRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component

public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }
    @QueryHandler
    public List<Account> on (GetAllAccountsQuery query){
        return accountRepository.findAll();
    }
    @QueryHandler
    public AccountStatementResponseDTO on(GetAccountStatementQuery query) {
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());

        return new AccountStatementResponseDTO(account, operations);
    }
    @QueryHandler
    public AccountOperation on(WatchEventQuery query) {
        return AccountOperation.builder().build();
    }
}
