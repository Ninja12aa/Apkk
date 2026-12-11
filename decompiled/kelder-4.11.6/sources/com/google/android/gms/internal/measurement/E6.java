package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class E6 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6802a;

    /* renamed from: b, reason: collision with root package name */
    public final m3.j f6803b;

    /* renamed from: c, reason: collision with root package name */
    public final m3.j f6804c;

    /* renamed from: d, reason: collision with root package name */
    public final m3.j f6805d;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f6806e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f6807f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final Object f6808g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public volatile r3.F f6809h = null;

    public E6(Context context, m3.j jVar, m3.j jVar2, m3.j jVar3) {
        this.f6802a = context;
        this.f6803b = jVar;
        this.f6804c = jVar2;
        this.f6805d = jVar3;
    }
}
