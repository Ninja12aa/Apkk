package dd;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class k {

    /* renamed from: e, reason: collision with root package name */
    public static final k f26478e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f26479f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f26480g;

    /* renamed from: h, reason: collision with root package name */
    public static final k f26481h;

    /* renamed from: i, reason: collision with root package name */
    public static final k f26482i;

    /* renamed from: j, reason: collision with root package name */
    private static Map f26483j;

    /* renamed from: a, reason: collision with root package name */
    private final int f26484a;

    /* renamed from: b, reason: collision with root package name */
    private final int f26485b;

    /* renamed from: c, reason: collision with root package name */
    private final int f26486c;

    /* renamed from: d, reason: collision with root package name */
    private final nc.n f26487d;

    static class a extends HashMap {
        a() {
            k kVar = k.f26478e;
            put(Integer.valueOf(kVar.f26484a), kVar);
            k kVar2 = k.f26479f;
            put(Integer.valueOf(kVar2.f26484a), kVar2);
            k kVar3 = k.f26480g;
            put(Integer.valueOf(kVar3.f26484a), kVar3);
            k kVar4 = k.f26481h;
            put(Integer.valueOf(kVar4.f26484a), kVar4);
            k kVar5 = k.f26482i;
            put(Integer.valueOf(kVar5.f26484a), kVar5);
        }
    }

    static {
        nc.n nVar = qc.a.f33124c;
        f26478e = new k(5, 32, 5, nVar);
        f26479f = new k(6, 32, 10, nVar);
        f26480g = new k(7, 32, 15, nVar);
        f26481h = new k(8, 32, 20, nVar);
        f26482i = new k(9, 32, 25, nVar);
        f26483j = new a();
    }

    protected k(int i10, int i11, int i12, nc.n nVar) {
        this.f26484a = i10;
        this.f26485b = i11;
        this.f26486c = i12;
        this.f26487d = nVar;
    }

    static k e(int i10) {
        return (k) f26483j.get(Integer.valueOf(i10));
    }

    public nc.n b() {
        return this.f26487d;
    }

    public int c() {
        return this.f26486c;
    }

    public int d() {
        return this.f26485b;
    }

    public int f() {
        return this.f26484a;
    }
}
