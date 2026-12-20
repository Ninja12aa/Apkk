package p174kotlin.reflect.jvm.internal;

import Dd.f;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.text.n;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3084r0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3090u0.a f32896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3090u0 f32897b;

    public C3084r0(C3090u0.a aVar, C3090u0 c3090u0) {
        this.f32896a = aVar;
        this.f32897b = c3090u0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        KotlinClassHeader kotlinClassHeader;
        j<Object>[] jVarArr = C3090u0.a.f32907g;
        C3090u0.a aVar = this.f32896a;
        aVar.getClass();
        j<Object> jVar = C3090u0.a.f32907g[0];
        f fVar = (f) aVar.f32908c.invoke();
        String str = (fVar == null || (kotlinClassHeader = fVar.f1305b) == null || kotlinClassHeader.f31749a != KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) ? null : kotlinClassHeader.f31754f;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.f32897b.f32905d.getClassLoader().loadClass(n.n(str, '/', '.'));
    }
}
