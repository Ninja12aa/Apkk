package a6;

import a6.t;
import java.util.List;
import kotlin.reflect.KClass;
import okhttp3.internal.EmptyTags;
import okhttp3.internal.Tags;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.http.HttpMethod;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final u f397a;

    /* renamed from: b, reason: collision with root package name */
    private final String f398b;

    /* renamed from: c, reason: collision with root package name */
    private final t f399c;

    /* renamed from: d, reason: collision with root package name */
    private final z f400d;

    /* renamed from: e, reason: collision with root package name */
    private final u f401e;

    /* renamed from: f, reason: collision with root package name */
    private final Tags f402f;

    /* renamed from: g, reason: collision with root package name */
    private c f403g;

    public y(a aVar) {
        s5.h.f(aVar, "builder");
        u j6 = aVar.j();
        if (j6 != null) {
            this.f397a = j6;
            this.f398b = aVar.h();
            this.f399c = aVar.g().e();
            this.f400d = aVar.e();
            this.f401e = aVar.f();
            this.f402f = aVar.i();
            return;
        }
        throw new IllegalStateException("url == null");
    }

    public final z a() {
        return this.f400d;
    }

    public final c b() {
        c cVar = this.f403g;
        if (cVar == null) {
            c a7 = c.f164n.a(this.f399c);
            this.f403g = a7;
            return a7;
        }
        return cVar;
    }

    public final u c() {
        return this.f401e;
    }

    public final Tags d() {
        return this.f402f;
    }

    public final String e(String str) {
        s5.h.f(str, "name");
        return this.f399c.a(str);
    }

    public final t f() {
        return this.f399c;
    }

    public final List g(String str) {
        s5.h.f(str, "name");
        return this.f399c.g(str);
    }

    public final boolean h() {
        return this.f397a.i();
    }

    public final String i() {
        return this.f398b;
    }

    public final a j() {
        return new a(this);
    }

    public final Object k(Class cls) {
        s5.h.f(cls, "type");
        return l(r5.a.c(cls));
    }

    public final Object l(KClass kClass) {
        s5.h.f(kClass, "type");
        return r5.a.a(kClass).cast(this.f402f.get(kClass));
    }

    public final u m() {
        return this.f397a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.f398b);
        sb.append(", url=");
        sb.append(this.f397a);
        if (this.f399c.size() != 0) {
            sb.append(", headers=[");
            int i6 = 0;
            for (Object obj : this.f399c) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.m.s();
                }
                g5.k kVar = (g5.k) obj;
                String str = (String) kVar.a();
                String str2 = (String) kVar.b();
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (_UtilCommonKt.isSensitiveHeader(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i6 = i7;
            }
            sb.append(']');
        }
        if (!s5.h.a(this.f402f, EmptyTags.INSTANCE)) {
            sb.append(", tags=");
            sb.append(this.f402f);
        }
        sb.append('}');
        return sb.toString();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private u f404a;

        /* renamed from: b, reason: collision with root package name */
        private String f405b;

        /* renamed from: c, reason: collision with root package name */
        private t.a f406c;

        /* renamed from: d, reason: collision with root package name */
        private z f407d;

        /* renamed from: e, reason: collision with root package name */
        private u f408e;

        /* renamed from: f, reason: collision with root package name */
        private Tags f409f;

        public a() {
            this.f409f = EmptyTags.INSTANCE;
            this.f405b = "GET";
            this.f406c = new t.a();
        }

        private final String c(String str) {
            if (kotlin.text.l.A(str, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String substring = str.substring(3);
                s5.h.e(substring, "substring(...)");
                sb.append(substring);
                return sb.toString();
            }
            if (kotlin.text.l.A(str, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https:");
                String substring2 = str.substring(4);
                s5.h.e(substring2, "substring(...)");
                sb2.append(substring2);
                return sb2.toString();
            }
            return str;
        }

        public y a() {
            return new y(this);
        }

        public final a b(u uVar) {
            this.f408e = uVar;
            return this;
        }

        public a d() {
            return m("GET", null);
        }

        public final z e() {
            return this.f407d;
        }

        public final u f() {
            return this.f408e;
        }

        public final t.a g() {
            return this.f406c;
        }

        public final String h() {
            return this.f405b;
        }

        public final Tags i() {
            return this.f409f;
        }

        public final u j() {
            return this.f404a;
        }

        public a k(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            this.f406c.i(str, str2);
            return this;
        }

        public a l(t tVar) {
            s5.h.f(tVar, "headers");
            this.f406c = tVar.d();
            return this;
        }

        public a m(String str, z zVar) {
            s5.h.f(str, "method");
            if (str.length() > 0) {
                if (zVar == null) {
                    if (HttpMethod.requiresRequestBody(str)) {
                        throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                    }
                } else if (!HttpMethod.permitsRequestBody(str)) {
                    throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
                }
                this.f405b = str;
                this.f407d = zVar;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true");
        }

        public a n(String str) {
            s5.h.f(str, "name");
            this.f406c.h(str);
            return this;
        }

        public a o(Class cls, Object obj) {
            s5.h.f(cls, "type");
            return p(r5.a.c(cls), obj);
        }

        public final a p(KClass kClass, Object obj) {
            s5.h.f(kClass, "type");
            this.f409f = this.f409f.plus(kClass, obj);
            return this;
        }

        public a q(u uVar) {
            s5.h.f(uVar, "url");
            this.f404a = uVar;
            return this;
        }

        public a r(String str) {
            s5.h.f(str, "url");
            return q(u.f341j.c(c(str)));
        }

        public a(y yVar) {
            s5.h.f(yVar, "request");
            this.f409f = EmptyTags.INSTANCE;
            this.f404a = yVar.m();
            this.f405b = yVar.i();
            this.f407d = yVar.a();
            this.f409f = yVar.d();
            this.f406c = yVar.f().d();
            this.f408e = yVar.c();
        }
    }

    public /* synthetic */ y(u uVar, t tVar, String str, z zVar, int i6, s5.f fVar) {
        this(uVar, (i6 & 2) != 0 ? t.f337e.a(new String[0]) : tVar, (i6 & 4) != 0 ? "\u0000" : str, (i6 & 8) != 0 ? null : zVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y(u uVar, t tVar, String str, z zVar) {
        this(r2.m(str, zVar));
        s5.h.f(uVar, "url");
        s5.h.f(tVar, "headers");
        s5.h.f(str, "method");
        a l6 = new a().q(uVar).l(tVar);
        if (s5.h.a(str, "\u0000")) {
            if (zVar != null) {
                str = "POST";
            } else {
                str = "GET";
            }
        }
    }
}
