package p363we;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p379xe.s;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {475, 479}, m = "onSubscription", v = 1)
public final class Y extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f37009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z<Object> f37011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z<Object> z10, b<? super Y> bVar) {
        super(bVar);
        this.f37011c = z10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37010b = obj;
        this.f37012d |= Integer.MIN_VALUE;
        return this.f37011c.a(this);
    }
}
