package fiap.com.br.Mottu.mecanico;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MecanicoService {

    private final MecanicoRepository mecanicoRepository;

    public MecanicoService(MecanicoRepository mecanicoRepository){
        this.mecanicoRepository = mecanicoRepository;
    }

    public Mecanico register(OAuth2User principal) {
        var email = principal.getAttributes().get("email").toString();
        var optionalMecanico = mecanicoRepository.findByEmail(email);

        if(optionalMecanico.isEmpty()){
            var mecanico = new Mecanico();
            mecanico.setEmail(email);
            mecanico.setNome(principal.getAttributes().get("name").toString());
            return mecanicoRepository.save(mecanico);
        }

        return optionalMecanico.get();
    }

}
