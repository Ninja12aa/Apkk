package va;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import va.u;

/* loaded from: classes3.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    private d f34852a;

    /* renamed from: b, reason: collision with root package name */
    private final v f34853b;

    /* renamed from: c, reason: collision with root package name */
    private final String f34854c;

    /* renamed from: d, reason: collision with root package name */
    private final u f34855d;

    /* renamed from: e, reason: collision with root package name */
    private final c0 f34856e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f34857f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private v f34858a;

        /* renamed from: b, reason: collision with root package name */
        private String f34859b;

        /* renamed from: c, reason: collision with root package name */
        private u.a f34860c;

        /* renamed from: d, reason: collision with root package name */
        private c0 f34861d;

        /* renamed from: e, reason: collision with root package name */
        private Map f34862e;

        public a() {
            this.f34862e = new LinkedHashMap();
            this.f34859b = HttpMethods.GET;
            this.f34860c = new u.a();
        }

        public static /* synthetic */ a f(a aVar, c0 c0Var, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((i10 & 1) != 0) {
                c0Var = wa.c.f35463d;
            }
            return aVar.e(c0Var);
        }

        public a a(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            this.f34860c.a(str, str2);
            return this;
        }

        public b0 b() {
            v vVar = this.f34858a;
            if (vVar != null) {
                return new b0(vVar, this.f34859b, this.f34860c.d(), this.f34861d, wa.c.R(this.f34862e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        public a c(d dVar) {
            aa.k.f(dVar, "cacheControl");
            String dVar2 = dVar.toString();
            return dVar2.length() == 0 ? l(HttpHeaders.CACHE_CONTROL) : g(HttpHeaders.CACHE_CONTROL, dVar2);
        }

        public final a d() {
            return f(this, null, 1, null);
        }

        public a e(c0 c0Var) {
            return i(HttpMethods.DELETE, c0Var);
        }

        public a g(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            this.f34860c.h(str, str2);
            return this;
        }

        public a h(u uVar) {
            aa.k.f(uVar, "headers");
            this.f34860c = uVar.o();
            return this;
        }

        public a i(String str, c0 c0Var) {
            aa.k.f(str, FirebaseAnalytics.Param.METHOD);
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            if (c0Var == null) {
                if (!(true ^ bb.f.e(str))) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!bb.f.b(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            this.f34859b = str;
            this.f34861d = c0Var;
            return this;
        }

        public a j(c0 c0Var) {
            aa.k.f(c0Var, "body");
            return i(HttpMethods.POST, c0Var);
        }

        public a k(c0 c0Var) {
            aa.k.f(c0Var, "body");
            return i(HttpMethods.PUT, c0Var);
        }

        public a l(String str) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.f34860c.g(str);
            return this;
        }

        public a m(String str) {
            StringBuilder sb2;
            int i10;
            aa.k.f(str, ImagesContract.URL);
            if (!ha.q.z(str, "ws:", true)) {
                if (ha.q.z(str, "wss:", true)) {
                    sb2 = new StringBuilder();
                    sb2.append("https:");
                    i10 = 4;
                }
                return n(v.f35122l.d(str));
            }
            sb2 = new StringBuilder();
            sb2.append("http:");
            i10 = 3;
            String substring = str.substring(i10);
            aa.k.e(substring, "(this as java.lang.String).substring(startIndex)");
            sb2.append(substring);
            str = sb2.toString();
            return n(v.f35122l.d(str));
        }

        public a n(v vVar) {
            aa.k.f(vVar, ImagesContract.URL);
            this.f34858a = vVar;
            return this;
        }

        public a(b0 b0Var) {
            aa.k.f(b0Var, "request");
            this.f34862e = new LinkedHashMap();
            this.f34858a = b0Var.j();
            this.f34859b = b0Var.h();
            this.f34861d = b0Var.a();
            this.f34862e = b0Var.c().isEmpty() ? new LinkedHashMap() : o9.f0.n(b0Var.c());
            this.f34860c = b0Var.f().o();
        }
    }

    public b0(v vVar, String str, u uVar, c0 c0Var, Map map) {
        aa.k.f(vVar, ImagesContract.URL);
        aa.k.f(str, FirebaseAnalytics.Param.METHOD);
        aa.k.f(uVar, "headers");
        aa.k.f(map, "tags");
        this.f34853b = vVar;
        this.f34854c = str;
        this.f34855d = uVar;
        this.f34856e = c0Var;
        this.f34857f = map;
    }

    public final c0 a() {
        return this.f34856e;
    }

    public final d b() {
        d dVar = this.f34852a;
        if (dVar != null) {
            return dVar;
        }
        d b10 = d.f34902p.b(this.f34855d);
        this.f34852a = b10;
        return b10;
    }

    public final Map c() {
        return this.f34857f;
    }

    public final String d(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f34855d.l(str);
    }

    public final List e(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return this.f34855d.s(str);
    }

    public final u f() {
        return this.f34855d;
    }

    public final boolean g() {
        return this.f34853b.i();
    }

    public final String h() {
        return this.f34854c;
    }

    public final a i() {
        return new a(this);
    }

    public final v j() {
        return this.f34853b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(this.f34854c);
        sb2.append(", url=");
        sb2.append(this.f34853b);
        if (this.f34855d.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Object obj : this.f34855d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    o9.o.o();
                }
                n9.m mVar = (n9.m) obj;
                String str = (String) mVar.a();
                String str2 = (String) mVar.b();
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i10 = i11;
            }
            sb2.append(']');
        }
        if (!this.f34857f.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(this.f34857f);
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
