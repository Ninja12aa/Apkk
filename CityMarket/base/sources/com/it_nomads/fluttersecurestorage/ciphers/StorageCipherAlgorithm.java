package com.it_nomads.fluttersecurestorage.ciphers;

import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StorageCipherFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public enum StorageCipherAlgorithm {
    AES_CBC_PKCS7Padding(new j(21), 1),
    AES_GCM_NoPadding(new C1443e(16), 23);

    final int minVersionCode;
    final h storageCipher;

    StorageCipherAlgorithm(h hVar, int i10) {
        this.storageCipher = hVar;
        this.minVersionCode = i10;
    }
}
