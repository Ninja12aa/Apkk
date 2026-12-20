package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3040c0 {
    @NotNull
    public static final F0 a(@NotNull F0 f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "<this>");
        C3064w c3064wA = C3064w.a.a(C3064w.f32849d, f10, z10);
        if (c3064wA != null) {
            return c3064wA;
        }
        Y yB = b(f10);
        return yB != null ? yB : f10.Q0(false);
    }

    public static final Y b(F0 f10) {
        O oD;
        p0 p0VarM0 = f10.M0();
        O o10 = p0VarM0 instanceof O ? (O) p0VarM0 : null;
        if (o10 == null) {
            return null;
        }
        LinkedHashSet<P> linkedHashSet = o10.f32708b;
        ArrayList arrayList = new ArrayList(q.m(linkedHashSet, 10));
        boolean z10 = false;
        for (P pA : linkedHashSet) {
            if (D0.g(pA)) {
                pA = a(pA.P0(), false);
                z10 = true;
            }
            arrayList.add(pA);
        }
        if (z10) {
            P pA2 = o10.f32707a;
            if (pA2 == null) {
                pA2 = null;
            } else if (D0.g(pA2)) {
                pA2 = a(pA2.P0(), false);
            }
            oD = new O(arrayList).d(pA2);
        } else {
            oD = null;
        }
        if (oD == null) {
            return null;
        }
        return oD.b();
    }

    @NotNull
    public static final Y c(@NotNull Y y10, @NotNull Y abbreviatedType) {
        Intrinsics.checkNotNullParameter(y10, "<this>");
        Intrinsics.checkNotNullParameter(abbreviatedType, "abbreviatedType");
        return A.d(y10) ? y10 : new C3035a(y10, abbreviatedType);
    }
}
