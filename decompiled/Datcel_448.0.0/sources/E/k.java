package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f1754e;

    /* renamed from: a, reason: collision with root package name */
    public int f1755a;

    /* renamed from: b, reason: collision with root package name */
    public int f1756b;

    /* renamed from: c, reason: collision with root package name */
    public float f1757c;

    /* renamed from: d, reason: collision with root package name */
    public float f1758d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1754e = sparseIntArray;
        sparseIntArray.append(2, 1);
        sparseIntArray.append(4, 2);
        sparseIntArray.append(5, 3);
        sparseIntArray.append(1, 4);
        sparseIntArray.append(0, 5);
        sparseIntArray.append(3, 6);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f1783e);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            switch (f1754e.get(index)) {
                case 1:
                    this.f1758d = obtainStyledAttributes.getFloat(index, this.f1758d);
                    break;
                case 2:
                    this.f1756b = obtainStyledAttributes.getInt(index, this.f1756b);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        String str = A.a.f0a[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f1755a = n.f(obtainStyledAttributes, index, this.f1755a);
                    break;
                case 6:
                    this.f1757c = obtainStyledAttributes.getFloat(index, this.f1757c);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
