package d0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final b f26044a;

    private static class a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final TextView f26045a;

        /* renamed from: b, reason: collision with root package name */
        private final d f26046b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f26047c = true;

        a(TextView textView) {
            this.f26045a = textView;
            this.f26046b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f26046b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f26046b;
            return inputFilterArr2;
        }

        private SparseArray g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray g10 = g(inputFilterArr);
            if (g10.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - g10.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (g10.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f26045a.setFilters(a(this.f26045a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // d0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f26047c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // d0.f.b
        public boolean b() {
            return this.f26047c;
        }

        @Override // d0.f.b
        void c(boolean z10) {
            if (z10) {
                l();
            }
        }

        @Override // d0.f.b
        void d(boolean z10) {
            this.f26047c = z10;
            l();
            k();
        }

        @Override // d0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f26047c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z10) {
            this.f26047c = z10;
        }

        void l() {
            this.f26045a.setTransformationMethod(e(this.f26045a.getTransformationMethod()));
        }
    }

    static class b {
        b() {
        }

        abstract InputFilter[] a(InputFilter[] inputFilterArr);

        public abstract boolean b();

        abstract void c(boolean z10);

        abstract void d(boolean z10);

        abstract TransformationMethod e(TransformationMethod transformationMethod);
    }

    private static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        private final a f26048a;

        c(TextView textView) {
            this.f26048a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.f.h();
        }

        @Override // d0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f26048a.a(inputFilterArr);
        }

        @Override // d0.f.b
        public boolean b() {
            return this.f26048a.b();
        }

        @Override // d0.f.b
        void c(boolean z10) {
            if (f()) {
                return;
            }
            this.f26048a.c(z10);
        }

        @Override // d0.f.b
        void d(boolean z10) {
            if (f()) {
                this.f26048a.i(z10);
            } else {
                this.f26048a.d(z10);
            }
        }

        @Override // d0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f26048a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z10) {
        androidx.core.util.h.h(textView, "textView cannot be null");
        this.f26044a = !z10 ? new c(textView) : new a(textView);
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f26044a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f26044a.b();
    }

    public void c(boolean z10) {
        this.f26044a.c(z10);
    }

    public void d(boolean z10) {
        this.f26044a.d(z10);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f26044a.e(transformationMethod);
    }
}
