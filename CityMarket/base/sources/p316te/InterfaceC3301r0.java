package p316te;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: te.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3301r0 extends CoroutineContext.Element {

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    @NotNull
    public static final a f36340i3 = a.f36341a;

    /* JADX INFO: renamed from: te.r0$a */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/Job$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/Job;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements CoroutineContext.a<InterfaceC3301r0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f36341a = new a();

        private a() {
        }
    }

    boolean B0();

    @NotNull
    Z L(@NotNull Function1<? super Throwable, Unit> function1);

    boolean a();

    void b(@Nullable CancellationException cancellationException);

    @NotNull
    Be.a b0();

    boolean isCancelled();

    @Nullable
    Object n(@NotNull c cVar);

    @NotNull
    CancellationException o();

    @NotNull
    InterfaceC3297p o0(@NotNull C3311w0 c3311w0);

    @NotNull
    Z s0(boolean z10, boolean z11, @NotNull C3307u0 c3307u0);

    boolean start();
}
