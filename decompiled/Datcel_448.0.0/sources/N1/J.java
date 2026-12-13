package N1;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class J extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public X f4446a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f4447b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4448c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4449d;

    public J(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4447b = new Rect();
        this.f4448c = true;
        this.f4449d = false;
    }

    public J(int i9, int i10) {
        super(i9, i10);
        this.f4447b = new Rect();
        this.f4448c = true;
        this.f4449d = false;
    }

    public J(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f4447b = new Rect();
        this.f4448c = true;
        this.f4449d = false;
    }

    public J(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f4447b = new Rect();
        this.f4448c = true;
        this.f4449d = false;
    }

    public J(J j9) {
        super((ViewGroup.LayoutParams) j9);
        this.f4447b = new Rect();
        this.f4448c = true;
        this.f4449d = false;
    }
}
