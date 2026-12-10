package cl.gotyshop;
import java.security.Principal;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
@Configuration @RestController
public class Seguridad {
    @Bean UserDetailsService usuarios(@Value("${GOTY_ADMIN_PASSWORD}") String clave) {
        return new InMemoryUserDetailsManager(User.withUsername("admin")
            .password(new BCryptPasswordEncoder().encode(clave)).roles("ADMIN").build());
    }
    @Bean BCryptPasswordEncoder encoder() { return new BCryptPasswordEncoder(); }
    @GetMapping("/api/sesion") Map<String,Object> sesion(Principal usuario, CsrfToken csrf) {
        return Map.of("autenticado",usuario!=null,"csrf",csrf.getToken());
    }
    @Bean SecurityFilterChain filtros(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(a -> a.requestMatchers(HttpMethod.GET,"/api/productos","/api/sesion").permitAll()
            .anyRequest().hasRole("ADMIN"))
            .formLogin(f -> f.loginProcessingUrl("/api/login")
                .successHandler((q,r,u)->r.setStatus(204)).failureHandler((q,r,e)->r.setStatus(401)).permitAll())
            .logout(l -> l.logoutUrl("/api/logout").logoutSuccessHandler((q,r,u)->r.setStatus(204)))
            .exceptionHandling(e -> e.authenticationEntryPoint((q,r,x)->r.setStatus(401))).build();
    }
}
