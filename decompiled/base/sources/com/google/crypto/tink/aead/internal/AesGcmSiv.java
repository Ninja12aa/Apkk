package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.Hex;
import com.google.crypto.tink.subtle.Random;
import com.google.crypto.tink.subtle.Validators;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class AesGcmSiv implements Aead {
    private final ThrowingSupplier cipherSupplier;
    private final SecretKey keySpec;
    private final byte[] outputPrefix;
    private static final byte[] testPlaintext = Hex.decode("7a806c");
    private static final byte[] testAad = Hex.decode("46bb91c3c5");
    private static final byte[] testKey = Hex.decode("36864200e0eaf5284d884a0e77d31646");
    private static final byte[] testNounce = Hex.decode("bae8e37fc83441b16034566b");
    private static final byte[] testResult = Hex.decode("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* loaded from: classes.dex */
    public interface ThrowingSupplier {
        Object get();
    }

    public static boolean isAesGcmSivCipher(Cipher cipher) {
        try {
            cipher.init(2, new SecretKeySpec(testKey, "AES"), getParams(testNounce));
            cipher.updateAAD(testAad);
            byte[] bArr = testResult;
            return Bytes.equal(cipher.doFinal(bArr, 0, bArr.length), testPlaintext);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public static Aead create(AesGcmSivKey aesGcmSivKey, ThrowingSupplier throwingSupplier) {
        if (!isAesGcmSivCipher((Cipher) throwingSupplier.get())) {
            throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
        }
        return new AesGcmSiv(aesGcmSivKey.getKeyBytes().toByteArray(InsecureSecretKeyAccess.get()), aesGcmSivKey.getOutputPrefix().toByteArray(), throwingSupplier);
    }

    private AesGcmSiv(byte[] bArr, byte[] bArr2, ThrowingSupplier throwingSupplier) {
        this.outputPrefix = bArr2;
        Validators.validateAesKeySize(bArr.length);
        this.keySpec = new SecretKeySpec(bArr, "AES");
        this.cipherSupplier = throwingSupplier;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(byte[] bArr, byte[] bArr2) {
        Cipher cipher = (Cipher) this.cipherSupplier.get();
        int length = bArr.length;
        byte[] bArr3 = this.outputPrefix;
        if (length > 2147483619 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] copyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + bArr.length + 16);
        byte[] randBytes = Random.randBytes(12);
        System.arraycopy(randBytes, 0, copyOf, this.outputPrefix.length, 12);
        cipher.init(1, this.keySpec, getParams(randBytes));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int doFinal = cipher.doFinal(bArr, 0, bArr.length, copyOf, this.outputPrefix.length + 12);
        if (doFinal == bArr.length + 16) {
            return copyOf;
        }
        throw new GeneralSecurityException(String.format("encryption failed; AES-GCM-SIV tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(doFinal - bArr.length)));
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = this.outputPrefix;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!Util.isPrefix(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = (Cipher) this.cipherSupplier.get();
        cipher.init(2, this.keySpec, getParams(bArr, this.outputPrefix.length, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        byte[] bArr4 = this.outputPrefix;
        return cipher.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
    }

    private static AlgorithmParameterSpec getParams(byte[] bArr) {
        return getParams(bArr, 0, bArr.length);
    }

    private static AlgorithmParameterSpec getParams(byte[] bArr, int i, int i2) {
        return new GCMParameterSpec(128, bArr, i, i2);
    }
}
