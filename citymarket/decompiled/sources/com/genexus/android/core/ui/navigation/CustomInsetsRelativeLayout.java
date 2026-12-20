package com.genexus.android.core.ui.navigation;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.RelativeLayout;
import androidx.core.content.a;
import androidx.core.view.b1;
import com.genexus.android.core.activities.ActivityHelper;
import i2.q;
import i2.t;

/* loaded from: classes.dex */
public final class CustomInsetsRelativeLayout extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    private int[] f7369a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7370b;

    /* renamed from: c, reason: collision with root package name */
    private int f7371c;

    public CustomInsetsRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7369a = new int[4];
        this.f7370b = false;
        this.f7371c = 0;
    }

    private Activity getActivity() {
        Context context = getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        View findViewById;
        super.draw(canvas);
        if (this.f7371c <= 0 || !getDrawShadow() || getActivity() == null || !ActivityHelper.o(getActivity())) {
            return;
        }
        Drawable drawable = a.getDrawable(getContext(), getContext().getTheme().obtainStyledAttributes(new int[]{q.f29044a}).getResourceId(0, 0));
        if (drawable == null || (findViewById = findViewById(t.f29118s)) == null) {
            return;
        }
        int bottom = findViewById.getVisibility() == 0 ? (int) (findViewById.getBottom() + findViewById.getTranslationY() + 0.5f) : 0;
        drawable.setBounds(0, bottom, getWidth(), this.f7371c + bottom);
        drawable.draw(canvas);
    }

    public boolean getDrawShadow() {
        return this.f7370b;
    }

    public final int[] getInsets() {
        return this.f7369a;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets replaceSystemWindowInsets;
        Insets of;
        WindowInsets.Builder systemWindowInsets;
        this.f7369a[0] = windowInsets.getSystemWindowInsetLeft();
        this.f7369a[1] = windowInsets.getSystemWindowInsetTop();
        this.f7369a[2] = windowInsets.getSystemWindowInsetRight();
        if (Build.VERSION.SDK_INT >= 29) {
            WindowInsets.Builder a10 = b1.a();
            of = Insets.of(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
            systemWindowInsets = a10.setSystemWindowInsets(of);
            replaceSystemWindowInsets = systemWindowInsets.build();
        } else {
            replaceSystemWindowInsets = windowInsets.replaceSystemWindowInsets(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
        }
        return super.onApplyWindowInsets(replaceSystemWindowInsets);
    }

    public void setDrawShadow(boolean z10) {
        this.f7370b = z10;
        setWillNotDraw(!z10);
    }

    public void setElevation(int i10) {
        this.f7371c = i10;
    }
}
