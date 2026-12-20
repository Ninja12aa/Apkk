package p042ca;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.onesignal.common.threading.N;
import com.onesignal.inAppMessages.internal.display.impl.c;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lca/h;", "Landroid/animation/AnimatorListenerAdapter;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f16597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f16598b;

    public h(c cVar, N n10) {
        this.f16597a = cVar;
        this.f16598b = n10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int i10 = c.f25861w;
        this.f16597a.c();
        this.f16598b.b();
    }
}
