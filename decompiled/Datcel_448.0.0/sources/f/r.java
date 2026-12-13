package f;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* loaded from: classes.dex */
public final class r implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f11897a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f11898b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f11899c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f11900d;

    public r(o oVar, o oVar2, p pVar, p pVar2) {
        this.f11897a = oVar;
        this.f11898b = oVar2;
        this.f11899c = pVar;
        this.f11900d = pVar2;
    }

    public final void onBackCancelled() {
        this.f11900d.invoke();
    }

    public final void onBackInvoked() {
        this.f11899c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        this.f11898b.invoke(new C0710a(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        this.f11897a.invoke(new C0710a(backEvent));
    }
}
