package com.springsecurity.sociallogin.oauth.SocialLoginWithOauth20.Controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@Controller
public class MySecureControlhttps://github.com/sachinrkeche/SocialLoginWithOauth2.0.gitler {
    @GetMapping("/secure")
    public String securePageAccess(Authentication authentication) {
        if(authentication instanceof UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken){
            log.info("usernamePasswordAuthenticationToken={}", usernamePasswordAuthenticationToken);
        } else if (authentication instanceof OAuth2AuthenticationToken oAuth2AuthenticationToken) {
            log.info("oAuth2AuthenticationToken={}", oAuth2AuthenticationToken);
        }
        return "secure";

    }

}
