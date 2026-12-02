package P5;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0596p implements Function2 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3811H;

    public /* synthetic */ C0596p(int i6) {
        this.f3811H = i6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        int i6;
        v5.d dVar;
        switch (this.f3811H) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                return ((v5.j) obj).H((v5.h) obj2);
            case 2:
                return ((v5.j) obj).H((v5.h) obj2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 4:
                v5.h hVar = (v5.h) obj2;
                if (hVar instanceof j0) {
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        i6 = num.intValue();
                    } else {
                        i6 = 1;
                    }
                    if (i6 == 0) {
                        return hVar;
                    }
                    return Integer.valueOf(i6 + 1);
                }
                return obj;
            case 5:
                j0 j0Var = (j0) obj;
                v5.h hVar2 = (v5.h) obj2;
                if (j0Var == null) {
                    if (hVar2 instanceof j0) {
                        return (j0) hVar2;
                    }
                    return null;
                }
                return j0Var;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return (U5.w) obj;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                s0.N n6 = (s0.N) obj;
                Throwable th = (Throwable) obj2;
                G5.i.f("msg", n6);
                C0592l c0592l = n6.f12640b;
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                c0592l.G(new C0594n(th, false));
                return C1686n.f12852a;
            case 8:
                String str = (String) obj;
                v5.h hVar3 = (v5.h) obj2;
                G5.i.f("acc", str);
                G5.i.f("element", hVar3);
                if (str.length() == 0) {
                    return hVar3.toString();
                }
                return str + ", " + hVar3;
            default:
                v5.j jVar = (v5.j) obj;
                v5.h hVar4 = (v5.h) obj2;
                G5.i.f("acc", jVar);
                G5.i.f("element", hVar4);
                v5.j t6 = jVar.t(hVar4.getKey());
                v5.k kVar = v5.k.f13850H;
                if (t6 != kVar) {
                    v5.f fVar = v5.f.f13849H;
                    v5.g gVar = (v5.g) t6.c(fVar);
                    if (gVar == null) {
                        dVar = new v5.d(t6, hVar4);
                    } else {
                        v5.j t7 = t6.t(fVar);
                        if (t7 == kVar) {
                            return new v5.d(hVar4, gVar);
                        }
                        dVar = new v5.d(new v5.d(t7, hVar4), gVar);
                    }
                    return dVar;
                }
                return hVar4;
        }
    }
}
