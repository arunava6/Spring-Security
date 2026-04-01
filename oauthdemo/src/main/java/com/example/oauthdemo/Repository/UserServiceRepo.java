package com.example.oauthdemo.Repository;

import com.example.oauthdemo.Entity.User;
import org.springframework.security.oauth2.core.user.OAuth2User;

public interface UserServiceRepo {
    User processOauth2User(OAuth2User oAuth2User, String registrationId);
}
