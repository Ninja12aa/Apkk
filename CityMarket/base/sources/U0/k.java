package U0;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.annotation.NonNull;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8262a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public Spannable f8263b;

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    public static class a {
        public boolean a(CharSequence charSequence) {
            return charSequence instanceof C0.f;
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    public static class b extends a {
        @Override // U0.k.a
        public final boolean a(CharSequence charSequence) {
            return C0.c.x(charSequence) || (charSequence instanceof C0.f);
        }
    }

    public k(@NonNull Spannable spannable) {
        this.f8263b = spannable;
    }

    public k(@NonNull Spanned spanned) {
        this.f8263b = new SpannableString(spanned);
    }

    public k(@NonNull CharSequence charSequence) {
        this.f8263b = new SpannableString(charSequence);
    }

    public final void a() {
        Spannable spannable = this.f8263b;
        if (!this.f8262a) {
            if ((Build.VERSION.SDK_INT < 28 ? new a() : new b()).a(spannable)) {
                this.f8263b = new SpannableString(spannable);
            }
        }
        this.f8262a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f8263b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final IntStream chars() {
        return this.f8263b.chars();
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final IntStream codePoints() {
        return this.f8263b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f8263b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f8263b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f8263b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f8263b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f8263b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f8263b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f8263b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f8263b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final CharSequence subSequence(int i10, int i11) {
        return this.f8263b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final String toString() {
        return this.f8263b.toString();
    }
}
