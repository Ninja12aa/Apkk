package D1;

import android.text.Layout;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f1359a;

    /* renamed from: b, reason: collision with root package name */
    public int f1360b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1361c;

    /* renamed from: d, reason: collision with root package name */
    public int f1362d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1363e;

    /* renamed from: k, reason: collision with root package name */
    public float f1369k;
    public String l;

    /* renamed from: o, reason: collision with root package name */
    public Layout.Alignment f1371o;

    /* renamed from: p, reason: collision with root package name */
    public Layout.Alignment f1372p;

    /* renamed from: r, reason: collision with root package name */
    public b f1374r;

    /* renamed from: t, reason: collision with root package name */
    public String f1376t;

    /* renamed from: u, reason: collision with root package name */
    public String f1377u;

    /* renamed from: f, reason: collision with root package name */
    public int f1364f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f1365g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f1366h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f1367i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f1368j = -1;
    public int m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f1370n = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f1373q = -1;

    /* renamed from: s, reason: collision with root package name */
    public float f1375s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i9;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f1361c && gVar.f1361c) {
                this.f1360b = gVar.f1360b;
                this.f1361c = true;
            }
            if (this.f1366h == -1) {
                this.f1366h = gVar.f1366h;
            }
            if (this.f1367i == -1) {
                this.f1367i = gVar.f1367i;
            }
            if (this.f1359a == null && (str = gVar.f1359a) != null) {
                this.f1359a = str;
            }
            if (this.f1364f == -1) {
                this.f1364f = gVar.f1364f;
            }
            if (this.f1365g == -1) {
                this.f1365g = gVar.f1365g;
            }
            if (this.f1370n == -1) {
                this.f1370n = gVar.f1370n;
            }
            if (this.f1371o == null && (alignment2 = gVar.f1371o) != null) {
                this.f1371o = alignment2;
            }
            if (this.f1372p == null && (alignment = gVar.f1372p) != null) {
                this.f1372p = alignment;
            }
            if (this.f1373q == -1) {
                this.f1373q = gVar.f1373q;
            }
            if (this.f1368j == -1) {
                this.f1368j = gVar.f1368j;
                this.f1369k = gVar.f1369k;
            }
            if (this.f1374r == null) {
                this.f1374r = gVar.f1374r;
            }
            if (this.f1375s == Float.MAX_VALUE) {
                this.f1375s = gVar.f1375s;
            }
            if (this.f1376t == null) {
                this.f1376t = gVar.f1376t;
            }
            if (this.f1377u == null) {
                this.f1377u = gVar.f1377u;
            }
            if (!this.f1363e && gVar.f1363e) {
                this.f1362d = gVar.f1362d;
                this.f1363e = true;
            }
            if (this.m != -1 || (i9 = gVar.m) == -1) {
                return;
            }
            this.m = i9;
        }
    }
}
