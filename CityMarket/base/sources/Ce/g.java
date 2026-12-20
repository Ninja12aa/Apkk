package Ce;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class g extends C2986p implements Function2<Long, k, k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f1095a = new g();

    public g() {
        super(2, j.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final k invoke(Long l9, k kVar) {
        int i10 = j.f1104a;
        return new k(l9.longValue(), kVar, 0);
    }
}
