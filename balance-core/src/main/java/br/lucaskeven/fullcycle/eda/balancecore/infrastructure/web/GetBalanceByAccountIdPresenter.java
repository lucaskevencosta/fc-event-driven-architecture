package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.web;

import br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid.GatBalanceByAccountIdOutput;
import br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid.GetBalanceByAccountIdOutputData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class GetBalanceByAccountIdPresenter implements GatBalanceByAccountIdOutput {

    GetBalanceByAccountIdResponseDTO response;

    @Override
    public void present(GetBalanceByAccountIdOutputData data) {
        response = new GetBalanceByAccountIdResponseDTO(
                data.accountId(), data.amount()
        );
    }

    public ResponseEntity<GetBalanceByAccountIdResponseDTO> toRest() {
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
