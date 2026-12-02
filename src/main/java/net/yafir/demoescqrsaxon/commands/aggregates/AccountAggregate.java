
package net.yafir.demoescqrsaxon.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.yafir.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.yafir.demoescqrsaxon.commands.commands.CreditAccountCommand;
import net.yafir.demoescqrsaxon.commands.commands.DebitAccountCommand;
import net.yafir.demoescqrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.yafir.demoescqrsaxon.enums.AccountStatus;
import net.yafir.demoescqrsaxon.events.*;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {

    @AggregateIdentifier
    private String accountId;

    private double balance;
    private AccountStatus status;

    // Empty constructor required by Axon
    public AccountAggregate() {
    }

    // 1. Create Account
    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {

        log.info("############# AddAccountCommand Received");

        if (command.getInitialBalance() <= 0) {
            throw new IllegalArgumentException("Balance must be positive.");
        }

        AggregateLifecycle.apply(
                new AccountCreatedEvent(
                        command.getId(),
                        command.getInitialBalance(),
                        AccountStatus.CREATED,
                        command.getCurrency()
                )
        );

        // 2. Activate Account
        AggregateLifecycle.apply(
                new AccountaActivatedEvent(
                        command.getId(),
                        AccountStatus.ACTIVATED
                )
        );
    }

    // Handle AccountCreatedEvent
    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {

        log.info("############# AccountCreatedEvent occurred");

        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
    }

    // Handle AccountActivatedEvent
    @EventSourcingHandler
    public void on(AccountaActivatedEvent event) {

        log.info("############# AccountActivatedEvent occurred");

        this.status = event.getStatus();
    }

    // 3. Credit Account
    @CommandHandler
    public void handle(CreditAccountCommand command) {

        log.info("############# CreditAccountCommand Received");

        if (!status.equals(AccountStatus.ACTIVATED)) {
            throw new RuntimeException(
                    "The account " + command.getId() + " is not activated"
            );
        }

        if (command.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        AggregateLifecycle.apply(
                new AccountCreditedEvent(
                        command.getId(),
                        command.getAmount(),
                        this.status,
                        command.getCurrency()
                )
        );
    }

    // Handle AccountCreditedEvent
    @EventSourcingHandler
    public void on(AccountCreditedEvent event) {

        log.info("############# AccountCreditedEvent occurred");

        this.balance += event.getAmount();
    }

    // 4. Debit Account
    @CommandHandler
    public void handle(DebitAccountCommand command) {

        log.info("############### DebitAccountCommand Received ################");
        if (status != AccountStatus.ACTIVATED) {
            throw new RuntimeException(
                    "The account " + command.getId() + " is not activated"
            );
        }

        if (command.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        if (balance < command.getAmount()) {
            throw new RuntimeException("Balance Not Sufficient Exception");
        }

        AggregateLifecycle.apply(
                new AccountDebitedEvent(
                        command.getId(),
                        command.getAmount(),
                        this.status,
                        command.getCurrency()
                )
        );
    }
    // 5. Update Account Status
    @CommandHandler
    public void handle(UpdateAccountStatusCommand command) {

        log.info("############### UpdateAccountStatusCommand Received ################");

        if (command.getStatus() == status) {
            throw new RuntimeException(
                    "This account " + command.getId()
                            + " is already in status " + command.getStatus()
            );
        }

        AggregateLifecycle.apply(
                new AccountStatusUpdatedEvent(
                        command.getId(),
                        command.getStatus()
                )
        );
    }

    // Handle AccountStatusUpdatedEvent
    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event) {

        log.info("############### AccountStatusUpdatedEvent occurred ################");

        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }

}
