package Ae;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p316te.C;
import p395ye.u;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0017J\u001c\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016J\u001a\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/scheduling/UnlimitedIoScheduler;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "dispatchYield", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dispatch", "limitedParallelism", "parallelism", "", Constants.NAME, "", "toString", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final j f200c = new j();

    private j() {
    }

    @Override // p316te.C
    public final void U0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        b.f188d.f190c.b(runnable, true, false);
    }

    @Override // p316te.C
    public final void V0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        b.f188d.f190c.b(runnable, true, true);
    }

    @Override // p316te.C
    @NotNull
    public final C Z0(int i10, @Nullable String str) {
        B8.h.m(i10);
        if (i10 >= i.f197d) {
            return str != null ? new u(this, str) : this;
        }
        return super.Z0(i10, str);
    }

    @Override // p316te.C
    @NotNull
    /* JADX INFO: renamed from: toString */
    public final String getF38124e() {
        return "Dispatchers.IO";
    }
}
