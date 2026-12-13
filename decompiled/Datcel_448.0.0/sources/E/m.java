package E;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public final class m {
    public static final SparseIntArray m;

    /* renamed from: a, reason: collision with root package name */
    public float f1763a;

    /* renamed from: b, reason: collision with root package name */
    public float f1764b;

    /* renamed from: c, reason: collision with root package name */
    public float f1765c;

    /* renamed from: d, reason: collision with root package name */
    public float f1766d;

    /* renamed from: e, reason: collision with root package name */
    public float f1767e;

    /* renamed from: f, reason: collision with root package name */
    public float f1768f;

    /* renamed from: g, reason: collision with root package name */
    public float f1769g;

    /* renamed from: h, reason: collision with root package name */
    public float f1770h;

    /* renamed from: i, reason: collision with root package name */
    public float f1771i;

    /* renamed from: j, reason: collision with root package name */
    public float f1772j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1773k;
    public float l;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f1786h);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            switch (m.get(index)) {
                case 1:
                    this.f1763a = obtainStyledAttributes.getFloat(index, this.f1763a);
                    break;
                case 2:
                    this.f1764b = obtainStyledAttributes.getFloat(index, this.f1764b);
                    break;
                case 3:
                    this.f1765c = obtainStyledAttributes.getFloat(index, this.f1765c);
                    break;
                case 4:
                    this.f1766d = obtainStyledAttributes.getFloat(index, this.f1766d);
                    break;
                case 5:
                    this.f1767e = obtainStyledAttributes.getFloat(index, this.f1767e);
                    break;
                case 6:
                    this.f1768f = obtainStyledAttributes.getDimension(index, this.f1768f);
                    break;
                case 7:
                    this.f1769g = obtainStyledAttributes.getDimension(index, this.f1769g);
                    break;
                case 8:
                    this.f1770h = obtainStyledAttributes.getDimension(index, this.f1770h);
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    this.f1771i = obtainStyledAttributes.getDimension(index, this.f1771i);
                    break;
                case 10:
                    this.f1772j = obtainStyledAttributes.getDimension(index, this.f1772j);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    this.f1773k = true;
                    this.l = obtainStyledAttributes.getDimension(index, this.l);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
