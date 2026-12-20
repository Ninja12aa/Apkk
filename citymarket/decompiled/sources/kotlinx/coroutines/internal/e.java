package kotlinx.coroutines.internal;

import ia.b2;
import ia.k1;
import ia.x0;
import java.util.concurrent.CancellationException;
import n9.n;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final w f30346a = new w("UNDEFINED");

    /* renamed from: b, reason: collision with root package name */
    public static final w f30347b = new w("REUSABLE_CLAIMED");

    public static final void b(r9.d dVar, Object obj, z9.l lVar) {
        if (!(dVar instanceof d)) {
            dVar.i(obj);
            return;
        }
        d dVar2 = (d) dVar;
        Object c10 = ia.b0.c(obj, lVar);
        if (dVar2.f30338d.i(dVar2.getContext())) {
            dVar2.f30340f = c10;
            dVar2.f29430c = 1;
            dVar2.f30338d.g(dVar2.getContext(), dVar2);
            return;
        }
        x0 b10 = b2.f29373a.b();
        if (b10.d0()) {
            dVar2.f30340f = c10;
            dVar2.f29430c = 1;
            b10.J(dVar2);
            return;
        }
        b10.a0(true);
        try {
            k1 k1Var = (k1) dVar2.getContext().c(k1.U2);
            if (k1Var == null || k1Var.isActive()) {
                r9.d dVar3 = dVar2.f30339e;
                Object obj2 = dVar2.f30341g;
                r9.g context = dVar3.getContext();
                Object c11 = a0.c(context, obj2);
                if (c11 != a0.f30327a) {
                    ia.c0.f(dVar3, context, c11);
                }
                try {
                    dVar2.f30339e.i(obj);
                    n9.u uVar = n9.u.f31761a;
                } finally {
                    a0.a(context, c11);
                }
            } else {
                CancellationException k10 = k1Var.k();
                dVar2.a(c10, k10);
                n.a aVar = n9.n.f31755a;
                dVar2.i(n9.n.a(n9.o.a(k10)));
            }
            while (b10.u0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static /* synthetic */ void c(r9.d dVar, Object obj, z9.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        b(dVar, obj, lVar);
    }
}
