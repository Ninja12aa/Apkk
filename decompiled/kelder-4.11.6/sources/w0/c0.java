package w0;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* loaded from: classes.dex */
public final class c0 extends b0 {
    public c0(g0 g0Var, WindowInsets windowInsets) {
        super(g0Var, windowInsets);
    }

    @Override // w0.V, w0.d0
    public List<Rect> e(int i5) {
        List<Rect> boundingRects;
        boundingRects = this.f12311c.getBoundingRects(f0.a(i5));
        return boundingRects;
    }

    @Override // w0.V, w0.d0
    public List<Rect> f(int i5) {
        List<Rect> boundingRectsIgnoringVisibility;
        boundingRectsIgnoringVisibility = this.f12311c.getBoundingRectsIgnoringVisibility(f0.a(i5));
        return boundingRectsIgnoringVisibility;
    }

    @Override // w0.V, w0.d0
    public void o() {
    }
}
