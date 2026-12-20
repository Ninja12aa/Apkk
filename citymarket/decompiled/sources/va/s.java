package va;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.api.client.http.UrlEncodedParser;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import va.v;

/* loaded from: classes3.dex */
public final class s extends c0 {

    /* renamed from: b, reason: collision with root package name */
    private final List f35105b;

    /* renamed from: c, reason: collision with root package name */
    private final List f35106c;

    /* renamed from: e, reason: collision with root package name */
    public static final b f35104e = new b(null);

    /* renamed from: d, reason: collision with root package name */
    private static final y f35103d = y.f35145g.a(UrlEncodedParser.CONTENT_TYPE);

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f35107a;

        /* renamed from: b, reason: collision with root package name */
        private final List f35108b;

        /* renamed from: c, reason: collision with root package name */
        private final Charset f35109c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            List list = this.f35107a;
            v.b bVar = v.f35122l;
            list.add(v.b.b(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f35109c, 91, null));
            this.f35108b.add(v.b.b(bVar, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f35109c, 91, null));
            return this;
        }

        public final s b() {
            return new s(this.f35107a, this.f35108b);
        }

        public a(Charset charset) {
            this.f35109c = charset;
            this.f35107a = new ArrayList();
            this.f35108b = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i10, aa.g gVar) {
            this((i10 & 1) != 0 ? null : charset);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }
    }

    public s(List list, List list2) {
        aa.k.f(list, "encodedNames");
        aa.k.f(list2, "encodedValues");
        this.f35105b = wa.c.Q(list);
        this.f35106c = wa.c.Q(list2);
    }

    private final long g(kb.g gVar, boolean z10) {
        kb.f l10;
        if (z10) {
            l10 = new kb.f();
        } else {
            aa.k.c(gVar);
            l10 = gVar.l();
        }
        int size = this.f35105b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                l10.writeByte(38);
            }
            l10.g0((String) this.f35105b.get(i10));
            l10.writeByte(61);
            l10.g0((String) this.f35106c.get(i10));
        }
        if (!z10) {
            return 0L;
        }
        long N = l10.N();
        l10.a();
        return N;
    }

    @Override // va.c0
    public long a() {
        return g(null, true);
    }

    @Override // va.c0
    public y b() {
        return f35103d;
    }

    @Override // va.c0
    public void f(kb.g gVar) {
        aa.k.f(gVar, "sink");
        g(gVar, false);
    }
}
