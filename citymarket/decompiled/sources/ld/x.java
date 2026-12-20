package ld;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: i, reason: collision with root package name */
    private static final Map f30694i;

    /* renamed from: a, reason: collision with root package name */
    private final w f30695a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30696b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30697c;

    /* renamed from: d, reason: collision with root package name */
    private final nc.n f30698d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30699e;

    /* renamed from: f, reason: collision with root package name */
    private final String f30700f;

    /* renamed from: g, reason: collision with root package name */
    private final int f30701g;

    /* renamed from: h, reason: collision with root package name */
    private final m f30702h;

    static {
        HashMap hashMap = new HashMap();
        Integer a10 = xd.d.a(1);
        nc.n nVar = qc.a.f33124c;
        hashMap.put(a10, new x(10, nVar));
        hashMap.put(xd.d.a(2), new x(16, nVar));
        hashMap.put(xd.d.a(3), new x(20, nVar));
        Integer a11 = xd.d.a(4);
        nc.n nVar2 = qc.a.f33128e;
        hashMap.put(a11, new x(10, nVar2));
        hashMap.put(xd.d.a(5), new x(16, nVar2));
        hashMap.put(xd.d.a(6), new x(20, nVar2));
        Integer a12 = xd.d.a(7);
        nc.n nVar3 = qc.a.f33144m;
        hashMap.put(a12, new x(10, nVar3));
        hashMap.put(xd.d.a(8), new x(16, nVar3));
        hashMap.put(xd.d.a(9), new x(20, nVar3));
        Integer a13 = xd.d.a(10);
        nc.n nVar4 = qc.a.f33146n;
        hashMap.put(a13, new x(10, nVar4));
        hashMap.put(xd.d.a(11), new x(16, nVar4));
        hashMap.put(xd.d.a(12), new x(20, nVar4));
        f30694i = Collections.unmodifiableMap(hashMap);
    }

    public x(int i10, nc.n nVar) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (nVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f30696b = i10;
        this.f30697c = a();
        String b10 = f.b(nVar);
        this.f30700f = b10;
        this.f30698d = nVar;
        m mVar = new m(nVar);
        this.f30702h = mVar;
        int c10 = mVar.c();
        this.f30701g = c10;
        int d10 = mVar.d();
        this.f30699e = d10;
        this.f30695a = e.c(b10, c10, d10, mVar.a(), i10);
    }

    private int a() {
        int i10 = 2;
        while (true) {
            int i11 = this.f30696b;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i11 - i10) % 2 == 0) {
                return i10;
            }
            i10++;
        }
    }

    public static x k(int i10) {
        return (x) f30694i.get(xd.d.a(i10));
    }

    public int b() {
        return this.f30696b;
    }

    int c() {
        return this.f30697c;
    }

    int d() {
        return this.f30702h.a();
    }

    w e() {
        return this.f30695a;
    }

    String f() {
        return this.f30700f;
    }

    public nc.n g() {
        return this.f30698d;
    }

    public int h() {
        return this.f30701g;
    }

    k i() {
        return new k(this.f30702h);
    }

    int j() {
        return this.f30699e;
    }

    public x(int i10, uc.a aVar) {
        this(i10, f.c(aVar.d()));
    }
}
