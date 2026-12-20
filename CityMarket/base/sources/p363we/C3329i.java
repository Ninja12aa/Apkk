package p363we;

import B8.h;
import io.flutter.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p348ve.j;
import p348ve.y;

/* JADX INFO: renamed from: we.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, Build.API_LEVELS.API_33}, m = "emitAllImpl$FlowKt__ChannelsKt", v = 1)
public final class C3329i<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC3326f f37038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f37039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f37040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f37042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37043f;

    public C3329i(b<? super C3329i> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37042e = obj;
        this.f37043f |= Integer.MIN_VALUE;
        return h.o(null, null, false, this);
    }
}
