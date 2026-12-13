package a1;

import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public class v implements C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8385a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8386b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8387c;

    public /* synthetic */ v(Object obj, long j9, int i9) {
        this.f8385a = i9;
        this.f8387c = obj;
        this.f8386b = j9;
    }

    @Override // a1.C
    public final boolean g() {
        switch (this.f8385a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // a1.C
    public final B h(long j9) {
        switch (this.f8385a) {
            case 0:
                w wVar = (w) this.f8387c;
                AbstractC1506a.j(wVar.f8398k);
                R2.C c3 = wVar.f8398k;
                long[] jArr = (long[]) c3.f5717b;
                int e9 = AbstractC1527v.e(jArr, AbstractC1527v.j((wVar.f8392e * j9) / 1000000, 0L, wVar.f8397j - 1), false);
                long j10 = e9 == -1 ? 0L : jArr[e9];
                long[] jArr2 = (long[]) c3.f5718c;
                long j11 = e9 != -1 ? jArr2[e9] : 0L;
                int i9 = wVar.f8392e;
                long j12 = (j10 * 1000000) / i9;
                long j13 = this.f8386b;
                D d4 = new D(j12, j11 + j13);
                if (j12 == j9 || e9 == jArr.length - 1) {
                    return new B(d4, d4);
                }
                int i10 = e9 + 1;
                return new B(d4, new D((jArr[i10] * 1000000) / i9, j13 + jArr2[i10]));
            case 1:
                return (B) this.f8387c;
            default:
                c1.b bVar = (c1.b) this.f8387c;
                B b9 = bVar.f9717i[0].b(j9);
                int i11 = 1;
                while (true) {
                    c1.e[] eVarArr = bVar.f9717i;
                    if (i11 >= eVarArr.length) {
                        return b9;
                    }
                    B b10 = eVarArr[i11].b(j9);
                    if (b10.f8255a.f8259b < b9.f8255a.f8259b) {
                        b9 = b10;
                    }
                    i11++;
                }
        }
    }

    @Override // a1.C
    public final long k() {
        switch (this.f8385a) {
        }
        return this.f8386b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(long j9) {
        this(j9, 0L);
        this.f8385a = 1;
    }

    public v(long j9, long j10) {
        this.f8385a = 1;
        this.f8386b = j9;
        D d4 = j10 == 0 ? D.f8257c : new D(0L, j10);
        this.f8387c = new B(d4, d4);
    }
}
