package fiap.com.br.Mottu.cliente;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public Cliente register(OAuth2User principal) {
        var optionalCliente = clienteRepository.findByEmail(principal.getAttributes().get("email").toString());

        if(optionalCliente.isEmpty()){
            return clienteRepository.save(new Cliente());
        }

        return optionalCliente.get();

    }


}
