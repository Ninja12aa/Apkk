package p078ee;

import p046ce.K;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: renamed from: ee.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2694f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f27050a;

    public C2694f(n nVar) {
        this.f27050a = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        n nVar = this.f27050a;
        ProtoBuf$Class protoBuf$Class = nVar.f27059f;
        if (!((protoBuf$Class.f31898c & 4) == 4)) {
            return null;
        }
        InterfaceC3366d interfaceC3366dF = nVar.K0().f(K.b(nVar.f27066m.f16824b, protoBuf$Class.f31901f), NoLookupLocation.FROM_DESERIALIZATION);
        if (interfaceC3366dF instanceof InterfaceC3364b) {
            return (InterfaceC3364b) interfaceC3366dF;
        }
        return null;
    }
}
