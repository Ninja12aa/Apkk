package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.name.b;

/* JADX INFO: loaded from: classes3.dex */
public class O implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f31343a;

    public O(W w10) {
        this.f31343a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W w10 = this.f31343a;
        if (w10.f31373d.isAnonymousClass()) {
            return null;
        }
        b bVarH = w10.H();
        if (bVarH.f32387c) {
            return null;
        }
        return bVarH.a().f32390a.f32394a;
    }
}
