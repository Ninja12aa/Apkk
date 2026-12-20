package p046ce;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;

/* JADX INFO: loaded from: classes3.dex */
public class V implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f16766a = new V();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProtoBuf$Type it = (ProtoBuf$Type) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.f32008d.size());
    }
}
