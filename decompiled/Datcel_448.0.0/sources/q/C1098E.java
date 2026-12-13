package q;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.linn.datcel.R;

/* renamed from: q.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1098E extends SeekBar {

    /* renamed from: a, reason: collision with root package name */
    public final C1099F f15117a;

    public C1098E(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        R0.a(this, getContext());
        C1099F c1099f = new C1099F(this);
        this.f15117a = c1099f;
        c1099f.b(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1099F c1099f = this.f15117a;
        Drawable drawable = c1099f.f15120f;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C1098E c1098e = c1099f.f15119e;
        if (drawable.setState(c1098e.getDrawableState())) {
            c1098e.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f15117a.f15120f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f15117a.g(canvas);
    }
}
