package com.google.crypto.tink.internal;

import C0.L;
import C0.Q;
import C0.V;
import C0.n0;
import C0.s0;
import S0.m0;
import android.content.Context;
import android.view.View;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import l0.a0;
import v0.AbstractC1352O;
import v0.C1351N;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10757a;

    public abstract AbstractC0585a a(AbstractC0585a abstractC0585a);

    public abstract void b(int i9, String... strArr);

    public abstract Context c();

    public boolean d() {
        int i9;
        a0 a0Var = (a0) this.f10757a;
        View view = a0Var.f13873c.f13984U;
        if (view != null) {
            i9 = 4;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i9 = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(h.e.i(visibility, "Unknown visibility "));
                    }
                    i9 = 3;
                }
            }
        } else {
            i9 = 0;
        }
        int i10 = a0Var.f13871a;
        if (i9 != i10) {
            return (i9 == 2 || i10 == 2) ? false : true;
        }
        return true;
    }

    public Map e() {
        return Collections.EMPTY_MAP;
    }

    public void f(int i9, int i10) {
        if (i9 != i10) {
            int i11 = i9 + 1;
            L l = (L) this;
            l.Y();
            AbstractC1506a.c(i9 >= 0 && i9 <= i11 && i10 >= 0);
            ArrayList arrayList = l.f684p;
            int size = arrayList.size();
            int min = Math.min(i11, size);
            int min2 = Math.min(i10, size - (min - i9));
            if (i9 >= size || i9 == min || i9 == min2) {
                return;
            }
            AbstractC1352O v9 = l.v();
            l.f646F++;
            AbstractC1527v.L(arrayList, i9, min, min2);
            m0 m0Var = l.f651K;
            m0Var.getClass();
            l.f651K = m0Var;
            s0 s0Var = new s0(arrayList, l.f651K);
            n0 n0Var = l.f673e0;
            n0 D8 = l.D(n0Var, s0Var, l.y(v9, s0Var, l.w(n0Var), l.p(l.f673e0)));
            m0 m0Var2 = l.f651K;
            V v10 = l.l;
            v10.getClass();
            v10.f773u.a(19, new Q(i9, min, min2, m0Var2)).b();
            l.W(D8, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public abstract AbstractC0585a g(AbstractC0593i abstractC0593i);

    public abstract void h(int i9, long j9, boolean z8);

    public abstract boolean i(String str);

    public abstract void j(String str, String str2, String str3, int i9, String... strArr);

    public abstract void k(AbstractC0585a abstractC0585a);

    public g(int i9) {
        switch (i9) {
            case 4:
                this.f10757a = new C1351N();
                break;
            default:
                this.f10757a = new LinkedHashMap();
                break;
        }
    }

    public g(a0 operation) {
        kotlin.jvm.internal.k.f(operation, "operation");
        this.f10757a = operation;
    }
}
