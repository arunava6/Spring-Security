package com.example.oauthdemo.Service.Impl;

import com.example.oauthdemo.Entity.ProviderType;
import com.example.oauthdemo.Entity.User;
import com.example.oauthdemo.Repository.UserRepo;
import com.example.oauthdemo.Repository.UserServiceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OAuth2ServiceImpl implements UserServiceRepo {

    private final UserRepo userRepo;

    @Override
    public User processOauth2User(OAuth2User oAuth2User, String registrationId) {
        ProviderType providerType = ProviderType.valueOf(registrationId.toUpperCase());

        String providerId = extractProviderId(providerType, oAuth2User);
        String userEmail = extractUserEmail(providerType, oAuth2User);

        return userRepo.findByEmail(userEmail)
                .map(existingUser -> {
                    if (existingUser.getProviderType() == ProviderType.LOCAL) {
                        throw new IllegalStateException("User already registered with email/password");
                    }
                    return existingUser;
                })
                .orElseGet(() -> {
                    String name = oAuth2User.getAttribute("name");
                    if (name == null) {
                        name = "OAuth User"; // fallback
                    }
                    User user = new User();
                    user.setEmail(userEmail);
                    user.setName(name);
                    user.setProviderType(providerType);
                    user.setProviderId(providerId);
                    user.setPassword(null);
                    user.setCreatedAt(LocalDateTime.now());

                    return userRepo.save(user);
                });
    }

    private String extractProviderId(ProviderType providerType, OAuth2User oAuth2User) {
        if (providerType == ProviderType.GOOGLE) {
            return oAuth2User.getAttribute("sub");
        }
        throw new IllegalArgumentException("Unsupported provider");
    }

    private String extractUserEmail(ProviderType providerType, OAuth2User oAuth2User) {

        if (providerType == ProviderType.GOOGLE) {
            String email = oAuth2User.getAttribute("email");
            if (email == null) {
                throw new IllegalStateException("Email not found from Google OAuth");
            }
            return email;
        }
        throw new IllegalArgumentException("Unsupported provider");
    }
}