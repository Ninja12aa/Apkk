package p378xd;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrimitiveType f37437a;

    public m(PrimitiveType primitiveType) {
        this.f37437a = primitiveType;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return PrimitiveType.arrayTypeFqName_delegate$lambda$1(this.f37437a);
    }
}
