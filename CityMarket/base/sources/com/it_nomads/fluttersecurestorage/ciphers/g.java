package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Map;

/* JADX INFO: compiled from: StorageCipherFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KeyCipherAlgorithm f23082e = KeyCipherAlgorithm.RSA_ECB_PKCS1Padding;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final StorageCipherAlgorithm f23083f = StorageCipherAlgorithm.AES_CBC_PKCS7Padding;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyCipherAlgorithm f23084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StorageCipherAlgorithm f23085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final KeyCipherAlgorithm f23086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StorageCipherAlgorithm f23087d;

    public g(SharedPreferences sharedPreferences, Map<String, Object> map) {
        KeyCipherAlgorithm keyCipherAlgorithm = f23082e;
        this.f23084a = KeyCipherAlgorithm.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmKey", keyCipherAlgorithm.name()));
        StorageCipherAlgorithm storageCipherAlgorithm = f23083f;
        this.f23085b = StorageCipherAlgorithm.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmStorage", storageCipherAlgorithm.name()));
        String strName = keyCipherAlgorithm.name();
        Object obj = map.get("keyCipherAlgorithm");
        KeyCipherAlgorithm keyCipherAlgorithmValueOf = KeyCipherAlgorithm.valueOf(obj != null ? obj.toString() : strName);
        int i10 = keyCipherAlgorithmValueOf.minVersionCode;
        int i11 = Build.VERSION.SDK_INT;
        this.f23086c = i10 <= i11 ? keyCipherAlgorithmValueOf : keyCipherAlgorithm;
        String strName2 = storageCipherAlgorithm.name();
        Object obj2 = map.get("storageCipherAlgorithm");
        StorageCipherAlgorithm storageCipherAlgorithmValueOf = StorageCipherAlgorithm.valueOf(obj2 != null ? obj2.toString() : strName2);
        this.f23087d = storageCipherAlgorithmValueOf.minVersionCode <= i11 ? storageCipherAlgorithmValueOf : storageCipherAlgorithm;
    }

    public final f a(Context context) {
        return this.f23087d.storageCipher.e(context, this.f23086c.keyCipher.h(context));
    }

    public final f b(Context context) {
        return this.f23085b.storageCipher.e(context, this.f23084a.keyCipher.h(context));
    }
}
