package p332ue;

import Ae.a;
import Ce.c;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.camera2.pipe.internal.j;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.b;
import p316te.C0;
import p316te.C3289l;
import p316te.F0;
import p316te.J;
import p316te.T0;
import p316te.X;
import p316te.Z;
import p395ye.s;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0016J\u001e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0096\u0002J\b\u0010#\u001a\u00020$H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lkotlinx/coroutines/android/HandlerContext;", "Lkotlinx/coroutines/android/HandlerDispatcher;", "Lkotlinx/coroutines/Delay;", "handler", "Landroid/os/Handler;", Constants.NAME, "", "invokeImmediately", "", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "immediate", "getImmediate", "()Lkotlinx/coroutines/android/HandlerContext;", "isDispatchNeeded", "context", "Lkotlin/coroutines/CoroutineContext;", "dispatch", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "scheduleResumeAfterDelay", "timeMillis", "", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "cancelOnRejection", "toString", "equals", "other", "", "hashCode", "", "kotlinx-coroutines-android"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f36577g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f36578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f36579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d f36581f;

    public d(@NotNull Handler handler, @Nullable String str) {
        this(handler, str, false);
    }

    public /* synthetic */ d(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    private d(Handler handler, String str, boolean z10) {
        super(null);
        this.f36578c = handler;
        this.f36579d = str;
        this.f36580e = z10;
        this.f36581f = z10 ? this : new d(handler, str, true);
    }

    @Override // p316te.O
    public final void P0(long j10, @NotNull C3289l c3289l) {
        RunnableC2457z runnableC2457z = new RunnableC2457z(14, c3289l, this);
        if (this.f36578c.postDelayed(runnableC2457z, b.b(j10, 4611686018427387903L))) {
            c3289l.w(new c(6, this, runnableC2457z));
        } else {
            e1(c3289l.f36328e, runnableC2457z);
        }
    }

    @Override // p316te.C
    public final void U0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        if (this.f36578c.post(runnable)) {
            return;
        }
        e1(coroutineContext, runnable);
    }

    @Override // p316te.C
    public final boolean Y0(@NotNull CoroutineContext coroutineContext) {
        return (this.f36580e && Intrinsics.a(Looper.myLooper(), this.f36578c.getLooper())) ? false : true;
    }

    @Override // p316te.C0
    public final C0 d1() {
        return this.f36581f;
    }

    public final void e1(CoroutineContext coroutineContext, Runnable runnable) {
        J.b(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Ae.b bVar = X.f36277a;
        a.f186c.U0(coroutineContext, runnable);
    }

    public final boolean equals(@Nullable Object other) {
        if (other instanceof d) {
            d dVar = (d) other;
            if (dVar.f36578c == this.f36578c && dVar.f36580e == this.f36580e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f36578c) ^ (this.f36580e ? 1231 : 1237);
    }

    @Override // p316te.C0, p316te.C
    @NotNull
    public final String toString() {
        C0 c0D1;
        String str;
        Ae.b bVar = X.f36277a;
        C0 c10 = s.f38119a;
        if (this == c10) {
            str = "Dispatchers.Main";
        } else {
            try {
                c0D1 = c10.d1();
            } catch (UnsupportedOperationException unused) {
                c0D1 = null;
            }
            str = this == c0D1 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f36579d;
        if (string == null) {
            string = this.f36578c.toString();
        }
        return this.f36580e ? j.l(string, ".immediate") : string;
    }

    @Override // p316te.O
    @NotNull
    public final Z w(long j10, @NotNull final T0 t10, @NotNull CoroutineContext coroutineContext) {
        if (this.f36578c.postDelayed(t10, b.b(j10, 4611686018427387903L))) {
            return new Z() { // from class: ue.c
                @Override // p316te.Z
                public final void dispose() {
                    this.f36575a.f36578c.removeCallbacks(t10);
                }
            };
        }
        e1(coroutineContext, t10);
        return F0.f36252a;
    }
}
