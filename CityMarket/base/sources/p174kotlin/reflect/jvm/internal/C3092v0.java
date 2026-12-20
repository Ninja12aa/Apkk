package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3092v0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KParameterImpl f32914a;

    public C3092v0(KParameterImpl kParameterImpl) {
        this.f32914a = kParameterImpl;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = KParameterImpl.f31330e;
        return f1.d(this.f32914a.a());
    }
}
