package okhttp3;

import a6.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface CookieJar {

    /* renamed from: a, reason: collision with root package name */
    public static final a f14043a = a.f14045a;

    /* renamed from: b, reason: collision with root package name */
    public static final CookieJar f14044b = new a.C0159a();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14045a = new a();

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
