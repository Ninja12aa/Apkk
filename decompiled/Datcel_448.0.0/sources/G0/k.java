package G0;

import java.util.ArrayList;
import v0.C1372o;
import x4.AbstractC1451L;

/* loaded from: classes.dex */
public final class k extends m implements F0.k {

    /* renamed from: f, reason: collision with root package name */
    public final n f2348f;

    public k(C1372o c1372o, AbstractC1451L abstractC1451L, n nVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(c1372o, abstractC1451L, nVar, arrayList, arrayList2, arrayList3);
        this.f2348f = nVar;
    }

    @Override // F0.k
    public final long A(long j9) {
        return this.f2348f.d(j9);
    }

    @Override // F0.k
    public final long D(long j9, long j10) {
        return this.f2348f.b(j9, j10);
    }

    @Override // G0.m
    public final String a() {
        return null;
    }

    @Override // F0.k
    public final long b(long j9) {
        return this.f2348f.g(j9);
    }

    @Override // F0.k
    public final long c(long j9, long j10) {
        return this.f2348f.f(j9, j10);
    }

    @Override // F0.k
    public final long e(long j9, long j10) {
        return this.f2348f.e(j9, j10);
    }

    @Override // G0.m
    public final j f() {
        return null;
    }

    @Override // F0.k
    public final long k(long j9, long j10) {
        return this.f2348f.c(j9, j10);
    }

    @Override // F0.k
    public final long m(long j9, long j10) {
        n nVar = this.f2348f;
        if (nVar.f2358f != null) {
            return -9223372036854775807L;
        }
        long b9 = nVar.b(j9, j10) + nVar.c(j9, j10);
        return (nVar.e(b9, j9) + nVar.g(b9)) - nVar.f2361i;
    }

    @Override // F0.k
    public final j n(long j9) {
        return this.f2348f.h(this, j9);
    }

    @Override // F0.k
    public final boolean q() {
        return this.f2348f.i();
    }

    @Override // F0.k
    public final long v() {
        return this.f2348f.f2356d;
    }

    @Override // G0.m
    public final F0.k d() {
        return this;
    }
}
