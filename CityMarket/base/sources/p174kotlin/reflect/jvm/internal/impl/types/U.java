package p174kotlin.reflect.jvm.internal.impl.types;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: loaded from: classes3.dex */
public class U implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f32736b;

    public U(g gVar, V v10) {
        this.f32735a = gVar;
        this.f32736b = v10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f32735a.a(this.f32736b.f32738c.invoke());
    }
}
