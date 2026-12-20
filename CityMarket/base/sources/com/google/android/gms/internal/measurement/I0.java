package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f17479b;

    public I0(C c10, int i10) {
        if (c10 == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 15), "invalid index: ", i10));
        }
        this.f17478a = i10;
        this.f17479b = c10;
    }

    public abstract void a(A a10, Object obj);
}
