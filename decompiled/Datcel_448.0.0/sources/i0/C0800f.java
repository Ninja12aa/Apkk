package i0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import w0.AbstractC1404c;

/* renamed from: i0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0800f extends AbstractC1404c {

    /* renamed from: b, reason: collision with root package name */
    public final TextView f12429b;

    /* renamed from: c, reason: collision with root package name */
    public final C0798d f12430c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12431d = true;

    public C0800f(TextView textView) {
        this.f12429b = textView;
        this.f12430c = new C0798d(textView);
    }

    @Override // w0.AbstractC1404c
    public final InputFilter[] m(InputFilter[] inputFilterArr) {
        if (!this.f12431d) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i9 = 0; i9 < inputFilterArr.length; i9++) {
                InputFilter inputFilter = inputFilterArr[i9];
                if (inputFilter instanceof C0798d) {
                    sparseArray.put(i9, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArray.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i12 = 0;
        while (true) {
            C0798d c0798d = this.f12430c;
            if (i12 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c0798d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i12] == c0798d) {
                return inputFilterArr;
            }
            i12++;
        }
    }

    @Override // w0.AbstractC1404c
    public final boolean p() {
        return this.f12431d;
    }

    @Override // w0.AbstractC1404c
    public final void t(boolean z8) {
        if (z8) {
            TextView textView = this.f12429b;
            textView.setTransformationMethod(x(textView.getTransformationMethod()));
        }
    }

    @Override // w0.AbstractC1404c
    public final void u(boolean z8) {
        this.f12431d = z8;
        TextView textView = this.f12429b;
        textView.setTransformationMethod(x(textView.getTransformationMethod()));
        textView.setFilters(m(textView.getFilters()));
    }

    @Override // w0.AbstractC1404c
    public final TransformationMethod x(TransformationMethod transformationMethod) {
        return this.f12431d ? transformationMethod instanceof C0804j ? transformationMethod : transformationMethod instanceof PasswordTransformationMethod ? transformationMethod : new C0804j(transformationMethod) : transformationMethod instanceof C0804j ? ((C0804j) transformationMethod).f12438a : transformationMethod;
    }
}
