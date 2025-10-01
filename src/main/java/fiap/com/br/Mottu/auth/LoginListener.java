package fiap.com.br.Mottu.auth;

import fiap.com.br.Mottu.cliente.ClienteService;
import fiap.com.br.Mottu.mecanico.MecanicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoginListener implements ApplicationListener<AuthenticationSuccessEvent> {

    private final ClienteService clienteService;
    private final MecanicoService mecanicoService;

    @Override
    public void onApplicationEvent(AuthenticationSuccessEvent event) {
        if (event.getAuthentication() instanceof OAuth2AuthenticationToken oauth) {
            OAuth2User user = (OAuth2User) oauth.getPrincipal();
            String registrationId = oauth.getAuthorizedClientRegistrationId();

            if ("google-cliente".equals(registrationId)) {
                clienteService.register(user);
            } else if ("google-mecanico".equals(registrationId)) {
                mecanicoService.register(user);
            }
        }
    }
}
