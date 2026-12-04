package org.eclipse.slm.vault.client.auth;

import org.eclipse.slm.vault.client.feign.auth.AuthRequestInterceptor;
import org.eclipse.slm.vault.client.feign.auth.BearerTokenAuthRequestInterceptor;

public class VaultTokenAuthentication extends VaultAuthentication {

    private final String token;

    public VaultTokenAuthentication(String token) {
        super(VaultAuthenticationType.TOKEN);
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public AuthRequestInterceptor getAuthRequestInterceptor() {
        return new BearerTokenAuthRequestInterceptor(this.token);
    }
}
