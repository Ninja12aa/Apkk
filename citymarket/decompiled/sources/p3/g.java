package p3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class g extends j {
    public static final a Y = new a(null);
    private final b W;
    private final List X;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final j a(j jVar, String str) {
            j e10;
            aa.k.f(jVar, "mainClass");
            aa.k.f(str, "addedBehaviorClassPropertyName");
            String k10 = jVar.k(str);
            aa.k.e(k10, "mainClass.optStringPrope…ehaviorClassPropertyName)");
            aa.g gVar = null;
            if (!x3.v.d(k10) || (e10 = jVar.Z1().e(k10)) == null) {
                return null;
            }
            l Z1 = jVar.Z1();
            aa.k.e(Z1, "mainClass.theme");
            g gVar2 = new g(Z1, b.FirstInList, gVar);
            gVar2.X.add(e10);
            gVar2.X.add(jVar);
            return gVar2;
        }

        public final j b(j jVar, j jVar2) {
            aa.k.f(jVar, "mainClass");
            aa.g gVar = null;
            if (jVar2 == null) {
                return null;
            }
            l Z1 = jVar.Z1();
            aa.k.e(Z1, "mainClass.theme");
            g gVar2 = new g(Z1, b.FirstInList, gVar);
            gVar2.X.add(jVar2);
            gVar2.X.add(jVar);
            return gVar2;
        }

        public final j c(String str, l lVar) {
            List p02;
            aa.k.f(str, "className");
            aa.k.f(lVar, "theme");
            g gVar = new g(lVar, b.Css, null);
            gVar.setName(str);
            List list = gVar.X;
            p02 = ha.r.p0(str, new char[]{PolyshapeWriter.KEY_SEPERATOR}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = p02.iterator();
            while (it.hasNext()) {
                j e10 = lVar.e((String) it.next());
                if (e10 != null) {
                    arrayList.add(e10);
                }
            }
            list.addAll(arrayList);
            return gVar;
        }
    }

    private enum b {
        Css,
        FirstInList
    }

    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32571a;

        static {
            int[] iArr = new int[b.values().length];
            iArr[b.Css.ordinal()] = 1;
            iArr[b.FirstInList.ordinal()] = 2;
            f32571a = iArr;
        }
    }

    private g(l lVar, b bVar) {
        super(lVar, null);
        this.W = bVar;
        this.X = new ArrayList();
    }

    private final Object A2(String str) {
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            Object a10 = ((j) it.next()).a(str);
            if (a10 != null) {
                return a10;
            }
        }
        return super.a(str);
    }

    public static final j x2(j jVar, String str) {
        return Y.a(jVar, str);
    }

    public static final j y2(j jVar, j jVar2) {
        return Y.b(jVar, jVar2);
    }

    private final Object z2(String str) {
        Object a10;
        Iterator it = this.X.iterator();
        u uVar = null;
        while (it.hasNext()) {
            u T1 = ((j) it.next()).T1(str);
            if (T1 != null) {
                if (uVar != null) {
                    l lVar = this.f32578i;
                    aa.k.e(lVar, "mTheme");
                    if (T1.b(lVar, uVar)) {
                    }
                }
                uVar = T1;
            }
        }
        return (uVar == null || (a10 = uVar.a()) == null) ? super.a(str) : a10;
    }

    @Override // p3.j, r3.k, b2.h
    public Object a(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        int i10 = c.f32571a[this.W.ordinal()];
        if (i10 == 1) {
            return z2(str);
        }
        if (i10 == 2) {
            return A2(str);
        }
        throw new n9.l();
    }

    public Object clone() {
        return super.clone();
    }

    public /* synthetic */ g(l lVar, b bVar, aa.g gVar) {
        this(lVar, bVar);
    }
}
