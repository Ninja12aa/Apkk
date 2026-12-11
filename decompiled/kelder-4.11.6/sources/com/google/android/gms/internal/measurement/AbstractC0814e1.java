package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import n3.C1646C;

/* renamed from: com.google.android.gms.internal.measurement.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0814e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0849h6 f7308a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile String f7309b;

    /* renamed from: c, reason: collision with root package name */
    public static final P2 f7310c;

    static {
        C0804d1 c0804d1 = C0804d1.f7289T;
        int i5 = n3.m.f11365U;
        C0889l6 c0889l6 = new C0889l6(c0804d1, true, C1646C.f11334b0);
        C2.k kVar = new C2.k();
        kVar.f831b = c0889l6;
        f7310c = new P2(13, kVar);
        f7308a = new C0849h6("__phenotype_server_token", kVar, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        f7309b = null;
    }

    public static String a() {
        return (String) f7308a.get();
    }
}
