package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* loaded from: classes2.dex */
public final class SecretKeyAccess {
    private static final SecretKeyAccess INSTANCE = new SecretKeyAccess();

    private SecretKeyAccess() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SecretKeyAccess instance() {
        return INSTANCE;
    }

    public static SecretKeyAccess requireAccess(SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess != null) {
            return secretKeyAccess;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
