package i3;

import aa.g;
import aa.k;
import aa.l;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.medallia.digital.mobilesdk.o2;
import java.util.Locale;
import n9.h;
import n9.j;
import p3.q;
import u3.g0;
import u3.h0;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: g, reason: collision with root package name */
    public static final a f29220g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f29221a;

    /* renamed from: b, reason: collision with root package name */
    private final q f29222b;

    /* renamed from: c, reason: collision with root package name */
    private final float f29223c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f29224d;

    /* renamed from: e, reason: collision with root package name */
    private final h f29225e;

    /* renamed from: f, reason: collision with root package name */
    private final h f29226f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public enum b {
        Internal,
        External
    }

    /* renamed from: i3.c$c, reason: collision with other inner class name */
    static final class C0228c extends l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f29230b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f29231c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0228c(b bVar, String str) {
            super(0);
            this.f29230b = bVar;
            this.f29231c = str;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String b() {
            String x10;
            String x11;
            String x12;
            String x13;
            if (this.f29230b == b.External) {
                return null;
            }
            String lowerCase = this.f29231c.toLowerCase(Locale.ROOT);
            k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            x10 = ha.q.x(lowerCase, ".", "_", false, 4, null);
            x11 = ha.q.x(x10, o2.f23978c, "_", false, 4, null);
            x12 = ha.q.x(x11, "\\", "_", false, 4, null);
            x13 = ha.q.x(x12, "-", "_", false, 4, null);
            return x13;
        }
    }

    static final class d extends l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f29232b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ i3.b f29233c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f29234d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b bVar, i3.b bVar2, String str) {
            super(0);
            this.f29232b = bVar;
            this.f29233c = bVar2;
            this.f29234d = str;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String b() {
            if (this.f29232b != b.Internal) {
                return this.f29234d;
            }
            StringBuilder sb2 = new StringBuilder();
            h0 h0Var = g0.f34456a.get().f27247h;
            String e10 = h0Var != null ? h0Var.e() : null;
            if (e10 == null) {
                e10 = "";
            }
            sb2.append(e10);
            sb2.append(o2.f23978c);
            if (g0.f34473r.i(this.f29233c.c())) {
                sb2.append(this.f29233c.c());
                sb2.append(o2.f23978c);
            }
            sb2.append(this.f29234d);
            return sb2.toString();
        }
    }

    public c(i3.b bVar, String str, b bVar2, String str2, q qVar, float f10, boolean z10) {
        h a10;
        h a11;
        k.f(bVar, "parent");
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        k.f(bVar2, "type");
        k.f(str2, FirebaseAnalytics.Param.LOCATION);
        k.f(qVar, "options");
        this.f29221a = str;
        this.f29222b = qVar;
        this.f29223c = f10;
        this.f29224d = z10;
        a10 = j.a(new d(bVar2, bVar, str2));
        this.f29225e = a10;
        a11 = j.a(new C0228c(bVar2, str2));
        this.f29226f = a11;
    }

    public final float a() {
        return this.f29223c;
    }

    public final String b() {
        return this.f29221a;
    }

    public final q c() {
        return this.f29222b;
    }

    public final String d() {
        return (String) this.f29226f.getValue();
    }

    public final String e() {
        return (String) this.f29225e.getValue();
    }

    public final boolean f() {
        return this.f29224d;
    }
}
