package ia;

import n9.n;

/* loaded from: classes3.dex */
public abstract class s0 {
    public static final void a(r0 r0Var, int i10) {
        r9.d b10 = r0Var.b();
        boolean z10 = i10 == 4;
        if (z10 || !(b10 instanceof kotlinx.coroutines.internal.d) || b(i10) != b(r0Var.f29430c)) {
            d(r0Var, b10, z10);
            return;
        }
        d0 d0Var = ((kotlinx.coroutines.internal.d) b10).f30338d;
        r9.g context = b10.getContext();
        if (d0Var.i(context)) {
            d0Var.g(context, r0Var);
        } else {
            e(r0Var);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final void d(r0 r0Var, r9.d dVar, boolean z10) {
        Object d10;
        Object f10 = r0Var.f();
        Throwable c10 = r0Var.c(f10);
        if (c10 != null) {
            n.a aVar = n9.n.f31755a;
            d10 = n9.o.a(c10);
        } else {
            n.a aVar2 = n9.n.f31755a;
            d10 = r0Var.d(f10);
        }
        Object a10 = n9.n.a(d10);
        if (!z10) {
            dVar.i(a10);
            return;
        }
        kotlinx.coroutines.internal.d dVar2 = (kotlinx.coroutines.internal.d) dVar;
        r9.d dVar3 = dVar2.f30339e;
        Object obj = dVar2.f30341g;
        r9.g context = dVar3.getContext();
        Object c11 = kotlinx.coroutines.internal.a0.c(context, obj);
        if (c11 != kotlinx.coroutines.internal.a0.f30327a) {
            c0.f(dVar3, context, c11);
        }
        try {
            dVar2.f30339e.i(a10);
            n9.u uVar = n9.u.f31761a;
        } finally {
            kotlinx.coroutines.internal.a0.a(context, c11);
        }
    }

    private static final void e(r0 r0Var) {
        x0 b10 = b2.f29373a.b();
        if (b10.d0()) {
            b10.J(r0Var);
            return;
        }
        b10.a0(true);
        try {
            d(r0Var, r0Var.b(), true);
            do {
            } while (b10.u0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
