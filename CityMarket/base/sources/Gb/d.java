package Gb;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SessionService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFb/a;", "it", "", "invoke", "(LFb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class d extends Lambda implements Function1<Fb.a, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f2463a = new d();

    public d() {
        super(1);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(Fb.a aVar) {
        Fb.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        it.v();
        return Unit.f31176a;
    }
}
