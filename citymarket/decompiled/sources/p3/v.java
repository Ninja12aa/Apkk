package p3;

import java.io.Serializable;
import u3.g0;

/* loaded from: classes.dex */
public class v implements Serializable {

    /* renamed from: s, reason: collision with root package name */
    public static final v f32629s = new v();

    /* renamed from: a, reason: collision with root package name */
    private final String f32630a;

    /* renamed from: b, reason: collision with root package name */
    private final l f32631b;

    /* renamed from: c, reason: collision with root package name */
    private final e3.u f32632c;

    /* renamed from: d, reason: collision with root package name */
    private final e3.u f32633d;

    /* renamed from: e, reason: collision with root package name */
    private final e3.u f32634e;

    /* renamed from: f, reason: collision with root package name */
    private final e3.u f32635f;

    /* renamed from: g, reason: collision with root package name */
    private final b f32636g;

    /* renamed from: h, reason: collision with root package name */
    private final a f32637h;

    /* renamed from: i, reason: collision with root package name */
    private final e3.u f32638i;

    /* renamed from: j, reason: collision with root package name */
    private final e3.u f32639j;

    /* renamed from: k, reason: collision with root package name */
    private final a f32640k;

    /* renamed from: l, reason: collision with root package name */
    private final e3.u f32641l;

    /* renamed from: m, reason: collision with root package name */
    private final e3.u f32642m;

    /* renamed from: n, reason: collision with root package name */
    private final a f32643n;

    /* renamed from: o, reason: collision with root package name */
    private final float f32644o;

    /* renamed from: p, reason: collision with root package name */
    private final float f32645p;

    /* renamed from: q, reason: collision with root package name */
    private final float f32646q;

    /* renamed from: r, reason: collision with root package name */
    private final String f32647r;

    public enum a {
        CONTROL,
        PARENT,
        FORM
    }

    public enum b {
        TO,
        BY
    }

    private v() {
        this.f32630a = "<Empty>";
        this.f32631b = null;
        this.f32632c = null;
        this.f32633d = null;
        this.f32634e = null;
        this.f32635f = null;
        this.f32636g = b.TO;
        a aVar = a.CONTROL;
        this.f32637h = aVar;
        this.f32638i = null;
        this.f32639j = null;
        this.f32640k = aVar;
        this.f32641l = null;
        this.f32642m = null;
        this.f32643n = aVar;
        this.f32644o = 0.0f;
        this.f32645p = 0.0f;
        this.f32646q = 0.0f;
        this.f32647r = null;
    }

    private v g() {
        String str = this.f32647r;
        if (str != null) {
            Object k10 = this.f32631b.k(str.substring(1));
            if (k10 instanceof v) {
                return (v) k10;
            }
        }
        return this;
    }

    private static float l(t3.b bVar, String str) {
        return g0.f34473r.m(bVar.l(str).replace("º", ""), 0.0f);
    }

    private static a m(t3.b bVar, String str) {
        String l10 = bVar.l(str);
        return "current".equalsIgnoreCase(l10) ? a.CONTROL : "parent".equalsIgnoreCase(l10) ? a.PARENT : "form".equalsIgnoreCase(l10) ? a.FORM : a.CONTROL;
    }

    private static b n(t3.b bVar, String str) {
        String l10 = bVar.l(str);
        if (!"translate_by".equalsIgnoreCase(l10) && "translate_to".equalsIgnoreCase(l10)) {
            return b.TO;
        }
        return b.BY;
    }

    private static e3.u o(t3.b bVar, String str) {
        float f10;
        String l10 = bVar.l(str);
        if (!x3.v.d(l10)) {
            return null;
        }
        if ("top".equalsIgnoreCase(l10) || "left".equalsIgnoreCase(l10)) {
            f10 = 0.0f;
        } else if ("middle".equalsIgnoreCase(l10) || "center".equalsIgnoreCase(l10)) {
            f10 = 50.0f;
        } else {
            if (!"bottom".equalsIgnoreCase(l10) && !"right".equalsIgnoreCase(l10)) {
                return e3.u.a(l10);
            }
            f10 = 100.0f;
        }
        return e3.u.b(f10);
    }

    public e3.u a() {
        return g().f32632c;
    }

    public e3.u b() {
        return g().f32633d;
    }

    public float c() {
        return g().f32644o;
    }

    public a d() {
        return g().f32640k;
    }

    public e3.u e() {
        return g().f32638i;
    }

    public e3.u f() {
        return g().f32639j;
    }

    public String getName() {
        return this.f32630a;
    }

    public a h() {
        return g().f32637h;
    }

    public b i() {
        return g().f32636g;
    }

    public e3.u j() {
        return g().f32634e;
    }

    public e3.u k() {
        return g().f32635f;
    }

    public v(l lVar, t3.b bVar) {
        this.f32630a = bVar.l("Name");
        this.f32631b = lVar;
        this.f32632c = o(bVar, "gxtransform_anchor_point_x");
        this.f32633d = o(bVar, "gxtransform_anchor_point_y");
        this.f32634e = o(bVar, "gxtranslation_value_x");
        this.f32635f = o(bVar, "gxtranslation_value_y");
        this.f32636g = n(bVar, "gxtransform_translation_type");
        this.f32637h = m(bVar, "gxtranslation_relative_to");
        this.f32638i = o(bVar, "gxscale_value_x");
        this.f32639j = o(bVar, "gxscale_value_y");
        this.f32640k = m(bVar, "gxscale_relative_to");
        this.f32641l = o(bVar, "gxresize_value_x");
        this.f32642m = o(bVar, "gxresize_value_y");
        this.f32643n = m(bVar, "gxresize_relative_to");
        this.f32644o = l(bVar, "gxrotate_value");
        this.f32645p = l(bVar, "gxrotate_x_value");
        this.f32646q = l(bVar, "gxrotate_y_value");
        this.f32647r = bVar.getString("Token");
    }
}
