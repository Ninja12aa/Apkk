package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public int f1759a;

    /* renamed from: b, reason: collision with root package name */
    public int f1760b;

    /* renamed from: c, reason: collision with root package name */
    public float f1761c;

    /* renamed from: d, reason: collision with root package name */
    public float f1762d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f1784f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            if (index == 1) {
                this.f1761c = obtainStyledAttributes.getFloat(index, this.f1761c);
            } else if (index == 0) {
                int i10 = obtainStyledAttributes.getInt(index, this.f1759a);
                this.f1759a = i10;
                this.f1759a = n.f1774d[i10];
            } else if (index == 4) {
                this.f1760b = obtainStyledAttributes.getInt(index, this.f1760b);
            } else if (index == 3) {
                this.f1762d = obtainStyledAttributes.getFloat(index, this.f1762d);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
