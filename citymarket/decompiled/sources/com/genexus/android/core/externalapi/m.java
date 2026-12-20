package com.genexus.android.core.externalapi;

import org.locationtech.spatial4j.io.PolyshapeWriter;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: f, reason: collision with root package name */
    public static final m f7136f;

    /* renamed from: h, reason: collision with root package name */
    public static final m f7138h;

    /* renamed from: a, reason: collision with root package name */
    private final x2.i f7139a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f7140b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7141c;

    /* renamed from: d, reason: collision with root package name */
    private final String f7142d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f7135e = new a(null);

    /* renamed from: g, reason: collision with root package name */
    public static final m f7137g = new m(x2.i.SUCCESS_WAIT, null, null, 6, null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        private final m b(int i10, String str) {
            return new m(x2.i.FAILURE, null, i10, str);
        }

        private final String g(String str, int i10) {
            return str + PolyshapeWriter.KEY_ARG_START + i10 + " parameters)";
        }

        private final String h(h hVar, String str) {
            return "Unknown method '" + str + "' in '" + hVar.getClass() + "'.";
        }

        public final m a(int i10) {
            String q10 = g0.f34473r.q(i10);
            aa.k.e(q10, "Strings.getResource(messageId)");
            return c(q10);
        }

        public final m c(String str) {
            aa.k.f(str, "errorDescription");
            return b(1, str);
        }

        public final m d(h hVar) {
            aa.k.f(hVar, "api");
            return c("Context not allowed for '" + hVar.getClass() + '\'');
        }

        public final m e(h hVar, String str, int i10) {
            aa.k.f(hVar, "api");
            aa.k.f(str, "methodName");
            return b(3, h(hVar, g(str, i10)));
        }

        public final m f(h hVar, String str) {
            aa.k.f(hVar, "api");
            aa.k.f(str, "methodName");
            return c(h(hVar, str));
        }

        public final m i(Object obj) {
            return new m(x2.i.SUCCESS_CONTINUE, obj, null, 4, null);
        }
    }

    static {
        String str = null;
        f7136f = new m(x2.i.SUCCESS_CONTINUE, str, null, 6, null);
        f7138h = new m(x2.i.FAILURE, null, str, 6, null);
    }

    public m(x2.i iVar, Object obj, int i10, String str) {
        aa.k.f(iVar, "actionResult");
        aa.k.f(str, "message");
        this.f7139a = iVar;
        this.f7140b = obj;
        this.f7141c = i10;
        this.f7142d = str;
    }

    public static final m a(int i10) {
        return f7135e.a(i10);
    }

    public static final m b(h hVar) {
        return f7135e.d(hVar);
    }

    public static final m c(h hVar, String str, int i10) {
        return f7135e.e(hVar, str, i10);
    }

    public static final m d(h hVar, String str) {
        return f7135e.f(hVar, str);
    }

    public static final m i(Object obj) {
        return f7135e.i(obj);
    }

    public final x2.i e() {
        return this.f7139a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f7139a == mVar.f7139a && aa.k.a(this.f7140b, mVar.f7140b) && this.f7141c == mVar.f7141c && aa.k.a(this.f7142d, mVar.f7142d);
    }

    public final int f() {
        return this.f7141c;
    }

    public final String g() {
        return this.f7142d;
    }

    public final Object h() {
        return this.f7140b;
    }

    public int hashCode() {
        int hashCode = this.f7139a.hashCode() * 31;
        Object obj = this.f7140b;
        return ((((hashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.f7141c) * 31) + this.f7142d.hashCode();
    }

    public String toString() {
        return "ExternalApiResult(actionResult=" + this.f7139a + ", returnValue=" + this.f7140b + ", errorCode=" + this.f7141c + ", message=" + this.f7142d + PolyshapeWriter.KEY_ARG_END;
    }

    private m(x2.i iVar, Object obj, String str) {
        this(iVar, obj, v.d(str) ? 1 : 0, str);
    }

    /* synthetic */ m(x2.i iVar, Object obj, String str, int i10, aa.g gVar) {
        this(iVar, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? "" : str);
    }
}
