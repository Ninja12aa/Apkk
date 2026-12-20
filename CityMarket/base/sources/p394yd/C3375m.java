package p394yd;

import Zd.a;
import Zd.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.d;

/* JADX INFO: renamed from: yd.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: descriptorUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3375m {
    @Nullable
    public static final InterfaceC3366d a(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        InterfaceC3369g interfaceC3369gE = interfaceC3369g.e();
        if (interfaceC3369gE == null || (interfaceC3369g instanceof C)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(interfaceC3369gE, "<this>");
        if (!(interfaceC3369gE.e() instanceof C)) {
            return a(interfaceC3369gE);
        }
        if (interfaceC3369gE instanceof InterfaceC3366d) {
            return (InterfaceC3366d) interfaceC3369gE;
        }
        return null;
    }

    @Nullable
    public static final InterfaceC3364b b(@NotNull InterfaceC3385x interfaceC3385x, @NotNull c fqName, @NotNull NoLookupLocation lookupLocation) {
        l lVarY0;
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(lookupLocation, "lookupLocation");
        if (fqName.f32390a.c()) {
            return null;
        }
        l lVarS = interfaceC3385x.N(fqName.b()).s();
        d dVar = fqName.f32390a;
        InterfaceC3366d interfaceC3366dF = ((a) lVarS).f(dVar.f(), lookupLocation);
        InterfaceC3364b interfaceC3364b = interfaceC3366dF instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF : null;
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        InterfaceC3364b interfaceC3364bB = b(interfaceC3385x, fqName.b(), lookupLocation);
        InterfaceC3366d interfaceC3366dF2 = (interfaceC3364bB == null || (lVarY0 = interfaceC3364bB.y0()) == null) ? null : lVarY0.f(dVar.f(), lookupLocation);
        if (interfaceC3366dF2 instanceof InterfaceC3364b) {
            return (InterfaceC3364b) interfaceC3366dF2;
        }
        return null;
    }
}
