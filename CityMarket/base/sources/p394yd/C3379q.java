package p394yd;

import Td.x;
import Td.y;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p252pe.p;
import p252pe.t;

/* JADX INFO: renamed from: yd.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3379q {
    @Nullable
    public static final InterfaceC3364b a(@NotNull InterfaceC3385x interfaceC3385x, @NotNull b classId) {
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC3366d interfaceC3366dB = b(interfaceC3385x, classId);
        if (interfaceC3366dB instanceof InterfaceC3364b) {
            return (InterfaceC3364b) interfaceC3366dB;
        }
        return null;
    }

    @Nullable
    public static final InterfaceC3366d b(@NotNull InterfaceC3385x interfaceC3385x, @NotNull b classId) {
        InterfaceC3366d interfaceC3366dF;
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        C3384w<x> c3384w = y.f8232a;
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        x xVar = (x) interfaceC3385x.y(y.f8232a);
        InterfaceC3385x interfaceC3385xA = xVar != null ? xVar.a() : null;
        if (interfaceC3385xA == null) {
            J jN = interfaceC3385x.N(classId.f32385a);
            d dVar = classId.f32386b.f32390a;
            dVar.getClass();
            List<f> listE = d.e(dVar);
            interfaceC3366dF = ((Zd.a) jN.s()).f((f) CollectionsKt.I(listE), NoLookupLocation.FROM_DESERIALIZATION);
            if (interfaceC3366dF == null) {
                return null;
            }
            for (f fVar : listE.subList(1, listE.size())) {
                if (!(interfaceC3366dF instanceof InterfaceC3364b)) {
                    return null;
                }
                InterfaceC3366d interfaceC3366dF2 = ((InterfaceC3364b) interfaceC3366dF).y0().f(fVar, NoLookupLocation.FROM_DESERIALIZATION);
                interfaceC3366dF = interfaceC3366dF2 instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF2 : null;
                if (interfaceC3366dF == null) {
                    return null;
                }
            }
        } else {
            J jN2 = interfaceC3385xA.N(classId.f32385a);
            c cVar = classId.f32386b;
            d dVar2 = cVar.f32390a;
            dVar2.getClass();
            List<f> listE2 = d.e(dVar2);
            InterfaceC3366d interfaceC3366dF3 = ((Zd.a) jN2.s()).f((f) CollectionsKt.I(listE2), NoLookupLocation.FROM_DESERIALIZATION);
            if (interfaceC3366dF3 == null) {
                interfaceC3366dF3 = null;
                break;
            }
            for (f fVar2 : listE2.subList(1, listE2.size())) {
                if (interfaceC3366dF3 instanceof InterfaceC3364b) {
                    InterfaceC3366d interfaceC3366dF4 = ((InterfaceC3364b) interfaceC3366dF3).y0().f(fVar2, NoLookupLocation.FROM_DESERIALIZATION);
                    interfaceC3366dF3 = interfaceC3366dF4 instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF4 : null;
                    if (interfaceC3366dF3 != null) {
                    }
                }
                interfaceC3366dF3 = null;
            }
            if (interfaceC3366dF3 != null) {
                return interfaceC3366dF3;
            }
            J jN3 = interfaceC3385x.N(classId.f32385a);
            d dVar3 = cVar.f32390a;
            dVar3.getClass();
            List<f> listE3 = d.e(dVar3);
            interfaceC3366dF = ((Zd.a) jN3.s()).f((f) CollectionsKt.I(listE3), NoLookupLocation.FROM_DESERIALIZATION);
            if (interfaceC3366dF == null) {
                return null;
            }
            for (f fVar3 : listE3.subList(1, listE3.size())) {
                if (!(interfaceC3366dF instanceof InterfaceC3364b)) {
                    return null;
                }
                InterfaceC3366d interfaceC3366dF5 = ((InterfaceC3364b) interfaceC3366dF).y0().f(fVar3, NoLookupLocation.FROM_DESERIALIZATION);
                interfaceC3366dF = interfaceC3366dF5 instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF5 : null;
                if (interfaceC3366dF == null) {
                    return null;
                }
            }
        }
        return interfaceC3366dF;
    }

    @NotNull
    public static final InterfaceC3364b c(@NotNull InterfaceC3385x interfaceC3385x, @NotNull b classId, @NotNull B notFoundClasses) {
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        InterfaceC3364b interfaceC3364bA = a(interfaceC3385x, classId);
        return interfaceC3364bA != null ? interfaceC3364bA : notFoundClasses.a(classId, t.m(t.k(p.d(classId, new B() { // from class: yd.q.a
            @Override // p174kotlin.jvm.internal.B, p174kotlin.reflect.l
            public final Object get(Object obj) {
                return ((b) obj).e();
            }
        }), C3378p.f38058a)));
    }
}
