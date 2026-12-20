package Bd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p394yd.InterfaceC3366d;

/* JADX INFO: renamed from: Bd.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0538f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0540h f746a;

    public C0538f(AbstractC0540h abstractC0540h) {
        this.f746a = abstractC0540h;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        F0 f10 = (F0) obj;
        p174kotlin.reflect.j<Object>[] jVarArr = AbstractC0540h.f748i;
        Intrinsics.c(f10);
        if (p174kotlin.reflect.jvm.internal.impl.types.A.d(f10)) {
            z10 = false;
        } else {
            InterfaceC3366d interfaceC3366dQ = f10.M0().q();
            if (!(interfaceC3366dQ instanceof p394yd.Y) || Intrinsics.a(((p394yd.Y) interfaceC3366dQ).e(), this.f746a)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
