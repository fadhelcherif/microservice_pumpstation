package tn.itbs.gateway.filters;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JournalisationFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String methode = exchange.getRequest().getMethod().name();
        String chemin = exchange.getRequest().getURI().getPath();
        long debut = System.currentTimeMillis();
        System.out.println("Requete : " + methode + " " + chemin);

        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            long duree = System.currentTimeMillis() - debut;
            System.out.println("Reponse : " + exchange.getResponse().getStatusCode() + " en " + duree + " ms");
        }));
    }
}