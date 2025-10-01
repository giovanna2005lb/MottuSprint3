package fiap.com.br.Mottu.mecanico;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MecanicoRepository extends JpaRepository<Mecanico, Long> {
    Optional<Mecanico> findByEmail(String email);
}
