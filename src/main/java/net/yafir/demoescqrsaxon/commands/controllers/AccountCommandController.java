package net.yafir.demoescqrsaxon.commands.controllers;

import net.yafir.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.yafir.demoescqrsaxon.commands.dtos.addNewAccountRequestDTO;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;

    public AccountCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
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
    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();

    }
}