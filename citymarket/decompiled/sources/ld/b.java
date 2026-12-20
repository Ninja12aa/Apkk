package ld;

import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import ld.j;

/* loaded from: classes3.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final Map f30602a = new TreeMap();

    /* renamed from: b, reason: collision with root package name */
    private transient long f30603b;

    b(long j10) {
        this.f30603b = j10;
    }

    a a(int i10) {
        return (a) this.f30602a.get(xd.d.a(i10));
    }

    public long b() {
        return this.f30603b;
    }

    void c(int i10, a aVar) {
        this.f30602a.put(xd.d.a(i10), aVar);
    }

    a d(int i10, byte[] bArr, byte[] bArr2, j jVar) {
        return (a) this.f30602a.put(xd.d.a(i10), ((a) this.f30602a.get(xd.d.a(i10))).d(bArr, bArr2, jVar));
    }

    void e(r rVar, long j10, byte[] bArr, byte[] bArr2) {
        x h10 = rVar.h();
        int b10 = h10.b();
        long j11 = a0.j(j10, b10);
        int i10 = a0.i(j10, b10);
        j jVar = (j) ((j.b) new j.b().h(j11)).p(i10).l();
        int i11 = (1 << b10) - 1;
        if (i10 < i11) {
            if (a(0) == null || i10 == 0) {
                c(0, new a(h10, bArr, bArr2, jVar));
            }
            d(0, bArr, bArr2, jVar);
        }
        for (int i12 = 1; i12 < rVar.b(); i12++) {
            int i13 = a0.i(j11, b10);
            j11 = a0.j(j11, b10);
            j jVar2 = (j) ((j.b) ((j.b) new j.b().g(i12)).h(j11)).p(i13).l();
            if (this.f30602a.get(Integer.valueOf(i12)) == null || a0.n(j10, b10, i12)) {
                this.f30602a.put(Integer.valueOf(i12), new a(h10, bArr, bArr2, jVar2));
            }
            if (i13 < i11 && a0.m(j10, b10, i12)) {
                d(i12, bArr, bArr2, jVar2);
            }
        }
    }

    public b f(nc.n nVar) {
        b bVar = new b(this.f30603b);
        for (Integer num : this.f30602a.keySet()) {
            bVar.f30602a.put(num, ((a) this.f30602a.get(num)).h(nVar));
        }
        return bVar;
    }

    b(b bVar, long j10) {
        for (Integer num : bVar.f30602a.keySet()) {
            this.f30602a.put(num, new a((a) bVar.f30602a.get(num)));
        }
        this.f30603b = j10;
    }

    b(r rVar, long j10, byte[] bArr, byte[] bArr2) {
        this.f30603b = (1 << rVar.a()) - 1;
        for (long j11 = 0; j11 < j10; j11++) {
            e(rVar, j11, bArr, bArr2);
        }
    }
}
