package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f18624c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2049g f18626b;

    static {
        C2011c1 c2011c1 = null;
        D1 d10 = new D1(c2011c1);
        if (d10.f18594b != null) {
            throw new IllegalStateException("A SourcePolicy can only set internal() or external() once.");
        }
        Boolean bool = Boolean.FALSE;
        d10.f18594b = bool;
        f18624c = d10.a();
        D1 d11 = new D1(c2011c1);
        if (d11.f18594b != null) {
            throw new IllegalStateException("A SourcePolicy can only set internal() or external() once.");
        }
        d11.f18594b = bool;
        B0 b10 = new B0();
        if (d11.f18594b == null) {
            throw new NullPointerException("Must call internal() or external() before appending rules.");
        }
        d11.f18593a.b(b10);
        d11.a();
        D1 d12 = new D1(c2011c1);
        if (!(d12.f18594b == null)) {
            throw new IllegalStateException("A SourcePolicy can only set internal() or external() once.");
        }
        d12.f18594b = Boolean.TRUE;
        d12.a();
    }

    public /* synthetic */ F2(boolean z10, boolean z11, AbstractC2049g abstractC2049g, C2032e2 c2032e2) {
        this.f18625a = z10;
        this.f18626b = abstractC2049g;
    }
}
