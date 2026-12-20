package p046ce;

import Qd.f;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;

/* JADX INFO: loaded from: classes3.dex */
public class U implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f16765a;

    public U(W w10) {
        this.f16765a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProtoBuf$Type it = (ProtoBuf$Type) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return f.a(it, this.f16765a.f16767a.f16826d);
    }
}
