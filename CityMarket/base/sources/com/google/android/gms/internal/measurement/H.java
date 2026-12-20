package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f17452a = new H();

    private H() {
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final int a() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final C1786o b(int i10) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final Object c(int i10) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final Object d(C1786o c1786o) {
        return null;
    }
}
