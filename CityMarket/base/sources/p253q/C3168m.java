package p253q;

import W0.f;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p142j.a;

/* JADX INFO: renamed from: q.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEmojiTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3168m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f34806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final f f34807b;

    public C3168m(@NonNull TextView textView) {
        this.f34806a = textView;
        this.f34807b = new f(textView, false);
    }

    @NonNull
    public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f34807b.f8734a.a(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f34806a.getContext().obtainStyledAttributes(attributeSet, a.f30495i, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z10) {
        this.f34807b.f8734a.c(z10);
    }

    public final void d(boolean z10) {
        this.f34807b.f8734a.d(z10);
    }
}
