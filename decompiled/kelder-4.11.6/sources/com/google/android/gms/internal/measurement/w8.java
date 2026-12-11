package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class w8 extends v8 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0781a8 f7652d = new C0781a8(3);

    /* renamed from: e, reason: collision with root package name */
    public static final F.h f7653e = new F.h(8);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f7654c = new AtomicInteger();

    @Override // com.google.android.gms.internal.measurement.v8
    public final void a() {
        this.f7654c.decrementAndGet();
    }
}
