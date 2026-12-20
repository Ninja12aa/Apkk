package Id;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p409zd.g f3201b;

    public b(k kVar, p409zd.g gVar) {
        this.f3200a = kVar;
        this.f3201b = gVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        k kVar = this.f3200a;
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        p409zd.g additionalAnnotations = this.f3201b;
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return kVar.f3236a.f3218q.b(kVar.f3238c.getValue(), additionalAnnotations);
    }
}
