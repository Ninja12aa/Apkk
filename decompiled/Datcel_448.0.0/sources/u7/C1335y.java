package u7;

import android.util.Log;
import java.util.List;
import r2.AbstractC1198l;
import x7.C1497f;
import x7.C1498g;
import x7.C1502k;

/* renamed from: u7.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1335y implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16715a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R2.C f16716b;

    public /* synthetic */ C1335y(R2.C c3, int i9) {
        this.f16715a = i9;
        this.f16716b = c3;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        List K8;
        List K9;
        C1498g c1498g = (C1498g) obj;
        switch (this.f16715a) {
            case 0:
                Throwable a2 = C1498g.a(c1498g.f17661a);
                R2.C c3 = this.f16716b;
                if (a2 != null) {
                    if (a2 instanceof C1311a) {
                        C1311a c1311a = (C1311a) a2;
                        K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                    } else {
                        K8 = y7.h.K(a2.getClass().getSimpleName(), a2.toString(), U4.e.i("Cause: ", a2.getCause(), ", Stacktrace: ", Log.getStackTraceString(a2)));
                    }
                    c3.h(K8);
                } else {
                    Object obj2 = c1498g.f17661a;
                    if (obj2 instanceof C1497f) {
                        obj2 = null;
                    }
                    c3.h(AbstractC1198l.m((Boolean) obj2));
                }
                break;
            default:
                Throwable a4 = C1498g.a(c1498g.f17661a);
                R2.C c9 = this.f16716b;
                if (a4 != null) {
                    if (a4 instanceof C1311a) {
                        C1311a c1311a2 = (C1311a) a4;
                        K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                    } else {
                        K9 = y7.h.K(a4.getClass().getSimpleName(), a4.toString(), U4.e.i("Cause: ", a4.getCause(), ", Stacktrace: ", Log.getStackTraceString(a4)));
                    }
                    c9.h(K9);
                } else {
                    Object obj3 = c1498g.f17661a;
                    if (obj3 instanceof C1497f) {
                        obj3 = null;
                    }
                    c9.h(AbstractC1198l.m((String) obj3));
                }
                break;
        }
        return C1502k.f17666a;
    }
}
