package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1953xe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f18476a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f18477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dd f18478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1936we f18479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f18480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1650ff f18481f;

    public C1953xe(Executor executor, Dd dd2, C1650ff c1650ff, Map map, Cif cif) {
        executor.getClass();
        this.f18477b = executor;
        dd2.getClass();
        this.f18478c = dd2;
        c1650ff.getClass();
        this.f18481f = c1650ff;
        map.getClass();
        this.f18480e = map;
        com.google.common.base.o.e(!map.isEmpty());
        this.f18479d = C1936we.f18460a;
    }
}
