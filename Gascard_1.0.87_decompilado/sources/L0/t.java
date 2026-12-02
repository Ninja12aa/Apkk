package L0;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class t extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f1857a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1858b;

    public t(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1857a = new Rect();
        this.f1858b = true;
    }

    public t(int i6, int i7) {
        super(i6, i7);
        this.f1857a = new Rect();
        this.f1858b = true;
    }

    public t(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1857a = new Rect();
        this.f1858b = true;
    }

    public t(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1857a = new Rect();
        this.f1858b = true;
    }

    public t(t tVar) {
        super((ViewGroup.LayoutParams) tVar);
        this.f1857a = new Rect();
        this.f1858b = true;
    }
}
