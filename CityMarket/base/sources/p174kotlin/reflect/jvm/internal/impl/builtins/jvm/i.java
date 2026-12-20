package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3385x f31550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31551b;

    public i(InterfaceC3385x interfaceC3385x, boolean z10) {
        this.f31550a = interfaceC3385x;
        this.f31551b = z10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = JvmBuiltIns.f31498h;
        return new JvmBuiltIns.a(this.f31550a, this.f31551b);
    }
}
