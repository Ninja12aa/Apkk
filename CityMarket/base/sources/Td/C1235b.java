package Td;

import java.util.Iterator;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.X;

/* JADX INFO: renamed from: Td.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1235b extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C1235b f8209a = new C1235b();

    private C1235b() {
    }

    public static final void a(InterfaceC3364b interfaceC3364b, LinkedHashSet<InterfaceC3364b> linkedHashSet, Zd.l lVar, boolean z10) {
        for (InterfaceC3369g interfaceC3369g : Zd.o.a.a(lVar, Zd.d.f10392n, 2)) {
            if (interfaceC3369g instanceof InterfaceC3364b) {
                InterfaceC3364b interfaceC3364bT = (InterfaceC3364b) interfaceC3369g;
                if (interfaceC3364bT.L()) {
                    p174kotlin.reflect.jvm.internal.impl.name.f name = interfaceC3364bT.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    InterfaceC3366d interfaceC3366dF = lVar.f(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC3364bT = interfaceC3366dF instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF : interfaceC3366dF instanceof X ? ((X) interfaceC3366dF).t() : null;
                }
                if (interfaceC3364bT == null) {
                    continue;
                } else {
                    if (interfaceC3364b == null) {
                        i.a(27);
                        throw null;
                    }
                    int i10 = i.f8218a;
                    Iterator<P> it = interfaceC3364bT.k().n().iterator();
                    while (it.hasNext()) {
                        if (i.p(it.next(), interfaceC3364b.G0())) {
                            linkedHashSet.add(interfaceC3364bT);
                            break;
                        }
                    }
                    if (z10) {
                        Zd.l lVarY0 = interfaceC3364bT.y0();
                        Intrinsics.checkNotNullExpressionValue(lVarY0, "getUnsubstitutedInnerClassesScope(...)");
                        a(interfaceC3364b, linkedHashSet, lVarY0, z10);
                    }
                }
            }
        }
    }
}
