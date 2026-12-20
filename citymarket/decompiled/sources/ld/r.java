package ld;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f30662e;

    /* renamed from: a, reason: collision with root package name */
    private final w f30663a;

    /* renamed from: b, reason: collision with root package name */
    private final x f30664b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30665c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30666d;

    static {
        HashMap hashMap = new HashMap();
        Integer a10 = xd.d.a(1);
        nc.n nVar = qc.a.f33124c;
        hashMap.put(a10, new r(20, 2, nVar));
        hashMap.put(xd.d.a(2), new r(20, 4, nVar));
        hashMap.put(xd.d.a(3), new r(40, 2, nVar));
        hashMap.put(xd.d.a(4), new r(40, 4, nVar));
        hashMap.put(xd.d.a(5), new r(40, 8, nVar));
        hashMap.put(xd.d.a(6), new r(60, 3, nVar));
        hashMap.put(xd.d.a(7), new r(60, 6, nVar));
        hashMap.put(xd.d.a(8), new r(60, 12, nVar));
        Integer a11 = xd.d.a(9);
        nc.n nVar2 = qc.a.f33128e;
        hashMap.put(a11, new r(20, 2, nVar2));
        hashMap.put(xd.d.a(10), new r(20, 4, nVar2));
        hashMap.put(xd.d.a(11), new r(40, 2, nVar2));
        hashMap.put(xd.d.a(12), new r(40, 4, nVar2));
        hashMap.put(xd.d.a(13), new r(40, 8, nVar2));
        hashMap.put(xd.d.a(14), new r(60, 3, nVar2));
        hashMap.put(xd.d.a(15), new r(60, 6, nVar2));
        hashMap.put(xd.d.a(16), new r(60, 12, nVar2));
        Integer a12 = xd.d.a(17);
        nc.n nVar3 = qc.a.f33144m;
        hashMap.put(a12, new r(20, 2, nVar3));
        hashMap.put(xd.d.a(18), new r(20, 4, nVar3));
        hashMap.put(xd.d.a(19), new r(40, 2, nVar3));
        hashMap.put(xd.d.a(20), new r(40, 4, nVar3));
        hashMap.put(xd.d.a(21), new r(40, 8, nVar3));
        hashMap.put(xd.d.a(22), new r(60, 3, nVar3));
        hashMap.put(xd.d.a(23), new r(60, 6, nVar3));
        hashMap.put(xd.d.a(24), new r(60, 12, nVar3));
        Integer a13 = xd.d.a(25);
        nc.n nVar4 = qc.a.f33146n;
        hashMap.put(a13, new r(20, 2, nVar4));
        hashMap.put(xd.d.a(26), new r(20, 4, nVar4));
        hashMap.put(xd.d.a(27), new r(40, 2, nVar4));
        hashMap.put(xd.d.a(28), new r(40, 4, nVar4));
        hashMap.put(xd.d.a(29), new r(40, 8, nVar4));
        hashMap.put(xd.d.a(30), new r(60, 3, nVar4));
        hashMap.put(xd.d.a(31), new r(60, 6, nVar4));
        hashMap.put(xd.d.a(32), new r(60, 12, nVar4));
        f30662e = Collections.unmodifiableMap(hashMap);
    }

    public r(int i10, int i11, nc.n nVar) {
        this.f30665c = i10;
        this.f30666d = i11;
        this.f30664b = new x(j(i10, i11), nVar);
        this.f30663a = d.c(e(), f(), g(), c(), a(), i11);
    }

    public static r i(int i10) {
        return (r) f30662e.get(xd.d.a(i10));
    }

    private static int j(int i10, int i11) {
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i10 % i11 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i12 = i10 / i11;
        if (i12 != 1) {
            return i12;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public int a() {
        return this.f30665c;
    }

    public int b() {
        return this.f30666d;
    }

    protected int c() {
        return this.f30664b.d();
    }

    protected w d() {
        return this.f30663a;
    }

    protected String e() {
        return this.f30664b.f();
    }

    public int f() {
        return this.f30664b.h();
    }

    int g() {
        return this.f30664b.j();
    }

    protected x h() {
        return this.f30664b;
    }

    public r(int i10, int i11, uc.a aVar) {
        this(i10, i11, f.c(aVar.d()));
    }
}
