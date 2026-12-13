package S7;

import Q7.B;
import Q7.C0234m;
import a.AbstractC0345a;
import b2.C0430i;
import x7.C1502k;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final i f6341a = new i();

    public static c a(int i9, a aVar, int i10) {
        if ((i10 & 2) != 0) {
            aVar = a.f6302a;
        }
        if (i9 == -2) {
            if (aVar != a.f6302a) {
                return new n(1, aVar);
            }
            g.f6339g.getClass();
            return new c(f.f6338b);
        }
        if (i9 != -1) {
            return i9 != 0 ? i9 != Integer.MAX_VALUE ? aVar == a.f6302a ? new c(i9) : new n(i9, aVar) : new c(com.google.android.gms.common.api.f.API_PRIORITY_OTHER) : aVar == a.f6302a ? new c(0) : new n(1, aVar);
        }
        if (aVar == a.f6302a) {
            return new n(1, a.f6303b);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r5v5, types: [I7.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(r rVar, C0430i c0430i, B7.c cVar) {
        o oVar;
        int i9;
        try {
            if (cVar instanceof o) {
                oVar = (o) cVar;
                int i10 = oVar.f6347c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    oVar.f6347c = i10 - Integer.MIN_VALUE;
                    Object obj = oVar.f6346b;
                    A7.a aVar = A7.a.f168a;
                    i9 = oVar.f6347c;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        if (oVar.getContext().get(B.f5504b) != rVar) {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                        }
                        oVar.f6345a = c0430i;
                        oVar.f6347c = 1;
                        C0234m c0234m = new C0234m(1, AbstractC0345a.m(oVar));
                        c0234m.r();
                        ((q) rVar).R(new p(c0234m, 0));
                        c0430i = c0430i;
                        if (c0234m.q() == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r52 = oVar.f6345a;
                        p8.a.B(obj);
                        c0430i = r52;
                    }
                    c0430i.invoke();
                    return C1502k.f17666a;
                }
            }
            if (i9 != 0) {
            }
            c0430i.invoke();
            return C1502k.f17666a;
        } catch (Throwable th) {
            c0430i.invoke();
            throw th;
        }
        oVar = new o(cVar);
        Object obj2 = oVar.f6346b;
        A7.a aVar2 = A7.a.f168a;
        i9 = oVar.f6347c;
    }
}
