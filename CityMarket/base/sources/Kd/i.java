package Kd;

import Zd.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.v0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.text.StringsKt;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: RawType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends G {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Y lowerBound, @NotNull Y upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }

    private i(Y y10, Y y11, boolean z10) {
        super(y10, y11);
        if (z10) {
            return;
        }
        p174kotlin.reflect.jvm.internal.impl.types.checker.e.f32754a.d(y10, y11);
    }

    public static final ArrayList W0(t tVar, P p10) {
        List<w0> listK0 = p10.K0();
        ArrayList arrayList = new ArrayList(q.m(listK0, 10));
        Iterator<T> it = listK0.iterator();
        while (it.hasNext()) {
            arrayList.add(tVar.d0((w0) it.next()));
        }
        return arrayList;
    }

    public static final String X0(String str, String str2) {
        if (!StringsKt.C(str, '<')) {
            return str;
        }
        return StringsKt.T(str, '<') + '<' + str2 + '>' + StringsKt.S('>', str, str);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 Q0(boolean z10) {
        return new i(this.f32697b.Q0(z10), this.f32698c.Q0(z10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    public final F0 S0(o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new i(this.f32697b.S0(newAttributes), this.f32698c.S0(newAttributes));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final Y T0() {
        return this.f32697b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.types.G
    @NotNull
    public final String U0(@NotNull t renderer, @NotNull t options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        Y y10 = this.f32697b;
        String strX = renderer.X(y10);
        Y y11 = this.f32698c;
        String strX2 = renderer.X(y11);
        if (options.f32556e.n()) {
            return "raw (" + strX + ".." + strX2 + ')';
        }
        if (y11.K0().isEmpty()) {
            return renderer.E(strX, strX2, p141ie.d.e(this));
        }
        ArrayList arrayListW0 = W0(renderer, y10);
        ArrayList arrayListW1 = W0(renderer, y11);
        String strN = CollectionsKt.N(arrayListW0, ", ", null, null, 0, h.f4418a, 30);
        ArrayList arrayListN0 = CollectionsKt.n0(arrayListW0, arrayListW1);
        if (!arrayListN0.isEmpty()) {
            Iterator it = arrayListN0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strX2 = X0(strX2, strN);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.f31174a;
                String str2 = (String) pair.f31175b;
                if (!Intrinsics.a(str, StringsKt.L(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strX2 = X0(strX2, strN);
            break;
        }
        String strX0 = X0(strX, strN);
        return Intrinsics.a(strX0, strX2) ? strX0 : renderer.E(strX0, strX2, p141ie.d.e(this));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.F0
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final G R0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        P pA = kotlinTypeRefiner.a(this.f32697b);
        Intrinsics.d(pA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        P pA2 = kotlinTypeRefiner.a(this.f32698c);
        Intrinsics.d(pA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new i((Y) pA, (Y) pA2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.types.G, p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final l s() {
        InterfaceC3366d interfaceC3366dQ = M0().q();
        v0 v0Var = null;
        Object[] objArr = 0;
        InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
        if (interfaceC3364b != null) {
            l lVarB0 = interfaceC3364b.b0(new g(v0Var, 1, objArr == true ? 1 : 0));
            Intrinsics.checkNotNullExpressionValue(lVarB0, "getMemberScope(...)");
            return lVarB0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + M0().q()).toString());
    }
}
