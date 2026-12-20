package g3;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class r extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public static final a f28089a = new a(null);

    public static final class a {

        /* renamed from: g3.r$a$a, reason: collision with other inner class name */
        public static final class C0213a implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a10;
                a10 = q9.b.a((String) obj, (String) obj2);
                return a10;
            }
        }

        static final class b extends aa.l implements z9.l {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Map f28090b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ r3.b f28091c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Map map, r3.b bVar) {
                super(1);
                this.f28090b = map;
                this.f28091c = bVar;
            }

            @Override // z9.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence j(String str) {
                aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
                return str + ':' + this.f28090b.get(str) + " = \"" + this.f28091c.k(str) + JsonFactory.DEFAULT_QUOTE_CHAR;
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(q qVar, r3.b bVar) {
            HashMap hashMap = new HashMap();
            qVar.C(hashMap);
            return qVar + "   Panel: '" + bVar.getDefinition().getName() + "'   " + c(hashMap, bVar);
        }

        private final String c(Map map, r3.b bVar) {
            List Q;
            String H;
            Q = o9.w.Q(map.keySet(), new C0213a());
            H = o9.w.H(Q, "  ", null, null, 0, null, new b(map, bVar), 30, null);
            return H;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar, r3.b bVar, Throwable th) {
        super(f28089a.b(qVar, bVar), th);
        aa.k.f(qVar, "expression");
        aa.k.f(bVar, "contextEntity");
        aa.k.f(th, "cause");
    }
}
