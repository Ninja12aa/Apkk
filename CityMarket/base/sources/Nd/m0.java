package Nd;

import Jd.C0858j;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import p174kotlin.reflect.jvm.internal.impl.load.java.C3007c;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends AbstractC0928d<p409zd.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final p409zd.a f5225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Id.k f5227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AnnotationQualifierApplicabilityType f5228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5229e;

    public m0(@Nullable p409zd.a aVar, boolean z10, @NotNull Id.k containerContext, @NotNull AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z11) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(containerApplicabilityType, "containerApplicabilityType");
        this.f5225a = aVar;
        this.f5226b = z10;
        this.f5227c = containerContext;
        this.f5228d = containerApplicabilityType;
        this.f5229e = z11;
    }

    public /* synthetic */ m0(p409zd.a aVar, boolean z10, Id.k kVar, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, z10, kVar, annotationQualifierApplicabilityType, (i10 & 16) != 0 ? false : z11);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:22:0x005d->B:34:?, LOOP_END, SYNTHETIC] */
    @Override // Nd.AbstractC0928d
    public final boolean b(p409zd.c cVar, p125he.e eVar) {
        C3007c c3007cC;
        p409zd.c cVarD;
        boolean z10;
        ArrayList arrayListA;
        Iterator it;
        p409zd.c annotation = cVar;
        Intrinsics.checkNotNullParameter(annotation, "<this>");
        if (!(annotation instanceof p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) || !((p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) annotation).b()) {
            boolean z11 = annotation instanceof C0858j;
            Id.k kVar = this.f5227c;
            if (!z11) {
                if (eVar != null) {
                    c3007cC = c();
                    c3007cC.getClass();
                    Intrinsics.checkNotNullParameter(annotation, "annotation");
                    cVarD = c3007cC.d(annotation, xd.p.a.f37513u);
                    z10 = false;
                    if (cVarD != null) {
                        arrayListA = c3007cC.a(cVarD, false);
                        if (!arrayListA.isEmpty()) {
                            it = arrayListA.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.a((String) it.next(), "TYPE")) {
                                    z10 = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (z10) {
                        kVar.f3236a.f3221t.getClass();
                    }
                }
                return false;
            }
            kVar.f3236a.f3221t.getClass();
            if (!((C0858j) annotation).f3996h) {
                if (this.f5228d != AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
                    if (eVar != null && p378xd.j.G((p174kotlin.reflect.jvm.internal.impl.types.P) eVar)) {
                        c3007cC = c();
                        c3007cC.getClass();
                        Intrinsics.checkNotNullParameter(annotation, "annotation");
                        cVarD = c3007cC.d(annotation, xd.p.a.f37513u);
                        z10 = false;
                        if (cVarD != null) {
                            arrayListA = c3007cC.a(cVarD, false);
                            if (!arrayListA.isEmpty()) {
                                it = arrayListA.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.a((String) it.next(), "TYPE")) {
                                        z10 = true;
                                        break;
                                    }
                                }
                            }
                        }
                        if (z10) {
                            kVar.f3236a.f3221t.getClass();
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // Nd.AbstractC0928d
    @NotNull
    public final p409zd.g d(@NotNull p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return ((p174kotlin.reflect.jvm.internal.impl.types.P) eVar).getAnnotations();
    }

    @Override // Nd.AbstractC0928d
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.load.java.B f() {
        return this.f5227c.f3238c.getValue();
    }

    @Override // Nd.AbstractC0928d
    public final p174kotlin.reflect.jvm.internal.impl.types.P g(p125he.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return p174kotlin.reflect.jvm.internal.impl.types.A.b((p174kotlin.reflect.jvm.internal.impl.types.P) eVar);
    }

    @Override // Nd.AbstractC0928d
    public final boolean i() {
        return this.f5229e;
    }

    @Override // Nd.AbstractC0928d
    public final p174kotlin.reflect.jvm.internal.impl.types.checker.t j() {
        return p174kotlin.reflect.jvm.internal.impl.types.checker.t.f32781a;
    }

    @Override // Nd.AbstractC0928d
    public final boolean k(@NotNull p125he.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        return kVar instanceof Jd.f0;
    }

    @Override // Nd.AbstractC0928d
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C3007c c() {
        return this.f5227c.f3236a.f3218q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.d n(@NotNull p125he.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = (p174kotlin.reflect.jvm.internal.impl.types.P) fVar;
        if (p10 == null) {
            D0.a(30);
            throw null;
        }
        p093fe.g gVar = D0.f32689a;
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
        if (interfaceC3364b != null) {
            return Td.i.g(interfaceC3364b);
        }
        return null;
    }
}
