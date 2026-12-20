package com.it_nomads.fluttersecurestorage.ciphers;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: KeyCipher.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    Key a(byte[] bArr);

    byte[] b(SecretKeySpec secretKeySpec);
}
