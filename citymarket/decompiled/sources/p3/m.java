package p3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import o9.w;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public abstract class m {

    static final class a extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f32609b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.f32609b = str;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object j(j jVar) {
            aa.k.f(jVar, "it");
            return jVar.R1(this.f32609b);
        }
    }

    static final class b extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f32610b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f32610b = str;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u j(j jVar) {
            aa.k.f(jVar, "it");
            return jVar.S1(this.f32610b);
        }
    }

    public static final Object a(l lVar, String str, String str2) {
        aa.k.f(lVar, "<this>");
        aa.k.f(str, "className");
        aa.k.f(str2, "propertyName");
        return b(lVar, str, new a(str2));
    }

    private static final Object b(l lVar, String str, z9.l lVar2) {
        List<l> M;
        M = w.M(lVar.h());
        Object obj = null;
        for (l lVar3 : M) {
            j e10 = lVar3.e(str);
            obj = e10 != null ? lVar2.j(e10) : b(lVar3, str, lVar2);
            if (obj != null) {
                break;
            }
        }
        return obj;
    }

    public static final u c(l lVar, String str, String str2) {
        aa.k.f(lVar, "<this>");
        aa.k.f(str, "className");
        aa.k.f(str2, "propertyName");
        return (u) b(lVar, str, new b(str2));
    }

    public static final boolean d(String str) {
        boolean F;
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        F = ha.r.F(str, PolyshapeWriter.KEY_SEPERATOR, false, 2, null);
        return F;
    }

    public static final String e(String str) {
        List p02;
        List P;
        String H;
        boolean q10;
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        String l10 = x3.v.l(str);
        aa.k.e(l10, "trimAll(name)");
        p02 = ha.r.p0(l10, new char[]{PolyshapeWriter.KEY_SEPERATOR}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : p02) {
            q10 = ha.q.q((String) obj);
            if (!q10) {
                arrayList.add(obj);
            }
        }
        P = w.P(arrayList);
        H = w.H(P, " ", null, null, 0, null, null, 62, null);
        return H;
    }
}
