package okhttp3;

import a6.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface CookieJar {

    /* renamed from: a, reason: collision with root package name */
    public static final a f14046a = a.f14048a;

    /* renamed from: b, reason: collision with root package name */
    public static final CookieJar f14047b = new a.C0159a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14048a = new a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: okhttp3.CookieJar$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0159a implements CookieJar {
            @Override // okhttp3.CookieJar
            public void a(u uVar, List list) {
                h.f(uVar, "url");
                h.f(list, "cookies");
            }

            @Override // okhttp3.CookieJar
            public List b(u uVar) {
                h.f(uVar, "url");
                return m.j();
            }
        }

        private a() {
        }
    }

    void a(u uVar, List list);

    List b(u uVar);
}
