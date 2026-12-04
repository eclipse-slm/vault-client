package org.eclipse.slm.vault.client.auth;

import org.eclipse.slm.vault.client.feign.auth.AuthRequestInterceptor;

public class VaultJwtAuthentication extends VaultAuthentication {

    private final String vaultUrl;
    private final String jwt;

    public VaultJwtAuthentication(String vaultUrl, String jwt) {
        super(VaultAuthenticationType.JWT);
        this.vaultUrl = vaultUrl;
        this.jwt = jwt;
    }

    public String getJwt() {
        return jwt;
    }

    public AuthRequestInterceptor getAuthRequestInterceptor() {
        return new VaultJwtAuthRequestInterceptor(this.vaultUrl, this.jwt);
    }
}
