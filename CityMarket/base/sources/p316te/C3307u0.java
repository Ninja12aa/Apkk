package p316te;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;

/* JADX INFO: renamed from: te.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class C3307u0 extends C2986p implements Function1<Throwable, Unit> {
    public C3307u0(Object obj) {
        super(1, obj, AbstractC3309v0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th) {
        ((AbstractC3309v0) this.receiver).k(th);
        return Unit.f31176a;
    }
}
