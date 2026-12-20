package Id;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3365c;

/* JADX INFO: loaded from: classes3.dex */
public class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3365c f3199b;

    public a(k kVar, InterfaceC3365c interfaceC3365c) {
        this.f3198a = kVar;
        this.f3199b = interfaceC3365c;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p409zd.g additionalAnnotations = this.f3199b.getAnnotations();
        k kVar = this.f3198a;
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return kVar.f3236a.f3218q.b(kVar.f3238c.getValue(), additionalAnnotations);
    }
}
