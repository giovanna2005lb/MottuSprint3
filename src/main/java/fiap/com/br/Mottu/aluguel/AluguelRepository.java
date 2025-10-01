package fiap.com.br.Mottu.aluguel;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AluguelRepository extends JpaRepository<Aluguel,Long> {
    List<Aluguel> findByCliente(fiap.com.br.Mottu.cliente.Cliente cliente);
    List<Aluguel> findByMoto(fiap.com.br.Mottu.motos.Moto moto);
    List<Aluguel> findByDataFimGreaterThanEqual(LocalDate date);
}
