package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public interface A2 {

    /* renamed from: I, reason: collision with root package name */
    public static final E2 f6728I = new E2();

    /* renamed from: J, reason: collision with root package name */
    public static final C1003y2 f6729J = new C1003y2();

    /* renamed from: K, reason: collision with root package name */
    public static final S0 f6730K = new S0("continue");

    /* renamed from: L, reason: collision with root package name */
    public static final S0 f6731L = new S0("break");

    /* renamed from: M, reason: collision with root package name */
    public static final S0 f6732M = new S0("return");

    /* renamed from: N, reason: collision with root package name */
    public static final C0 f6733N = new C0(Boolean.TRUE);

    /* renamed from: O, reason: collision with root package name */
    public static final C0 f6734O = new C0(Boolean.FALSE);

    /* renamed from: P, reason: collision with root package name */
    public static final D2 f6735P = new D2(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);

    Boolean a();

    Iterator b();

    Double c();

    A2 j(String str, G3 g32, ArrayList arrayList);

    A2 p();

    String zzc();
}
