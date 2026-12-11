package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.internal.measurement.d8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0811d8 extends v8 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f7300d = 0;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f7301c = new AtomicLong(-1);

    static {
        new C0781a8(1);
    }

    @Override // com.google.android.gms.internal.measurement.v8
    public final void a() {
        AtomicLong atomicLong = this.f7301c;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
