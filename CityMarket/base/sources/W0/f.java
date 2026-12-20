package W0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8734a;

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f8735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f8736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8737c = true;

        public a(TextView textView) {
            this.f8735a = textView;
            this.f8736b = new d(textView);
        }

        @Override // W0.f.b
        @NonNull
        public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            if (!this.f8737c) {
                SparseArray sparseArray = new SparseArray(1);
                for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                    InputFilter inputFilter = inputFilterArr[i10];
                    if (inputFilter instanceof d) {
                        sparseArray.put(i10, inputFilter);
                    }
                }
                if (sparseArray.size() == 0) {
                    return inputFilterArr;
                }
                int length = inputFilterArr.length;
                InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    if (sparseArray.indexOfKey(i12) < 0) {
                        inputFilterArr2[i11] = inputFilterArr[i12];
                        i11++;
                    }
                }
                return inputFilterArr2;
            }
            int length2 = inputFilterArr.length;
            int i13 = 0;
            while (true) {
                d dVar = this.f8736b;
                if (i13 >= length2) {
                    InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                    inputFilterArr3[length2] = dVar;
                    return inputFilterArr3;
                }
                if (inputFilterArr[i13] == dVar) {
                    return inputFilterArr;
                }
                i13++;
            }
        }

        @Override // W0.f.b
        public final boolean b() {
            return this.f8737c;
        }

        @Override // W0.f.b
        public final void c(boolean z10) {
            if (z10) {
                TextView textView = this.f8735a;
                textView.setTransformationMethod(e(textView.getTransformationMethod()));
            }
        }

        @Override // W0.f.b
        public final void d(boolean z10) {
            this.f8737c = z10;
            TextView textView = this.f8735a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
            textView.setFilters(a(textView.getFilters()));
        }

        @Override // W0.f.b
        public final TransformationMethod e(TransformationMethod transformationMethod) {
            if (this.f8737c) {
                return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
            }
            return transformationMethod instanceof h ? ((h) transformationMethod).f8744a : transformationMethod;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    public static class b {
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public boolean b() {
            return false;
        }

        public void c(boolean z10) {
        }

        public void d(boolean z10) {
        }

        public TransformationMethod e(TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f8738a;

        public c(TextView textView) {
            this.f8738a = new a(textView);
        }

        @Override // W0.f.b
        @NonNull
        public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return !(androidx.emoji2.text.d.f14845k != null) ? inputFilterArr : this.f8738a.a(inputFilterArr);
        }

        @Override // W0.f.b
        public final boolean b() {
            return this.f8738a.f8737c;
        }

        @Override // W0.f.b
        public final void c(boolean z10) {
            if (androidx.emoji2.text.d.f14845k != null) {
                this.f8738a.c(z10);
            }
        }

        @Override // W0.f.b
        public final void d(boolean z10) {
            boolean z11 = androidx.emoji2.text.d.f14845k != null;
            a aVar = this.f8738a;
            if (z11) {
                aVar.d(z10);
            } else {
                aVar.f8737c = z10;
            }
        }

        @Override // W0.f.b
        public final TransformationMethod e(TransformationMethod transformationMethod) {
            return !(androidx.emoji2.text.d.f14845k != null) ? transformationMethod : this.f8738a.e(transformationMethod);
        }
    }

    public f(@NonNull TextView textView) {
        this(textView, true);
    }

    public f(@NonNull TextView textView, boolean z10) {
        D0.f.f(textView, "textView cannot be null");
        if (z10) {
            this.f8734a = new a(textView);
        } else {
            this.f8734a = new c(textView);
        }
    }
}
