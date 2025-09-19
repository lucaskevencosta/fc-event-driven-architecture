package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.web;

import br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid.GetBalanceByAccountIdInput;
import br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid.GetBalanceByAccountIdUsecase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class GetBalanceByAccountIdController {
    GetBalanceByAccountIdUsecase usecase;

    public GetBalanceByAccountIdController(GetBalanceByAccountIdUsecase usecase) {
        this.usecase = usecase;
    }

    @GetMapping(value = "/balance/{accountId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Consulta o saldo",
            description = "Consulta o saldo da conta informada via accountId.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Success")
            }
    )
    public ResponseEntity<GetBalanceByAccountIdResponseDTO> getBalanceByAccountId(@PathVariable UUID accountId) {
        GetBalanceByAccountIdPresenter presenter = new GetBalanceByAccountIdPresenter();
        usecase.execute(new GetBalanceByAccountIdInput(accountId), presenter);
        return presenter.toRest();
    }
}
