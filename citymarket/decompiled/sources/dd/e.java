package dd;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: h, reason: collision with root package name */
    public static final e f26442h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f26443i;

    /* renamed from: j, reason: collision with root package name */
    public static final e f26444j;

    /* renamed from: k, reason: collision with root package name */
    public static final e f26445k;

    /* renamed from: l, reason: collision with root package name */
    private static final Map f26446l;

    /* renamed from: a, reason: collision with root package name */
    private final int f26447a;

    /* renamed from: b, reason: collision with root package name */
    private final int f26448b;

    /* renamed from: c, reason: collision with root package name */
    private final int f26449c;

    /* renamed from: d, reason: collision with root package name */
    private final int f26450d;

    /* renamed from: e, reason: collision with root package name */
    private final int f26451e;

    /* renamed from: f, reason: collision with root package name */
    private final int f26452f;

    /* renamed from: g, reason: collision with root package name */
    private final nc.n f26453g;

    static class a extends HashMap {
        a() {
            e eVar = e.f26442h;
            put(Integer.valueOf(eVar.f26447a), eVar);
            e eVar2 = e.f26443i;
            put(Integer.valueOf(eVar2.f26447a), eVar2);
            e eVar3 = e.f26444j;
            put(Integer.valueOf(eVar3.f26447a), eVar3);
            e eVar4 = e.f26445k;
            put(Integer.valueOf(eVar4.f26447a), eVar4);
        }
    }

    static {
        nc.n nVar = qc.a.f33124c;
        f26442h = new e(1, 32, 1, 265, 7, 8516, nVar);
        f26443i = new e(2, 32, 2, 133, 6, 4292, nVar);
        f26444j = new e(3, 32, 4, 67, 4, 2180, nVar);
        f26445k = new e(4, 32, 8, 34, 0, 1124, nVar);
        f26446l = new a();
    }

    protected e(int i10, int i11, int i12, int i13, int i14, int i15, nc.n nVar) {
        this.f26447a = i10;
        this.f26448b = i11;
        this.f26449c = i12;
        this.f26450d = i13;
        this.f26451e = i14;
        this.f26452f = i15;
        this.f26453g = nVar;
    }

    public static e e(int i10) {
        return (e) f26446l.get(Integer.valueOf(i10));
    }

    public nc.n b() {
        return this.f26453g;
    }

    public int c() {
        return this.f26448b;
    }

    public int d() {
        return this.f26450d;
    }

    public int f() {
        return this.f26447a;
    }

    public int g() {
        return this.f26449c;
    }
}
