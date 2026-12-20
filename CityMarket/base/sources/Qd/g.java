package Qd;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: TypeTable.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<ProtoBuf$Type> f6408a;

    public g(@NotNull j typeTable) {
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf$Type> list = typeTable.f32262c;
        if ((typeTable.f32261b & 1) == 1) {
            int i10 = typeTable.f32263d;
            Intrinsics.checkNotNullExpressionValue(list, "getTypeList(...)");
            List<ProtoBuf$Type> list2 = list;
            ArrayList arrayList = new ArrayList(q.m(list2, 10));
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p.l();
                    throw null;
                }
                ProtoBuf$Type protoBuf$TypeP = (ProtoBuf$Type) obj;
                if (i11 >= i10) {
                    protoBuf$TypeP.getClass();
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$TypeP);
                    bVarT.f32037d |= 2;
                    bVarT.f32039f = true;
                    protoBuf$TypeP = bVarT.p();
                    if (!protoBuf$TypeP.a()) {
                        throw new v(protoBuf$TypeP);
                    }
                }
                arrayList.add(protoBuf$TypeP);
                i11 = i12;
            }
            list = arrayList;
        }
        Intrinsics.checkNotNullExpressionValue(list, "run(...)");
        this.f6408a = list;
    }

    @NotNull
    public final ProtoBuf$Type a(int i10) {
        return this.f6408a.get(i10);
    }
}
