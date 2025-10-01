package fiap.com.br.Mottu.aluguel.dto;

import fiap.com.br.Mottu.aluguel.Aluguel;
import fiap.com.br.Mottu.cliente.Cliente;
import fiap.com.br.Mottu.motos.Moto;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

public record AluguelForm(
        @NotNull(message = "{aluguel.cliente.notnull}")
        Cliente cliente,

        @NotNull(message = "{aluguel.moto.notnull}")
        Moto moto,

        @NotNull(message = "{aluguel.datainicio.notnull}")
        LocalDate dataInicio,

        @NotNull(message = "{aluguel.datafim.notnull}")
        LocalDate dataFim
) {
    public Aluguel toModel(){
        Aluguel aluguel = new Aluguel();
        aluguel.setCliente(cliente);
        aluguel.setMoto(moto);
        aluguel.setDataInicio(dataInicio);
        aluguel.setDataFim(dataFim);
        return aluguel;
    }

}
