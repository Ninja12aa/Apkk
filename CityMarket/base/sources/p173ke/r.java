package p173ke;

import p014ae.g;
import p141ie.d;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.X;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f31138a = new r();

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zI;
        b bVarF;
        P returnType;
        boolean zI2;
        e Checks = (e) obj;
        s sVar = s.f31139a;
        Intrinsics.checkNotNullParameter(Checks, "$this$Checks");
        p394yd.P pF0 = Checks.f0();
        if (pF0 == null) {
            pF0 = Checks.l0();
        }
        boolean z10 = false;
        if (pF0 != null) {
            P returnType2 = Checks.getReturnType();
            if (returnType2 != null) {
                P type = pF0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                zI = d.i(returnType2, type);
            } else {
                zI = false;
            }
            if (zI) {
                z10 = true;
            } else {
                s.f31139a.getClass();
                g value = pF0.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (value instanceof p014ae.e) {
                    InterfaceC3364b interfaceC3364b = ((p014ae.e) value).f10812a;
                    if (interfaceC3364b.L() && (bVarF = Wd.e.f(interfaceC3364b)) != null) {
                        InterfaceC3366d interfaceC3366dB = C3379q.b(Wd.e.j(interfaceC3364b), bVarF);
                        X x10 = interfaceC3366dB instanceof X ? (X) interfaceC3366dB : null;
                        if (x10 == null || (returnType = Checks.getReturnType()) == null) {
                            zI2 = false;
                        } else {
                            zI2 = d.i(returnType, x10.W());
                        }
                    } else {
                        zI2 = false;
                    }
                } else {
                    zI2 = false;
                }
                if (zI2) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }
}
