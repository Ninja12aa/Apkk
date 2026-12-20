package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: compiled from: StorageCipherGCMImplementation.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends e {
    public i(Context context, a aVar) {
        super(context, aVar);
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.e
    public final String c() {
        return "VGhpcyBpcyB0aGUga2V5IGZvcihBIHNlY3XyZZBzdG9yYWdlIEFFUyBLZXkK";
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.e
    public final Cipher d() {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.e
    public final int e() {
        return 12;
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.e
    public final AlgorithmParameterSpec f(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }
}
