package p376xb;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BroadcastCompletion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class d extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f37413a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(0);
        this.f37413a = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = a.f37401f;
        this.f37413a.a("completed");
        return Unit.f31176a;
    }
}
