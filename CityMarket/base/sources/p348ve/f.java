package p348ve;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class f extends C2986p implements Function2<Long, m<Object>, m<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f36740a = new f();

    public f() {
        super(2, g.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final m<Object> invoke(Long l9, m<Object> mVar) {
        long jLongValue = l9.longValue();
        m<Object> mVar2 = mVar;
        m<Object> mVar3 = g.f36741a;
        c<Object> cVar = mVar2.f36768e;
        Intrinsics.c(cVar);
        return new m<>(jLongValue, mVar2, cVar, 0);
    }
}
