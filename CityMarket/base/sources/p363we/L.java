package p363we;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {387, 394, 397}, m = "collect$suspendImpl", v = 1)
public final class L<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f36962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC3326f f36963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N f36964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC3301r0 f36965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f36966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K<T> f36967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36968g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(K<T> k10, b<? super L> bVar) {
        super(bVar);
        this.f36967f = k10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36966e = obj;
        this.f36968g |= Integer.MIN_VALUE;
        return K.l(this.f36967f, null, this);
    }
}
