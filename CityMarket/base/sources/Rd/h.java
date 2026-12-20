package Rd;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;

/* JADX INFO: compiled from: JvmProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f6633a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.protobuf.f f6634b;

    static {
        p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar = new p174kotlin.reflect.jvm.internal.impl.protobuf.f();
        fVar.a(JvmProtoBuf.f32269a);
        fVar.a(JvmProtoBuf.f32270b);
        fVar.a(JvmProtoBuf.f32271c);
        fVar.a(JvmProtoBuf.f32272d);
        fVar.a(JvmProtoBuf.f32273e);
        fVar.a(JvmProtoBuf.f32274f);
        fVar.a(JvmProtoBuf.f32275g);
        fVar.a(JvmProtoBuf.f32276h);
        fVar.a(JvmProtoBuf.f32277i);
        fVar.a(JvmProtoBuf.f32278j);
        fVar.a(JvmProtoBuf.f32279k);
        fVar.a(JvmProtoBuf.f32280l);
        fVar.a(JvmProtoBuf.f32281m);
        fVar.a(JvmProtoBuf.f32282n);
        Intrinsics.checkNotNullExpressionValue(fVar, "apply(...)");
        f6634b = fVar;
    }

    private h() {
    }

    @Nullable
    public static d.b a(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.a proto, @NotNull Qd.c nameResolver, @NotNull Qd.g typeTable) {
        String strN;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        kotlin.reflect.jvm.internal.impl.protobuf.h.f<p174kotlin.reflect.jvm.internal.impl.metadata.a, JvmProtoBuf.c> constructorSignature = JvmProtoBuf.f32269a;
        Intrinsics.checkNotNullExpressionValue(constructorSignature, "constructorSignature");
        JvmProtoBuf.c cVar = (JvmProtoBuf.c) Qd.e.a(proto, constructorSignature);
        String string = (cVar == null || (cVar.f32329b & 1) != 1) ? "<init>" : nameResolver.getString(cVar.f32330c);
        if (cVar == null || (cVar.f32329b & 2) != 2) {
            List<k> list = proto.f32096e;
            Intrinsics.checkNotNullExpressionValue(list, "getValueParameterList(...)");
            List<k> list2 = list;
            ArrayList arrayList = new ArrayList(q.m(list2, 10));
            for (k kVar : list2) {
                Intrinsics.c(kVar);
                ProtoBuf$Type protoBuf$TypeE = Qd.f.e(kVar, typeTable);
                f6633a.getClass();
                String strE = e(protoBuf$TypeE, nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strN = CollectionsKt.N(arrayList, "", "(", ")V", 0, null, 56);
        } else {
            strN = nameResolver.getString(cVar.f32331d);
        }
        return new d.b(string, strN);
    }

    @Nullable
    public static d.a b(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g proto, @NotNull Qd.c nameResolver, @NotNull Qd.g typeTable, boolean z10) {
        String strE;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        kotlin.reflect.jvm.internal.impl.protobuf.h.f<p174kotlin.reflect.jvm.internal.impl.metadata.g, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32272d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) Qd.e.a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        JvmProtoBuf.b bVar = (dVar.f32340b & 1) == 1 ? dVar.f32341c : null;
        if (bVar == null && z10) {
            return null;
        }
        int i10 = (bVar == null || (bVar.f32318b & 1) != 1) ? proto.f32195f : bVar.f32319c;
        if (bVar == null || (bVar.f32318b & 2) != 2) {
            strE = e(Qd.f.d(proto, typeTable), nameResolver);
            if (strE == null) {
                return null;
            }
        } else {
            strE = nameResolver.getString(bVar.f32320d);
        }
        return new d.a(nameResolver.getString(i10), strE);
    }

    @Nullable
    public static d.b c(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.d proto, @NotNull Qd.c nameResolver, @NotNull Qd.g typeTable) {
        String strH;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        kotlin.reflect.jvm.internal.impl.protobuf.h.f<p174kotlin.reflect.jvm.internal.impl.metadata.d, JvmProtoBuf.c> methodSignature = JvmProtoBuf.f32270b;
        Intrinsics.checkNotNullExpressionValue(methodSignature, "methodSignature");
        JvmProtoBuf.c cVar = (JvmProtoBuf.c) Qd.e.a(proto, methodSignature);
        int i10 = (cVar == null || (cVar.f32329b & 1) != 1) ? proto.f32127f : cVar.f32330c;
        if (cVar == null || (cVar.f32329b & 2) != 2) {
            List listH = p.h(Qd.f.b(proto, typeTable));
            List<k> list = proto.f32136o;
            Intrinsics.checkNotNullExpressionValue(list, "getValueParameterList(...)");
            List<k> list2 = list;
            ArrayList arrayList = new ArrayList(q.m(list2, 10));
            for (k kVar : list2) {
                Intrinsics.c(kVar);
                arrayList.add(Qd.f.e(kVar, typeTable));
            }
            ArrayList<ProtoBuf$Type> arrayListV = CollectionsKt.V(arrayList, listH);
            ArrayList arrayList2 = new ArrayList(q.m(arrayListV, 10));
            for (ProtoBuf$Type protoBuf$Type : arrayListV) {
                f6633a.getClass();
                String strE = e(protoBuf$Type, nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(Qd.f.c(proto, typeTable), nameResolver);
            if (strE2 == null) {
                return null;
            }
            strH = p246p8.a.h(CollectionsKt.N(arrayList2, "", "(", ")", 0, null, 56), strE2, new StringBuilder());
        } else {
            strH = nameResolver.getString(cVar.f32331d);
        }
        return new d.b(nameResolver.getString(i10), strH);
    }

    public static final boolean d(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        c.f6619a.getClass();
        Qd.b.C0101b c0101b = c.f6620b;
        Object objL = proto.l(JvmProtoBuf.f32273e);
        Intrinsics.checkNotNullExpressionValue(objL, "getExtension(...)");
        Boolean boolC = c0101b.c(((Number) objL).intValue());
        Intrinsics.checkNotNullExpressionValue(boolC, "get(...)");
        return boolC.booleanValue();
    }

    public static String e(ProtoBuf$Type protoBuf$Type, Qd.c cVar) {
        if (protoBuf$Type.r()) {
            return b.b(cVar.a(protoBuf$Type.f32013i));
        }
        return null;
    }

    @NotNull
    public static final Pair<f, ProtoBuf$Class> f(@NotNull String[] data, @NotNull String[] strings) throws j {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bytes = a.a(data);
        Intrinsics.checkNotNullExpressionValue(bytes, "decodeBytes(...)");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        f6633a.getClass();
        f fVarG = g(byteArrayInputStream, strings);
        p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar = f6634b;
        ProtoBuf$Class.a aVar = ProtoBuf$Class.f31887K;
        aVar.getClass();
        p174kotlin.reflect.jvm.internal.impl.protobuf.d dVarC = p174kotlin.reflect.jvm.internal.impl.protobuf.d.c(byteArrayInputStream);
        p174kotlin.reflect.jvm.internal.impl.protobuf.p pVar = (p174kotlin.reflect.jvm.internal.impl.protobuf.p) aVar.a(dVarC, fVar);
        try {
            dVarC.a(0);
            p174kotlin.reflect.jvm.internal.impl.protobuf.b.b(pVar);
            return new Pair<>(fVarG, (ProtoBuf$Class) pVar);
        } catch (j e10) {
            e10.f32485a = pVar;
            throw e10;
        }
    }

    public static f g(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        JvmProtoBuf.StringTableTypes stringTableTypes = (JvmProtoBuf.StringTableTypes) JvmProtoBuf.StringTableTypes.f32284h.c(byteArrayInputStream, f6634b);
        Intrinsics.checkNotNullExpressionValue(stringTableTypes, "parseDelimitedFrom(...)");
        return new f(stringTableTypes, strArr);
    }

    @NotNull
    public static final Pair<f, p174kotlin.reflect.jvm.internal.impl.metadata.e> h(@NotNull String[] data, @NotNull String[] strings) throws j {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bytes = a.a(data);
        Intrinsics.checkNotNullExpressionValue(bytes, "decodeBytes(...)");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        f6633a.getClass();
        f fVarG = g(byteArrayInputStream, strings);
        p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar = f6634b;
        kotlin.reflect.jvm.internal.impl.metadata.e.a aVar = p174kotlin.reflect.jvm.internal.impl.metadata.e.f32158l;
        aVar.getClass();
        p174kotlin.reflect.jvm.internal.impl.protobuf.d dVarC = p174kotlin.reflect.jvm.internal.impl.protobuf.d.c(byteArrayInputStream);
        p174kotlin.reflect.jvm.internal.impl.protobuf.p pVar = (p174kotlin.reflect.jvm.internal.impl.protobuf.p) aVar.a(dVarC, fVar);
        try {
            dVarC.a(0);
            p174kotlin.reflect.jvm.internal.impl.protobuf.b.b(pVar);
            return new Pair<>(fVarG, (p174kotlin.reflect.jvm.internal.impl.metadata.e) pVar);
        } catch (j e10) {
            e10.f32485a = pVar;
            throw e10;
        }
    }
}
