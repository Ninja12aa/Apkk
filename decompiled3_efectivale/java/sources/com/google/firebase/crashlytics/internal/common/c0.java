package com.google.firebase.crashlytics.internal.common;

import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    private String f10385a = null;

    /* renamed from: b, reason: collision with root package name */
    private final v f10386b = new v(64, 1024);

    /* renamed from: c, reason: collision with root package name */
    private final v f10387c = new v(64, 8192);

    public Map a() {
        return this.f10386b.a();
    }

    public Map b() {
        return this.f10387c.a();
    }

    public void c(Map map) {
        this.f10386b.d(map);
    }
}
