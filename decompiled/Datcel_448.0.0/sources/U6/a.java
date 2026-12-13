package U6;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.h;
import r2.AbstractC1198l;
import u7.C1303K;

/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6837a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f6838b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f6839c;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f6838b = onFocusChangeListener;
        this.f6839c = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f6837a) {
            case 0:
                b bVar = (b) this.f6839c;
                this.f6838b.onFocusChange(bVar, AbstractC1198l.C(bVar, new C1303K(6)));
                break;
            default:
                h hVar = (h) this.f6839c;
                this.f6838b.onFocusChange(hVar, AbstractC1198l.C(hVar, new C1303K(6)));
                break;
        }
    }

    public a(h hVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f6839c = hVar;
        this.f6838b = onFocusChangeListener;
    }
}
