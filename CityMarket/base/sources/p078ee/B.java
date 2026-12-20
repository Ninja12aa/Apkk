package p078ee;

import Qd.b;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p046ce.C1516o;
import p046ce.J;
import p046ce.K;
import p046ce.N;
import p046ce.O;
import p046ce.W;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import p174kotlin.reflect.jvm.internal.impl.metadata.i;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.AbstractC3374l;
import p394yd.Y;
import p409zd.g;

/* JADX INFO: loaded from: classes3.dex */
public class B implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y.b f27010a;

    public B(y.b bVar) {
        this.f27010a = bVar;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Map] */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C1516o c1516o;
        ProtoBuf$Type protoBuf$TypeA;
        ProtoBuf$Type protoBuf$TypeA2;
        f it = (f) obj;
        j<Object>[] jVarArr = y.b.f27103j;
        Intrinsics.checkNotNullParameter(it, "it");
        y.b bVar = this.f27010a;
        byte[] bArr = (byte[]) bVar.f27106c.get(it);
        H h10 = null;
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            y yVar = bVar.f27112i;
            i proto = (i) i.f32234p.c(byteArrayInputStream, yVar.f27099b.f16823a.f16817p);
            if (proto != null) {
                J j10 = yVar.f27099b.f16831i;
                j10.getClass();
                Intrinsics.checkNotNullParameter(proto, "proto");
                g.a aVar = g.f38359k3;
                List<ProtoBuf$Annotation> list = proto.f32244k;
                Intrinsics.checkNotNullExpressionValue(list, "getAnnotationList(...)");
                List<ProtoBuf$Annotation> list2 = list;
                ArrayList arrayList = new ArrayList(q.m(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    c1516o = j10.f16738a;
                    if (!zHasNext) {
                        break;
                    }
                    ProtoBuf$Annotation protoBuf$Annotation = (ProtoBuf$Annotation) it2.next();
                    Intrinsics.c(protoBuf$Annotation);
                    arrayList.add(j10.f16739b.a(protoBuf$Annotation, c1516o.f16824b));
                }
                aVar.getClass();
                g gVarA = g.a.a(arrayList);
                AbstractC3374l abstractC3374lA = O.a(N.f16753a, (ProtoBuf$Visibility) b.f6379d.c(proto.f32237d));
                h10 = new H(c1516o.f16823a.f16802a, c1516o.f16825c, gVarA, K.b(c1516o.f16824b, proto.f32238e), abstractC3374lA, proto, c1516o.f16824b, c1516o.f16826d, c1516o.f16827e, c1516o.f16829g);
                List<ProtoBuf$TypeParameter> list3 = proto.f32239f;
                Intrinsics.checkNotNullExpressionValue(list3, "getTypeParameterList(...)");
                W w10 = c1516o.a(h10, list3, c1516o.f16824b, c1516o.f16826d, c1516o.f16827e, c1516o.f16828f).f16830h;
                List<Y> listB = w10.b();
                Intrinsics.checkNotNullParameter(proto, "<this>");
                Qd.g typeTable = c1516o.f16826d;
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                int i10 = proto.f32236c;
                if ((i10 & 4) == 4) {
                    protoBuf$TypeA = proto.f32240g;
                    Intrinsics.checkNotNullExpressionValue(protoBuf$TypeA, "getUnderlyingType(...)");
                } else {
                    if ((i10 & 8) != 8) {
                        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                    }
                    protoBuf$TypeA = typeTable.a(proto.f32241h);
                }
                p174kotlin.reflect.jvm.internal.impl.types.Y yD = w10.d(protoBuf$TypeA, false);
                Intrinsics.checkNotNullParameter(proto, "<this>");
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                int i11 = proto.f32236c;
                if ((i11 & 16) == 16) {
                    protoBuf$TypeA2 = proto.f32242i;
                    Intrinsics.checkNotNullExpressionValue(protoBuf$TypeA2, "getExpandedType(...)");
                } else {
                    if ((i11 & 32) != 32) {
                        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                    }
                    protoBuf$TypeA2 = typeTable.a(proto.f32243j);
                }
                h10.K0(listB, yD, w10.d(protoBuf$TypeA2, false));
            }
        }
        return h10;
    }
}
