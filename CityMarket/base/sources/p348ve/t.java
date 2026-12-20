package p348ve;

import kotlin.Result;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p316te.InterfaceC3285j;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class t implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3285j<Unit> f36779a;

    /* JADX WARN: Multi-variable type inference failed */
    public t(InterfaceC3285j<? super Unit> interfaceC3285j) {
        this.f36779a = interfaceC3285j;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th) {
        Result.a aVar = Result.f10350b;
        Unit unit = Unit.f31176a;
        this.f36779a.resumeWith(unit);
        return unit;
    }
}
