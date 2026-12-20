package p046ce;

import Bd.Q;
import Qd.b;
import Qd.f;
import Wd.e;
import androidx.camera.camera2.pipe.internal.j;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p078ee.C2689a;
import p078ee.C2691c;
import p078ee.G;
import p078ee.K;
import p078ee.n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import p174kotlin.reflect.jvm.internal.impl.metadata.a;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.T;
import p394yd.Y;
import p409zd.g;

/* JADX INFO: compiled from: MemberDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1516o f16738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1507f f16739b;

    public J(@NotNull C1516o c10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f16738a = c10;
        C1514m c1514m = c10.f16823a;
        this.f16739b = new C1507f(c1514m.f16803b, c1514m.f16813l);
    }

    public final M a(InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g instanceof C) {
            c cVarD = ((C) interfaceC3369g).d();
            C1516o c1516o = this.f16738a;
            return new M.b(cVarD, c1516o.f16824b, c1516o.f16826d, c1516o.f16829g);
        }
        if (interfaceC3369g instanceof n) {
            return ((n) interfaceC3369g).f27077x;
        }
        return null;
    }

    public final g b(h.d dVar, int i10, AnnotatedCallableKind annotatedCallableKind) {
        if (b.f6378c.c(i10).booleanValue()) {
            return new K(this.f16738a.f16823a.f16802a, new D(this, dVar, annotatedCallableKind));
        }
        g.f38359k3.getClass();
        return g.a.f38361b;
    }

    public final g c(p174kotlin.reflect.jvm.internal.impl.metadata.g gVar, boolean z10) {
        if (b.f6378c.c(gVar.f32193d).booleanValue()) {
            return new K(this.f16738a.f16823a.f16802a, new E(this, z10, gVar));
        }
        g.f38359k3.getClass();
        return g.a.f38361b;
    }

    @NotNull
    public final C2691c d(@NotNull a proto, boolean z10) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        C1516o c1516o = this.f16738a;
        InterfaceC3369g interfaceC3369g = c1516o.f16825c;
        Intrinsics.d(interfaceC3369g, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3369g;
        int i10 = proto.f32095d;
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        C2691c c2691c = new C2691c(interfaceC3364b, null, b(proto, i10, annotatedCallableKind), z10, CallableMemberDescriptor.Kind.DECLARATION, proto, c1516o.f16824b, c1516o.f16826d, c1516o.f16827e, c1516o.f16829g, null, 1024, null);
        C1516o c1516oA = c1516o.a(c2691c, EmptyList.f31207a, c1516o.f16824b, c1516o.f16826d, c1516o.f16827e, c1516o.f16828f);
        List<k> list = proto.f32096e;
        Intrinsics.checkNotNullExpressionValue(list, "getValueParameterList(...)");
        c2691c.V0(c1516oA.f16831i.g(list, proto, annotatedCallableKind), O.a(N.f16753a, (ProtoBuf$Visibility) b.f6379d.c(proto.f32095d)));
        c2691c.S0(interfaceC3364b.u());
        c2691c.f816r = interfaceC3364b.L();
        c2691c.f821w = !b.f6390o.c(proto.f32095d).booleanValue();
        return c2691c;
    }

    @NotNull
    public final G e(@NotNull d proto) {
        int i10;
        g c2689a;
        Qd.h hVar;
        P pG;
        Intrinsics.checkNotNullParameter(proto, "proto");
        if ((proto.f32124c & 1) == 1) {
            i10 = proto.f32125d;
        } else {
            int i11 = proto.f32126e;
            i10 = ((i11 >> 8) << 6) + (i11 & 63);
        }
        int i12 = i10;
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        g gVarB = b(proto, i12, annotatedCallableKind);
        Intrinsics.checkNotNullParameter(proto, "<this>");
        boolean zR = proto.r();
        C1516o c1516o = this.f16738a;
        if (zR || (proto.f32124c & 64) == 64) {
            c2689a = new C2689a(c1516o.f16823a.f16802a, new F(this, proto, annotatedCallableKind));
        } else {
            g.f38359k3.getClass();
            c2689a = g.a.f38361b;
        }
        c cVarG = e.g(c1516o.f16825c);
        int i13 = proto.f32127f;
        Qd.c cVar = c1516o.f16824b;
        if (cVarG.a(K.b(cVar, i13)).equals(P.f16760a)) {
            Qd.h.f6409b.getClass();
            hVar = Qd.h.f6410c;
        } else {
            hVar = c1516o.f16827e;
        }
        g gVar = c2689a;
        G g10 = new G(c1516o.f16825c, null, gVarB, K.b(cVar, proto.f32127f), O.b(N.f16753a, (ProtoBuf$MemberKind) b.f6391p.c(i12)), proto, c1516o.f16824b, c1516o.f16826d, hVar, c1516o.f16829g, null, 1024, null);
        List<ProtoBuf$TypeParameter> list = proto.f32130i;
        Intrinsics.checkNotNullExpressionValue(list, "getTypeParameterList(...)");
        C1516o c1516oA = c1516o.a(g10, list, c1516o.f16824b, c1516o.f16826d, c1516o.f16827e, c1516o.f16828f);
        Qd.g typeTable = c1516o.f16826d;
        ProtoBuf$Type protoBuf$TypeB = f.b(proto, typeTable);
        W w10 = c1516oA.f16830h;
        Q qH = (protoBuf$TypeB == null || (pG = w10.g(protoBuf$TypeB)) == null) ? null : Td.h.h(g10, pG, gVar);
        InterfaceC3369g interfaceC3369g = c1516o.f16825c;
        InterfaceC3364b interfaceC3364b = interfaceC3369g instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369g : null;
        p394yd.P pJ0 = interfaceC3364b != null ? interfaceC3364b.J0() : null;
        Intrinsics.checkNotNullParameter(proto, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf$Type> list2 = proto.f32133l;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List<Integer> list3 = proto.f32134m;
            Intrinsics.checkNotNullExpressionValue(list3, "getContextReceiverTypeIdList(...)");
            List<Integer> list4 = list3;
            ArrayList arrayList = new ArrayList(q.m(list4, 10));
            for (Integer num : list4) {
                Intrinsics.c(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
            list2 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                p.l();
                throw null;
            }
            P pG2 = w10.g((ProtoBuf$Type) obj);
            g.f38359k3.getClass();
            Q qB = Td.h.b(g10, pG2, null, g.a.f38361b, i14);
            if (qB != null) {
                arrayList2.add(qB);
            }
            i14 = i15;
        }
        List<Y> listB = w10.b();
        List<k> list5 = proto.f32136o;
        Intrinsics.checkNotNullExpressionValue(list5, "getValueParameterList(...)");
        List listG = c1516oA.f16831i.g(list5, proto, AnnotatedCallableKind.FUNCTION);
        P pG3 = w10.g(f.c(proto, typeTable));
        N n10 = N.f16753a;
        ProtoBuf$Modality protoBuf$Modality = (ProtoBuf$Modality) b.f6380e.c(i12);
        n10.getClass();
        g10.X0(qH, pJ0, arrayList2, listB, listG, pG3, N.a(protoBuf$Modality), O.a(n10, (ProtoBuf$Visibility) b.f6379d.c(i12)), I.f());
        g10.f811m = b.f6392q.c(i12).booleanValue();
        g10.f812n = b.f6393r.c(i12).booleanValue();
        g10.f813o = b.f6396u.c(i12).booleanValue();
        g10.f814p = b.f6394s.c(i12).booleanValue();
        g10.f815q = b.f6395t.c(i12).booleanValue();
        g10.f820v = b.f6397v.c(i12).booleanValue();
        g10.f816r = b.f6398w.c(i12).booleanValue();
        g10.f821w = !b.f6399x.c(i12).booleanValue();
        c1516o.f16823a.f16814m.a(proto, g10, typeTable, w10);
        return g10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @org.jetbrains.annotations.NotNull
    public final p078ee.F f(@org.jetbrains.annotations.NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g r34) {
        /*
            Method dump skipped, instruction units count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p046ce.J.f(kotlin.reflect.jvm.internal.impl.metadata.g):ee.F");
    }

    public final List g(List list, h.d dVar, AnnotatedCallableKind annotatedCallableKind) {
        g k10;
        C1516o c1516o = this.f16738a;
        InterfaceC3369g interfaceC3369g = c1516o.f16825c;
        Intrinsics.d(interfaceC3369g, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        p174kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.a) interfaceC3369g;
        InterfaceC3369g interfaceC3369gE = aVar.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        M mA = a(interfaceC3369gE);
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        int i10 = 0;
        for (Object obj : list2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            k kVar = (k) obj;
            int i12 = (kVar.f32357c & 1) == 1 ? kVar.f32358d : 0;
            if (mA == null || !b.f6378c.c(i12).booleanValue()) {
                g.f38359k3.getClass();
                k10 = g.a.f38361b;
            } else {
                k10 = new K(c1516o.f16823a.f16802a, new G(this, mA, dVar, annotatedCallableKind, i10, kVar));
            }
            p174kotlin.reflect.jvm.internal.impl.name.f fVarB = K.b(c1516o.f16824b, kVar.f32359e);
            Qd.g typeTable = c1516o.f16826d;
            ProtoBuf$Type protoBuf$TypeE = f.e(kVar, typeTable);
            W w10 = c1516o.f16830h;
            P pG = w10.g(protoBuf$TypeE);
            boolean zS = j.s(b.f6369H, i12, "get(...)");
            boolean zS2 = j.s(b.f6370I, i12, "get(...)");
            Boolean boolC = b.f6371J.c(i12);
            Intrinsics.checkNotNullExpressionValue(boolC, "get(...)");
            boolean zBooleanValue = boolC.booleanValue();
            Intrinsics.checkNotNullParameter(kVar, "<this>");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            int i13 = kVar.f32357c;
            ProtoBuf$Type protoBuf$TypeA = (i13 & 16) == 16 ? kVar.f32362h : (i13 & 32) == 32 ? typeTable.a(kVar.f32363i) : null;
            P pG2 = protoBuf$TypeA != null ? w10.g(protoBuf$TypeA) : null;
            T.a NO_SOURCE = T.f38018a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new Bd.Y(aVar, null, i10, k10, fVarB, pG, zS, zS2, zBooleanValue, pG2, NO_SOURCE));
            arrayList = arrayList2;
            i10 = i11;
        }
        return CollectionsKt.i0(arrayList);
    }
}
