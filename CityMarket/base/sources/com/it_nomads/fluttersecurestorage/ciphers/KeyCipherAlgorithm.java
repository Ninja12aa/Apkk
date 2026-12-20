package com.it_nomads.fluttersecurestorage.ciphers;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StorageCipherFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public enum KeyCipherAlgorithm {
    RSA_ECB_PKCS1Padding(new C1443e(15), 1),
    RSA_ECB_OAEPwithSHA_256andMGF1Padding(new android.support.v4.media.session.c(15), 23);

    final b keyCipher;
    final int minVersionCode;

    KeyCipherAlgorithm(b bVar, int i10) {
        this.keyCipher = bVar;
        this.minVersionCode = i10;
    }
}
