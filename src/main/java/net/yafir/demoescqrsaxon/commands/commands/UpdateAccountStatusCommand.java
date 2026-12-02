
package net.yafir.demoescqrsaxon.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.yafir.demoescqrsaxon.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateAccountStatusCommand {

    @TargetAggregateIdentifier
    private String id;

    private AccountStatus status;
}
