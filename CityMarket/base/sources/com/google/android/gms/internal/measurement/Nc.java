package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.base.A f17594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.base.A f17595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.base.A f17596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f17597e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f17598f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f17599g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile ListenableFuture f17600h = null;

    public Nc(Context context, com.google.common.base.A a10, com.google.common.base.A a11, com.google.common.base.A a12) {
        this.f17593a = context;
        this.f17594b = a10;
        this.f17595c = a11;
        this.f17596d = a12;
    }
}
