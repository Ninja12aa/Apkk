package k1;

import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class i {

    /* renamed from: c, reason: collision with root package name */
    private Map f29963c;

    /* renamed from: d, reason: collision with root package name */
    private Map f29964d;

    /* renamed from: e, reason: collision with root package name */
    private Map f29965e;

    /* renamed from: f, reason: collision with root package name */
    private List f29966f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.collection.h f29967g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.collection.d f29968h;

    /* renamed from: i, reason: collision with root package name */
    private List f29969i;

    /* renamed from: j, reason: collision with root package name */
    private Rect f29970j;

    /* renamed from: k, reason: collision with root package name */
    private float f29971k;

    /* renamed from: l, reason: collision with root package name */
    private float f29972l;

    /* renamed from: m, reason: collision with root package name */
    private float f29973m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f29974n;

    /* renamed from: a, reason: collision with root package name */
    private final a0 f29961a = new a0();

    /* renamed from: b, reason: collision with root package name */
    private final HashSet f29962b = new HashSet();

    /* renamed from: o, reason: collision with root package name */
    private int f29975o = 0;

    public void a(String str) {
        w1.f.c(str);
        this.f29962b.add(str);
    }

    public Rect b() {
        return this.f29970j;
    }

    public androidx.collection.h c() {
        return this.f29967g;
    }

    public float d() {
        return (long) ((e() / this.f29973m) * 1000.0f);
    }

    public float e() {
        return this.f29972l - this.f29971k;
    }

    public float f() {
        return this.f29972l;
    }

    public Map g() {
        return this.f29965e;
    }

    public float h(float f10) {
        return w1.k.i(this.f29971k, this.f29972l, f10);
    }

    public float i() {
        return this.f29973m;
    }

    public Map j() {
        return this.f29964d;
    }

    public List k() {
        return this.f29969i;
    }

    public p1.h l(String str) {
        int size = this.f29966f.size();
        for (int i10 = 0; i10 < size; i10++) {
            p1.h hVar = (p1.h) this.f29966f.get(i10);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f29975o;
    }

    public a0 n() {
        return this.f29961a;
    }

    public List o(String str) {
        return (List) this.f29963c.get(str);
    }

    public float p() {
        return this.f29971k;
    }

    public boolean q() {
        return this.f29974n;
    }

    public void r(int i10) {
        this.f29975o += i10;
    }

    public void s(Rect rect, float f10, float f11, float f12, List list, androidx.collection.d dVar, Map map, Map map2, androidx.collection.h hVar, Map map3, List list2) {
        this.f29970j = rect;
        this.f29971k = f10;
        this.f29972l = f11;
        this.f29973m = f12;
        this.f29969i = list;
        this.f29968h = dVar;
        this.f29963c = map;
        this.f29964d = map2;
        this.f29967g = hVar;
        this.f29965e = map3;
        this.f29966f = list2;
    }

    public s1.e t(long j10) {
        return (s1.e) this.f29968h.f(j10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f29969i.iterator();
        while (it.hasNext()) {
            sb2.append(((s1.e) it.next()).y("\t"));
        }
        return sb2.toString();
    }

    public void u(boolean z10) {
        this.f29974n = z10;
    }

    public void v(boolean z10) {
        this.f29961a.b(z10);
    }
}
