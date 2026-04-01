package com.example.oauthdemo.Security;

import com.example.oauthdemo.Entity.User;
import com.example.oauthdemo.Repository.UserServiceRepo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

@RequiredArgsConstructor
@Component
@Slf4j
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {
    private final UserServiceRepo userServiceRepo;
    private final JwtUtil jwtUtil;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = oAuth2AuthenticationToken.getPrincipal();

        Map<String, Object> attributes = oAuth2User.getAttributes();
        System.out.println("All OAuth Attributes:");
        attributes.forEach((key, value) -> {
            System.out.println(key + " : " + value);
        });


        String registrationId = oAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
        User user = userServiceRepo.processOauth2User(oAuth2User, registrationId);
        String token = jwtUtil.generateToken(user.getEmail());
        log.info(token);

        String redirectUrl = "http://localhost:5173/oauth-success?token=" + token;

        response.sendRedirect(redirectUrl);
    }
}
