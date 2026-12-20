package p046ce;

import p078ee.F;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;

/* JADX INFO: loaded from: classes3.dex */
public class C implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f16714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f16715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f16716c;

    public C(J j10, g gVar, F f10) {
        this.f16714a = j10;
        this.f16715b = gVar;
        this.f16716c = f10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        J j10 = this.f16714a;
        return j10.f16738a.f16823a.f16802a.g(new I(j10, this.f16715b, this.f16716c));
    }
}
