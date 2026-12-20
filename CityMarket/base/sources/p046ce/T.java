package p046ce;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;

/* JADX INFO: loaded from: classes3.dex */
public class T implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f16763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProtoBuf$Type f16764b;

    public T(W w10, ProtoBuf$Type protoBuf$Type) {
        this.f16763a = w10;
        this.f16764b = protoBuf$Type;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C1516o c1516o = this.f16763a.f16767a;
        return c1516o.f16823a.f16806e.g(this.f16764b, c1516o.f16824b);
    }
}
