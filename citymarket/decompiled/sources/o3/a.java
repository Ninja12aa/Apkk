package o3;

import f3.h;
import java.io.Serializable;
import l3.i;
import u3.g0;
import x3.p;
import x3.v;
import x3.y;

/* loaded from: classes.dex */
public class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f32104a;

    /* renamed from: b, reason: collision with root package name */
    private int f32105b;

    /* renamed from: c, reason: collision with root package name */
    private p f32106c;

    /* renamed from: d, reason: collision with root package name */
    private y f32107d;

    /* renamed from: e, reason: collision with root package name */
    private String f32108e;

    /* renamed from: f, reason: collision with root package name */
    private int f32109f;

    /* renamed from: g, reason: collision with root package name */
    private h f32110g;

    /* renamed from: h, reason: collision with root package name */
    private String f32111h;

    private a() {
    }

    public a(t3.b bVar) {
        this.f32104a = bVar.l("@Name");
        this.f32105b = g0.f34473r.h(bVar.l("@OS"), "All", "Android", "Blackberry", "iOS");
        this.f32106c = h(bVar);
        this.f32107d = new y(bVar.l("@Version"));
        this.f32108e = i.a(bVar.l("@Theme"));
        this.f32109f = g0.f34473r.h(bVar.l("@NavigationStyle"), "Default", "Flip", "Split", "Slide");
        this.f32110g = h.c(bVar.l("@DefaultLayoutOrientation"));
        this.f32111h = bVar.l("@LabelPosition");
    }

    private static p h(t3.b bVar) {
        if (bVar.j("@MinimumShortestBound") || bVar.j("@MaximumShortestBound")) {
            int k10 = bVar.k("@MinimumShortestBound");
            int k11 = bVar.k("@MaximumShortestBound");
            return new p(k10 != 0 ? Integer.valueOf(k10) : null, k11 != 0 ? Integer.valueOf(k11) : null);
        }
        String l10 = bVar.l("@Size");
        if (v.d(l10)) {
            if (l10.equalsIgnoreCase("Small")) {
                return new p(null, 599);
            }
            if (l10.equalsIgnoreCase("Medium")) {
                return new p(600, 719);
            }
            if (l10.equalsIgnoreCase("Large")) {
                return new p(720, null);
            }
        }
        return new p(null, null);
    }

    public static a i() {
        a aVar = new a();
        aVar.f32104a = "Unknown";
        aVar.f32105b = -1;
        aVar.f32106c = new p(null, null);
        aVar.f32108e = "";
        aVar.f32109f = -1;
        aVar.f32110g = h.UNDEFINED;
        aVar.f32111h = "";
        return aVar;
    }

    public h a() {
        return this.f32110g;
    }

    public String b() {
        return this.f32111h;
    }

    public int c() {
        return this.f32109f;
    }

    public int d() {
        return this.f32105b;
    }

    public y e() {
        return this.f32107d;
    }

    public p f() {
        return this.f32106c;
    }

    public String g() {
        return this.f32108e;
    }

    public String getName() {
        return this.f32104a;
    }

    public String toString() {
        return this.f32104a;
    }
}
