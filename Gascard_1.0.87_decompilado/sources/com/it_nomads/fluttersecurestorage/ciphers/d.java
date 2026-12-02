package com.it_nomads.fluttersecurestorage.ciphers;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum d {
    AES_CBC_PKCS7Padding(new B1.a(27), 1),
    AES_GCM_NoPadding(new B1.a(28), 23);

    final int minVersionCode;
    final f storageCipher;

    d(f fVar, int i6) {
        this.storageCipher = fVar;
        this.minVersionCode = i6;
    }
}
