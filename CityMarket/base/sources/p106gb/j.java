package p106gb;

import Ha.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LHa/d;", "it", "", "invoke", "(LHa/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class j extends Lambda implements Function1<d, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ka.d f27606a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Ka.d dVar) {
        super(1);
        this.f27606a = dVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(d dVar) {
        d it = dVar;
        Intrinsics.checkNotNullParameter(it, "it");
        it.j(this.f27606a);
        return Unit.f31176a;
    }
}
