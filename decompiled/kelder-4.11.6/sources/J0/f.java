package J0;

import X2.A2;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f extends A2 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f2146a;

    /* renamed from: b, reason: collision with root package name */
    public final d f2147b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2148c = true;

    public f(TextView textView) {
        this.f2146a = textView;
        this.f2147b = new d(textView);
    }

    @Override // X2.A2
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.f2148c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i5 = 0; i5 < inputFilterArr.length; i5++) {
                InputFilter inputFilter = inputFilterArr[i5];
                if (inputFilter instanceof d) {
                    sparseArray.put(i5, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (sparseArray.indexOfKey(i7) < 0) {
                    inputFilterArr2[i6] = inputFilterArr[i7];
                    i6++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i8 = 0;
        while (true) {
            d dVar = this.f2147b;
            if (i8 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i8] == dVar) {
                return inputFilterArr;
            }
            i8++;
        }
    }

    @Override // X2.A2
    public final boolean b() {
        return this.f2148c;
    }

    @Override // X2.A2
    public final void c(boolean z2) {
        if (z2) {
            TextView textView = this.f2146a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
        }
    }

    @Override // X2.A2
    public final void d(boolean z2) {
        this.f2148c = z2;
        TextView textView = this.f2146a;
        textView.setTransformationMethod(e(textView.getTransformationMethod()));
        textView.setFilters(a(textView.getFilters()));
    }

    @Override // X2.A2
    public final TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f2148c ? transformationMethod instanceof j ? transformationMethod : transformationMethod instanceof PasswordTransformationMethod ? transformationMethod : new j(transformationMethod) : transformationMethod instanceof j ? ((j) transformationMethod).f2155a : transformationMethod;
    }
}
