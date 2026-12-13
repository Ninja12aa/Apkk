package t1;

import a1.m;

/* renamed from: t1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1260a extends m implements InterfaceC1265f {

    /* renamed from: h, reason: collision with root package name */
    public final long f16132h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16133i;

    /* renamed from: j, reason: collision with root package name */
    public final int f16134j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f16135k;
    public final long l;

    public C1260a(long j9, long j10, int i9, int i10, boolean z8) {
        super(j9, j10, i9, i10, z8);
        long j11 = j9;
        this.f16132h = j10;
        this.f16133i = i9;
        this.f16134j = i10;
        this.f16135k = z8;
        this.l = j11 == -1 ? -1L : j11;
    }

    @Override // t1.InterfaceC1265f
    public final long b(long j9) {
        return (Math.max(0L, j9 - this.f8359b) * 8000000) / this.f8362e;
    }

    @Override // t1.InterfaceC1265f
    public final long c() {
        return this.l;
    }

    @Override // t1.InterfaceC1265f
    public final long f() {
        return this.f16132h;
    }

    @Override // t1.InterfaceC1265f
    public final int j() {
        return this.f16133i;
    }
}
