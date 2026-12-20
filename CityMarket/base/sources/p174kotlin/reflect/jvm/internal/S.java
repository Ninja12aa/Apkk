package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p378xd.d;
import p378xd.e;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public class S implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.a f31353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f31354b;

    public S(W.a aVar, W w10) {
        this.f31353a = aVar;
        this.f31354b = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException {
        j<Object>[] jVarArr = W.a.f31375m;
        InterfaceC3364b interfaceC3364bA = this.f31353a.a();
        if (interfaceC3364bA.f() != ClassKind.OBJECT) {
            return null;
        }
        boolean z10 = interfaceC3364bA.z();
        W w10 = this.f31354b;
        Object obj = ((!z10 || e.a(d.f37418a, interfaceC3364bA)) ? w10.f31373d.getDeclaredField("INSTANCE") : w10.f31373d.getEnclosingClass().getDeclaredField(interfaceC3364bA.getName().c())).get(null);
        Intrinsics.d(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
        return obj;
    }
}
