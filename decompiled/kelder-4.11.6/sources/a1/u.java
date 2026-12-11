package a1;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class u extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f5232a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5233b;

    public u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5232a = new Rect();
        this.f5233b = true;
    }

    public u(int i5, int i6) {
        super(i5, i6);
        this.f5232a = new Rect();
        this.f5233b = true;
    }

    public u(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f5232a = new Rect();
        this.f5233b = true;
    }

    public u(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f5232a = new Rect();
        this.f5233b = true;
    }

    public u(u uVar) {
        super((ViewGroup.LayoutParams) uVar);
        this.f5232a = new Rect();
        this.f5233b = true;
    }
}
