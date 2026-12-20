package p046ce;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.C3379q;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3385x;
import p394yd.X;

/* JADX INFO: loaded from: classes3.dex */
public class S implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f16762a;

    public S(W w10) {
        this.f16762a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C1516o c1516o = this.f16762a.f16767a;
        b classId = K.a(c1516o.f16824b, iIntValue);
        if (classId.f32387c) {
            return null;
        }
        InterfaceC3385x interfaceC3385x = c1516o.f16823a.f16803b;
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC3366d interfaceC3366dB = C3379q.b(interfaceC3385x, classId);
        if (interfaceC3366dB instanceof X) {
            return (X) interfaceC3366dB;
        }
        return null;
    }
}
