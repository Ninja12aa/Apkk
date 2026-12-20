package p079f;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lf/r;", "Landroid/window/OnBackAnimationCallback;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class r implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<b, Unit> f27178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1<b, Unit> f27179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f27180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f27181d;

    /* JADX WARN: Multi-variable type inference failed */
    public r(Function1<? super b, Unit> function1, Function1<? super b, Unit> function2, Function0<Unit> function0, Function0<Unit> function3) {
        this.f27178a = function1;
        this.f27179b = function2;
        this.f27180c = function0;
        this.f27181d = function3;
    }

    public final void onBackCancelled() {
        this.f27181d.invoke();
    }

    public final void onBackInvoked() {
        this.f27180c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        this.f27179b.invoke(new b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        this.f27178a.invoke(new b(backEvent));
    }
}
