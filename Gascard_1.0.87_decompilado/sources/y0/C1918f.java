package y0;

import P2.AbstractC0510o;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1918f extends AbstractC0510o {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f14107a;

    /* renamed from: b, reason: collision with root package name */
    public final C1916d f14108b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14109c = true;

    public C1918f(TextView textView) {
        this.f14107a = textView;
        this.f14108b = new C1916d(textView);
    }

    @Override // P2.AbstractC0510o
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.f14109c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof C1916d) {
                    sparseArray.put(i6, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                if (sparseArray.indexOfKey(i8) < 0) {
                    inputFilterArr2[i7] = inputFilterArr[i8];
                    i7++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i9 = 0;
        while (true) {
            C1916d c1916d = this.f14108b;
            if (i9 < length2) {
                if (inputFilterArr[i9] == c1916d) {
                    return inputFilterArr;
                }
                i9++;
            } else {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c1916d;
                return inputFilterArr3;
            }
        }
    }

    @Override // P2.AbstractC0510o
    public final boolean b() {
        return this.f14109c;
    }

    @Override // P2.AbstractC0510o
    public final void c(boolean z3) {
        if (z3) {
            TextView textView = this.f14107a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
        }
    }

    @Override // P2.AbstractC0510o
    public final void d(boolean z3) {
        this.f14109c = z3;
        TextView textView = this.f14107a;
        textView.setTransformationMethod(e(textView.getTransformationMethod()));
        textView.setFilters(a(textView.getFilters()));
    }

    @Override // P2.AbstractC0510o
    public final TransformationMethod e(TransformationMethod transformationMethod) {
        if (this.f14109c) {
            if (transformationMethod instanceof i) {
                return transformationMethod;
            }
            if (transformationMethod instanceof PasswordTransformationMethod) {
                return transformationMethod;
            }
            return new i(transformationMethod);
        }
        if (transformationMethod instanceof i) {
            return ((i) transformationMethod).f14114H;
        }
        return transformationMethod;
    }
}
