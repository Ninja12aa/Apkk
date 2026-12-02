package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* loaded from: classes2.dex */
public abstract class Random {
    private static final ThreadLocal localRandom = new ThreadLocal() { // from class: com.google.crypto.tink.internal.Random.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SecureRandom initialValue() {
            return Random.access$000();
        }
    };

    static /* synthetic */ SecureRandom access$000() {
        return newDefaultSecureRandom();
    }

    private static SecureRandom create() {
        Provider providerOrNull = ConscryptUtil.providerOrNull();
        if (providerOrNull != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerOrNull);
            } catch (GeneralSecurityException unused) {
            }
        }
        Provider providerWithReflectionOrNull = ConscryptUtil.providerWithReflectionOrNull();
        if (providerWithReflectionOrNull != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerWithReflectionOrNull);
            } catch (GeneralSecurityException unused2) {
            }
        }
        return new SecureRandom();
    }

    private static SecureRandom newDefaultSecureRandom() {
        SecureRandom create = create();
        create.nextLong();
        return create;
    }

    public static byte[] randBytes(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) localRandom.get()).nextBytes(bArr);
        return bArr;
    }
}
