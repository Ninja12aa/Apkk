package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.aead.internal.AesGcmSiv;
import com.google.crypto.tink.subtle.EngineFactory;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public abstract class AesGcmSiv implements Aead {
    private static final ThreadLocal localAesGcmSivCipher = new ThreadLocal() { // from class: com.google.crypto.tink.aead.subtle.AesGcmSiv.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Cipher initialValue() {
            try {
                Cipher cipher = (Cipher) EngineFactory.CIPHER.getInstance("AES/GCM-SIV/NoPadding");
                if (com.google.crypto.tink.aead.internal.AesGcmSiv.isAesGcmSivCipher(cipher)) {
                    return cipher;
                }
                return null;
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher cipherSupplier() {
        try {
            Cipher cipher = (Cipher) localAesGcmSivCipher.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e);
        }
    }

    public static Aead create(AesGcmSivKey aesGcmSivKey) {
        return com.google.crypto.tink.aead.internal.AesGcmSiv.create(aesGcmSivKey, new AesGcmSiv.ThrowingSupplier() { // from class: com.google.crypto.tink.aead.subtle.AesGcmSiv$$ExternalSyntheticLambda0
            @Override // com.google.crypto.tink.aead.internal.AesGcmSiv.ThrowingSupplier
            public final Object get() {
                Cipher cipherSupplier;
                cipherSupplier = AesGcmSiv.cipherSupplier();
                return cipherSupplier;
            }
        });
    }
}
