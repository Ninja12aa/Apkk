package p078ee;

import p046ce.W;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2980a;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s extends C2980a implements Function1<ProtoBuf$Type, Y> {
    public s(Object obj) {
        super(1, obj, W.class, "simpleType", "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Y invoke(ProtoBuf$Type protoBuf$Type) {
        ProtoBuf$Type p10 = protoBuf$Type;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return ((W) this.f31238a).d(p10, true);
    }
}
