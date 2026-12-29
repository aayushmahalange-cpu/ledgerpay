package com.project.ledgerpay.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;

public class JwtAuthenticationToken extends AbstractAuthenticationToken {

    private final String token;

    public JwtAuthenticationToken(String token){
        super(AuthorityUtils.NO_AUTHORITIES);
        this.token=token;
        setAuthenticated(false);
    }

    public String getToken() {return token;}

    @Override
    public Object getCredentials(){ return token;}

    @Override
    public Object getPrincipal(){return null;}
}
