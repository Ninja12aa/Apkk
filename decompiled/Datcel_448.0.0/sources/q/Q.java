package q;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class Q extends K.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f15198h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f15199i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ WeakReference f15200j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V f15201k;

    public Q(V v9, int i9, int i10, WeakReference weakReference) {
        this.f15201k = v9;
        this.f15198h = i9;
        this.f15199i = i10;
        this.f15200j = weakReference;
    }

    @Override // K.b
    public final void i(Typeface typeface) {
        int i9;
        if (Build.VERSION.SDK_INT >= 28 && (i9 = this.f15198h) != -1) {
            typeface = U.a(typeface, i9, (this.f15199i & 2) != 0);
        }
        V v9 = this.f15201k;
        if (v9.m) {
            v9.l = typeface;
            TextView textView = (TextView) this.f15200j.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new T3.a(textView, typeface, v9.f15221j));
                } else {
                    textView.setTypeface(typeface, v9.f15221j);
                }
            }
        }
    }

    @Override // K.b
    public final void h(int i9) {
    }
}
