package com.it_nomads.fluttersecurestorage.ciphers;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum a {
    RSA_ECB_PKCS1Padding(new B1.a(25), 1),
    RSA_ECB_OAEPwithSHA_256andMGF1Padding(new B1.a(26), 23);

    final b keyCipher;
    final int minVersionCode;

    a(b bVar, int i6) {
        this.keyCipher = bVar;
        this.minVersionCode = i6;
    }
}
