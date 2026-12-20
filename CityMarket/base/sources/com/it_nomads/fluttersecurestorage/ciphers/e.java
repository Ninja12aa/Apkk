package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: StorageCipher18Implementation.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cipher f23079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SecureRandom f23080b = new SecureRandom();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Key f23081c;

    public e(Context context, a aVar) {
        String strC = c();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSecureKeyStorage", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String string = sharedPreferences.getString(strC, null);
        this.f23079a = d();
        if (string != null) {
            try {
                this.f23081c = aVar.a(Base64.decode(string, 0));
                return;
            } catch (Exception e10) {
                Log.e("StorageCipher18Impl", "unwrap key failed", e10);
            }
        }
        byte[] bArr = new byte[16];
        this.f23080b.nextBytes(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f23081c = secretKeySpec;
        editorEdit.putString(strC, Base64.encodeToString(aVar.b(secretKeySpec), 0));
        editorEdit.apply();
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.f
    public final byte[] a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        int iE = e();
        byte[] bArr2 = new byte[iE];
        this.f23080b.nextBytes(bArr2);
        AlgorithmParameterSpec algorithmParameterSpecF = f(bArr2);
        Key key = this.f23081c;
        Cipher cipher = this.f23079a;
        cipher.init(1, key, algorithmParameterSpecF);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr3 = new byte[bArrDoFinal.length + iE];
        System.arraycopy(bArr2, 0, bArr3, 0, iE);
        System.arraycopy(bArrDoFinal, 0, bArr3, iE, bArrDoFinal.length);
        return bArr3;
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.f
    public final byte[] b(byte[] bArr) throws InvalidKeyException, InvalidAlgorithmParameterException {
        int iE = e();
        byte[] bArr2 = new byte[iE];
        System.arraycopy(bArr, 0, bArr2, 0, iE);
        AlgorithmParameterSpec algorithmParameterSpecF = f(bArr2);
        int length = bArr.length - e();
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, iE, bArr3, 0, length);
        Key key = this.f23081c;
        Cipher cipher = this.f23079a;
        cipher.init(2, key, algorithmParameterSpecF);
        return cipher.doFinal(bArr3);
    }

    public String c() {
        return "VGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    }

    public Cipher d() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    public int e() {
        return 16;
    }

    public AlgorithmParameterSpec f(byte[] bArr) {
        return new IvParameterSpec(bArr);
    }
}
