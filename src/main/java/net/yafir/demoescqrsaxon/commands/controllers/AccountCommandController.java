package net.yafir.demoescqrsaxon.commands.controllers;

import net.yafir.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.yafir.demoescqrsaxon.commands.commands.CreditAccountCommand;
import net.yafir.demoescqrsaxon.commands.commands.DebitAccountCommand;
import net.yafir.demoescqrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.yafir.demoescqrsaxon.commands.dtos.CreditAccountRequestDTO;
import net.yafir.demoescqrsaxon.commands.dtos.DebitAccountRequestDTO;
import net.yafir.demoescqrsaxon.commands.dtos.UpdateAccountStatusRequestDTO;
import net.yafir.demoescqrsaxon.commands.dtos.addNewAccountRequestDTO;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;
    private EventStore eventStore;


    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(
            @RequestBody addNewAccountRequestDTO request) {

        CompletableFuture<String> send = commandGateway.send(
                new AddAccountCommand(
                        UUID.randomUUID().toString(),
                        request.initialBalance(),
                        request.currency()
                )
        );

        return send;
    }
    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(
            @RequestBody CreditAccountRequestDTO request) {

        CompletableFuture<String> send = commandGateway.send(
                new CreditAccountCommand(
                        request.accountId(),
                        request.amount(),
                        request.currency()
                )
        );

        return send;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(
            @RequestBody DebitAccountRequestDTO request) {

        CompletableFuture<String> send = commandGateway.send(
                new DebitAccountCommand(
                        request.accountId(),
                        request.amount(),
                        request.currency()
                )
        );

        return send;
    }
    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountStatusRequestDTO request){
    CompletableFuture<String> response = commandGateway.send(new UpdateAccountStatusCommand(
            request.accountId(),
            request.status()
    ));
            return response;

}



    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception) {
        return exception.getMessage();

    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId) {
        return eventStore.readEvents(accountId).asStream();
    }
}