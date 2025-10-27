package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.BannerAuthCom;
import feign.RequestInterceptor;
import feign.codec.ErrorDecoder;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Date;

@Configuration
@Component
@RequiredArgsConstructor
public class BannerTokenConfig {
    private String token;
    private final BannerAuthCom bannerCom;

    @Value("${bannerApiKey}")
    private String apiKey;

    @Bean
    RequestInterceptor bannerTokenInterceptor() {

        return requestTemplate -> {
            // Find existing Authorization header (case-insensitive)
            var existingHeader = requestTemplate.headers().entrySet().stream()
                    .filter(e -> e.getKey().equalsIgnoreCase("Authorization"))
                    .findFirst();

            boolean hasValidAuthHeader = existingHeader
                    .map(e -> e.getValue() != null && e.getValue().stream()
                            .anyMatch(v -> v != null && !v.isBlank()))
                    .orElse(false);

            if (hasValidAuthHeader){
								System.out.println("Header already set");
                return;
						}
            String token = getToken();
            requestTemplate.header("Authorization", token);
        };
    }

    @Bean
    ErrorDecoder bannerError() {
        return new CustomErrorDecoder();
    }

    private synchronized String getToken() {
        if (token == null || isTokenExpired()) {
            refreshToken();
        }
        return "Bearer " + token;
    }

    private boolean isTokenExpired() {
        if (token == null) {
            return true;
        }
        try {
            // validate token expired
            Claims claims = Jwts.parser()
                    .parseClaimsJws(token.replace("Bearer ", ""))
                    .getBody();
            Date expirationDate = claims.getExpiration();
            return expirationDate.before(new Date());
        } catch (Exception e) {
            // Si ocurre algún error al parsear el token, asumimos que está caducado
            return true;
        }
    }

    private void refreshToken() {
        String newToken = fetchTokenFromAuthService();
        this.token = newToken;
    }

    private String fetchTokenFromAuthService() {
        return this.bannerCom.getToken("Authorization " + this.apiKey);
    }
}
