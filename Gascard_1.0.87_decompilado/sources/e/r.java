package e;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f7242a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f7243b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f7244c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f7245d;

    public r(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
        this.f7242a = function1;
        this.f7243b = function12;
        this.f7244c = function0;
        this.f7245d = function02;
    }

    public final void onBackCancelled() {
        this.f7245d.invoke();
    }

    public final void onBackInvoked() {
        this.f7244c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        G5.i.f("backEvent", backEvent);
        this.f7243b.invoke(new C0910b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        G5.i.f("backEvent", backEvent);
        this.f7242a.invoke(new C0910b(backEvent));
    }
}
