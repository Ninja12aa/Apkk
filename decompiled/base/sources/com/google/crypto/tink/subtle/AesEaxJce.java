package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesEaxKey;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.prf.Prf;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class AesEaxJce implements Aead {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility FIPS = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    private static final ThreadLocal localCtrCipher = new ThreadLocal() { // from class: com.google.crypto.tink.subtle.AesEaxJce.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Cipher initialValue() {
            try {
                return (Cipher) EngineFactory.CIPHER.getInstance("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    };
    private final Prf cmac;
    private final int ivSizeInBytes;
    private final SecretKeySpec keySpec;
    private final byte[] outputPrefix;

    public static Aead create(AesEaxKey aesEaxKey) {
        if (!FIPS.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (aesEaxKey.getParameters().getTagSizeBytes() != 16) {
            throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + aesEaxKey.getParameters().getTagSizeBytes());
        }
        return new AesEaxJce(aesEaxKey.getKeyBytes().toByteArray(InsecureSecretKeyAccess.get()), aesEaxKey.getParameters().getIvSizeBytes(), aesEaxKey.getOutputPrefix().toByteArray());
    }

    private static Prf createCmac(byte[] bArr) {
        return new PrfAesCmac(bArr);
    }

    private AesEaxJce(byte[] bArr, int i, byte[] bArr2) {
        if (!FIPS.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i != 12 && i != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.ivSizeInBytes = i;
        Validators.validateAesKeySize(bArr.length);
        this.keySpec = new SecretKeySpec(bArr, "AES");
        this.cmac = createCmac(bArr);
        this.outputPrefix = bArr2;
    }

    private byte[] omac(int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3 + 16];
        bArr2[15] = (byte) i;
        System.arraycopy(bArr, i2, bArr2, 16, i3);
        return this.cmac.compute(bArr2, 16);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = this.outputPrefix;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i = this.ivSizeInBytes;
        if (length > (length2 - i) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] copyOf = Arrays.copyOf(bArr3, bArr3.length + i + bArr.length + 16);
        byte[] randBytes = Random.randBytes(this.ivSizeInBytes);
        System.arraycopy(randBytes, 0, copyOf, this.outputPrefix.length, this.ivSizeInBytes);
        byte[] omac = omac(0, randBytes, 0, randBytes.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] omac2 = omac(1, bArr2, 0, bArr2.length);
        Cipher cipher = (Cipher) localCtrCipher.get();
        cipher.init(1, this.keySpec, new IvParameterSpec(omac));
        cipher.doFinal(bArr, 0, bArr.length, copyOf, this.outputPrefix.length + this.ivSizeInBytes);
        byte[] omac3 = omac(2, copyOf, this.outputPrefix.length + this.ivSizeInBytes, bArr.length);
        int length3 = this.outputPrefix.length + bArr.length + this.ivSizeInBytes;
        for (int i2 = 0; i2 < 16; i2++) {
            copyOf[length3 + i2] = (byte) ((omac2[i2] ^ omac[i2]) ^ omac3[i2]);
        }
        return copyOf;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = this.outputPrefix;
        int length2 = ((length - bArr3.length) - this.ivSizeInBytes) - 16;
        if (length2 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!Util.isPrefix(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] omac = omac(0, bArr, this.outputPrefix.length, this.ivSizeInBytes);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] omac2 = omac(1, bArr2, 0, bArr2.length);
        byte[] omac3 = omac(2, bArr, this.outputPrefix.length + this.ivSizeInBytes, length2);
        int length3 = bArr.length - 16;
        byte b = 0;
        for (int i = 0; i < 16; i++) {
            b = (byte) (b | (((bArr[length3 + i] ^ omac2[i]) ^ omac[i]) ^ omac3[i]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) localCtrCipher.get();
        cipher.init(1, this.keySpec, new IvParameterSpec(omac));
        return cipher.doFinal(bArr, this.outputPrefix.length + this.ivSizeInBytes, length2);
    }
}
