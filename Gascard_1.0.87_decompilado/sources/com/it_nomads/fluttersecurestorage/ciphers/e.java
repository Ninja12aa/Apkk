package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Map;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final a f7103e = a.RSA_ECB_PKCS1Padding;

    /* renamed from: f, reason: collision with root package name */
    public static final d f7104f = d.AES_CBC_PKCS7Padding;

    /* renamed from: a, reason: collision with root package name */
    public final a f7105a;

    /* renamed from: b, reason: collision with root package name */
    public final d f7106b;

    /* renamed from: c, reason: collision with root package name */
    public final a f7107c;

    /* renamed from: d, reason: collision with root package name */
    public final d f7108d;

    public e(SharedPreferences sharedPreferences, Map map) {
        a aVar = f7103e;
        this.f7105a = a.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmKey", aVar.name()));
        d dVar = f7104f;
        this.f7106b = d.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmStorage", dVar.name()));
        String name = aVar.name();
        Object obj = map.get("keyCipherAlgorithm");
        a valueOf = a.valueOf(obj != null ? obj.toString() : name);
        int i6 = valueOf.minVersionCode;
        int i7 = Build.VERSION.SDK_INT;
        this.f7107c = i6 <= i7 ? valueOf : aVar;
        String name2 = dVar.name();
        Object obj2 = map.get("storageCipherAlgorithm");
        d valueOf2 = d.valueOf(obj2 != null ? obj2.toString() : name2);
        this.f7108d = valueOf2.minVersionCode <= i7 ? valueOf2 : dVar;
    }

    public final C1567k a(Context context) {
        return this.f7108d.storageCipher.e(this.f7107c.keyCipher.b(context), context);
    }

    public final C1567k b(Context context) {
        return this.f7106b.storageCipher.e(this.f7105a.keyCipher.b(context), context);
    }
}
