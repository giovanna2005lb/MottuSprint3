package fiap.com.br.Mottu.aluguel;

import fiap.com.br.Mottu.cliente.Cliente;
import fiap.com.br.Mottu.motos.Moto;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AluguelService {

    private final AluguelRepository aluguelRepository;
    private final MessageSource messageSource;

    public AluguelService(AluguelRepository aluguelRepository, MessageSource messageSource) {
        this.aluguelRepository = aluguelRepository;
        this.messageSource = messageSource;
    }

    public List<Aluguel> getAllAlugueis() {
        return aluguelRepository.findAll();
    }

    public Aluguel save(Aluguel aluguel) {
        return aluguelRepository.save(aluguel);
    }

    public void delete(Long id) {
        var message = messageSource.getMessage("aluguel.not.found", null, LocaleContextHolder.getLocale());
        aluguelRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(message));
        aluguelRepository.deleteById(id);
    }

    public Aluguel getById(Long id) {
        var message = messageSource.getMessage("aluguel.not.found", null, LocaleContextHolder.getLocale());
        return aluguelRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(message));
    }

    public List<Aluguel> getByCliente(Cliente cliente) {
        return aluguelRepository.findByCliente(cliente);
    }

    public List<Aluguel> getByMoto(Moto moto) {
        return aluguelRepository.findByMoto(moto);
    }

    public List<Aluguel> getAlugueisAtivos() {
        LocalDate hoje = LocalDate.now();
        return aluguelRepository.findByDataFimGreaterThanEqual(hoje);
    }
}
