package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p125he.e;
import p125he.f;
import p125he.i;
import p125he.l;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractStrictEqualityTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3042d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3042d f32786a = new C3042d();

    private C3042d() {
    }

    public static boolean a(l lVar, f fVar, f fVar2) {
        if (lVar.i(fVar) != lVar.i(fVar2) || lVar.B(fVar) != lVar.B(fVar2) || lVar.P(fVar) != lVar.P(fVar2) || !lVar.m0(lVar.d(fVar), lVar.d(fVar2))) {
            return false;
        }
        if (lVar.I(fVar, fVar2)) {
            return true;
        }
        int i10 = lVar.i(fVar);
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarU = lVar.u(fVar, i11);
            i iVarU2 = lVar.u(fVar2, i11);
            if (lVar.f0(iVarU) != lVar.f0(iVarU2)) {
                return false;
            }
            if (!lVar.f0(iVarU)) {
                if (lVar.e0(iVarU) != lVar.e0(iVarU2)) {
                    return false;
                }
                F0 f0G0 = lVar.g0(iVarU);
                Intrinsics.c(f0G0);
                F0 f0G1 = lVar.g0(iVarU2);
                Intrinsics.c(f0G1);
                if (!b(lVar, f0G0, f0G1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean b(l lVar, e eVar, e eVar2) {
        if (eVar == eVar2) {
            return true;
        }
        Y yN = lVar.n(eVar);
        Y yN2 = lVar.n(eVar2);
        if (yN != null && yN2 != null) {
            return a(lVar, yN, yN2);
        }
        G gW = lVar.W(eVar);
        G gW2 = lVar.W(eVar2);
        if (gW == null || gW2 == null) {
            return false;
        }
        return a(lVar, lVar.z(gW), lVar.z(gW2)) && a(lVar, lVar.E(gW), lVar.E(gW2));
    }
}
