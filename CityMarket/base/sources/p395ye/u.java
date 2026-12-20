package p395ye;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p316te.C;
import p316te.C3289l;
import p316te.L;
import p316te.O;
import p316te.T0;
import p316te.Z;

/* JADX INFO: compiled from: NamedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J!\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010H\u0016¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010H\u0017¢\u0006\u0002\u0010\u0011J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0097A¢\u0006\u0002\u0010\u0017J*\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00162\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0002\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001eH\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lkotlinx/coroutines/internal/NamedDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "dispatcher", Constants.NAME, "", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/String;)V", "isDispatchNeeded", "", "context", "Lkotlin/coroutines/CoroutineContext;", "dispatch", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "dispatchYield", "toString", "delay", CrashHianalyticsData.TIME, "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class u extends C implements O {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O f38122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C f38123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f38124e;

    /* JADX WARN: Multi-variable type inference failed */
    public u(@NotNull C c10, @NotNull String str) {
        O o10 = c10 instanceof O ? (O) c10 : null;
        this.f38122c = o10 == null ? L.f36259a : o10;
        this.f38123d = c10;
        this.f38124e = str;
    }

    @Override // p316te.O
    public final void P0(long j10, @NotNull C3289l c3289l) {
        this.f38122c.P0(j10, c3289l);
    }

    @Override // p316te.C
    public final void U0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        this.f38123d.U0(coroutineContext, runnable);
    }

    @Override // p316te.C
    public final void V0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        this.f38123d.V0(coroutineContext, runnable);
    }

    @Override // p316te.C
    public final boolean Y0(@NotNull CoroutineContext coroutineContext) {
        return this.f38123d.Y0(coroutineContext);
    }

    @Override // p316te.C
    @NotNull
    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getF38124e() {
        return this.f38124e;
    }

    @Override // p316te.O
    @NotNull
    public final Z w(long j10, @NotNull T0 t10, @NotNull CoroutineContext coroutineContext) {
        return this.f38122c.w(j10, t10, coroutineContext);
    }
}
