package zendesk.chat;

/* loaded from: classes3.dex */
public interface AuthenticationStorage {
    void clearAuthenticationWrapper();

    AuthenticationWrapper loadAuthenticationWrapper();

    void saveAuthenticationWrapper(AuthenticationWrapper authenticationWrapper);

    /* loaded from: classes3.dex */
    public static class InMemory implements AuthenticationStorage {
        private AuthenticationWrapper authenticationWrapper = null;

        @Override // zendesk.chat.AuthenticationStorage
        public void saveAuthenticationWrapper(AuthenticationWrapper authenticationWrapper) {
            this.authenticationWrapper = authenticationWrapper;
        }

        @Override // zendesk.chat.AuthenticationStorage
        public AuthenticationWrapper loadAuthenticationWrapper() {
            return this.authenticationWrapper;
        }

        @Override // zendesk.chat.AuthenticationStorage
        public void clearAuthenticationWrapper() {
            this.authenticationWrapper = null;
        }
    }
}
