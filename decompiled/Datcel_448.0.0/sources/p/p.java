package p;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class p extends FrameLayout implements o.b {

    /* renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f14872a;

    /* JADX WARN: Multi-variable type inference failed */
    public p(View view) {
        super(view.getContext());
        this.f14872a = (CollapsibleActionView) view;
        addView(view);
    }
}
