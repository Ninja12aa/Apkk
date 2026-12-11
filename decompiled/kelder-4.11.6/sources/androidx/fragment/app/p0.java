package androidx.fragment.app;

import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class p0 implements View.OnAttachStateChangeListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ View f6051S;

    public p0(View view) {
        this.f6051S = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        View view2 = this.f6051S;
        view2.removeOnAttachStateChangeListener(this);
        Field field = w0.I.f12291a;
        view2.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
