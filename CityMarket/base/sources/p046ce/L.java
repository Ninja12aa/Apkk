package p046ce;

import Qd.a;
import Qd.c;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.f;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.T;

/* JADX INFO: compiled from: ProtoBasedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements InterfaceC1510i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f16740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f16741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function1<b, T> f16742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f16743d;

    /* JADX WARN: Multi-variable type inference failed */
    public L(@NotNull f proto, @NotNull c nameResolver, @NotNull a metadataVersion, @NotNull Function1<? super b, ? extends T> classSource) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(classSource, "classSource");
        this.f16740a = nameResolver;
        this.f16741b = metadataVersion;
        this.f16742c = classSource;
        List<ProtoBuf$Class> list = proto.f32181g;
        Intrinsics.checkNotNullExpressionValue(list, "getClass_List(...)");
        List<ProtoBuf$Class> list2 = list;
        int iC = H.c(q.m(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj : list2) {
            linkedHashMap.put(K.a(this.f16740a, ((ProtoBuf$Class) obj).f31900e), obj);
        }
        this.f16743d = linkedHashMap;
    }

    @Override // p046ce.InterfaceC1510i
    @Nullable
    public final C1509h a(@NotNull b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        ProtoBuf$Class protoBuf$Class = (ProtoBuf$Class) this.f16743d.get(classId);
        if (protoBuf$Class == null) {
            return null;
        }
        return new C1509h(this.f16740a, protoBuf$Class, this.f16741b, this.f16742c.invoke(classId));
    }
}
