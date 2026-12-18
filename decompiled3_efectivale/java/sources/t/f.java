package t;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final b f14628a;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static class a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final TextView f14629a;

        /* renamed from: b, reason: collision with root package name */
        private final d f14630b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f14631c = true;

        a(TextView textView) {
            this.f14629a = textView;
            this.f14630b = new d(textView);
        }

        private InputFilter[] d(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f14630b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f14630b;
            return inputFilterArr2;
        }

        private SparseArray e(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof d) {
                    sparseArray.put(i6, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            SparseArray e6 = e(inputFilterArr);
            if (e6.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - e6.size()];
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (e6.indexOfKey(i7) < 0) {
                    inputFilterArr2[i6] = inputFilterArr[i7];
                    i6++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod h(TransformationMethod transformationMethod) {
            if (transformationMethod instanceof h) {
                return ((h) transformationMethod).a();
            }
            return transformationMethod;
        }

        private void i() {
            this.f14629a.setFilters(a(this.f14629a.getFilters()));
        }

        private TransformationMethod k(TransformationMethod transformationMethod) {
            if (transformationMethod instanceof h) {
                return transformationMethod;
            }
            if (transformationMethod instanceof PasswordTransformationMethod) {
                return transformationMethod;
            }
            return new h(transformationMethod);
        }

        @Override // t.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            if (!this.f14631c) {
                return f(inputFilterArr);
            }
            return d(inputFilterArr);
        }

        @Override // t.f.b
        void b(boolean z6) {
            if (z6) {
                j();
            }
        }

        @Override // t.f.b
        void c(boolean z6) {
            this.f14631c = z6;
            j();
            i();
        }

        void g(boolean z6) {
            this.f14631c = z6;
        }

        void j() {
            this.f14629a.setTransformationMethod(l(this.f14629a.getTransformationMethod()));
        }

        TransformationMethod l(TransformationMethod transformationMethod) {
            if (this.f14631c) {
                return k(transformationMethod);
            }
            return h(transformationMethod);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        abstract InputFilter[] a(InputFilter[] inputFilterArr);

        abstract void b(boolean z6);

        abstract void c(boolean z6);
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        private final a f14632a;

        c(TextView textView) {
            this.f14632a = new a(textView);
        }

        private boolean d() {
            return !EmojiCompat.h();
        }

        @Override // t.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            if (d()) {
                return inputFilterArr;
            }
            return this.f14632a.a(inputFilterArr);
        }

        @Override // t.f.b
        void b(boolean z6) {
            if (d()) {
                return;
            }
            this.f14632a.b(z6);
        }

        @Override // t.f.b
        void c(boolean z6) {
            if (d()) {
                this.f14632a.g(z6);
            } else {
                this.f14632a.c(z6);
            }
        }
    }

    public f(TextView textView, boolean z6) {
        androidx.core.util.f.g(textView, "textView cannot be null");
        if (!z6) {
            this.f14628a = new c(textView);
        } else {
            this.f14628a = new a(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f14628a.a(inputFilterArr);
    }

    public void b(boolean z6) {
        this.f14628a.b(z6);
    }

    public void c(boolean z6) {
        this.f14628a.c(z6);
    }
}
