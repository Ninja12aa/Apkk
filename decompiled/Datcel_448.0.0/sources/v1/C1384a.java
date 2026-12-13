package v1;

import a1.B;
import a1.C;
import a1.D;
import java.math.BigInteger;
import y0.AbstractC1527v;

/* renamed from: v1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1384a implements C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f17041a;

    public C1384a(b bVar) {
        this.f17041a = bVar;
    }

    @Override // a1.C
    public final boolean g() {
        return true;
    }

    @Override // a1.C
    public final B h(long j9) {
        b bVar = this.f17041a;
        BigInteger valueOf = BigInteger.valueOf((bVar.f17045d.f17077i * j9) / 1000000);
        long j10 = bVar.f17044c;
        long j11 = bVar.f17043b;
        D d4 = new D(j9, AbstractC1527v.j((valueOf.multiply(BigInteger.valueOf(j10 - j11)).divide(BigInteger.valueOf(bVar.f17047f)).longValue() + j11) - 30000, bVar.f17043b, j10 - 1));
        return new B(d4, d4);
    }

    @Override // a1.C
    public final long k() {
        return (this.f17041a.f17047f * 1000000) / r0.f17045d.f17077i;
    }
}
