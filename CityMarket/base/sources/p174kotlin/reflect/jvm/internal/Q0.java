package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import java.lang.reflect.Type;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class Q0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0 f31349a;

    public Q0(S0 s10) {
        this.f31349a = s10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = S0.f31355e;
        Type typeH = this.f31349a.h();
        Intrinsics.c(typeH);
        return C0610f.c(typeH);
    }
}
