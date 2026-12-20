package Ud;

import B8.h;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.C3065x;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends C3065x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f8405c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(z0 z0Var, boolean z10) {
        super(z0Var);
        this.f8405c = z10;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.C3065x, p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean b() {
        return this.f8405c;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.C3065x, p174kotlin.reflect.jvm.internal.impl.types.z0
    public final w0 e(P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        w0 w0VarE = super.e(key);
        if (w0VarE == null) {
            return null;
        }
        InterfaceC3366d interfaceC3366dQ = key.M0().q();
        return h.n(w0VarE, interfaceC3366dQ instanceof Y ? (Y) interfaceC3366dQ : null);
    }
}
