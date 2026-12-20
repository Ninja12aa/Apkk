package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.db, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1612db implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Inflater f17966a = new Inflater(true);

    private C1612db() {
    }

    public static C1612db a() {
        return new C1612db();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f17966a.end();
    }
}
