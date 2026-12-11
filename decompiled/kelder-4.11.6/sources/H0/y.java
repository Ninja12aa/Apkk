package H0;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* loaded from: classes.dex */
public final class y implements Spannable {

    /* renamed from: S, reason: collision with root package name */
    public boolean f1826S = false;

    /* renamed from: T, reason: collision with root package name */
    public Spannable f1827T;

    public y(Spannable spannable) {
        this.f1827T = spannable;
    }

    public final void a() {
        Spannable spannable = this.f1827T;
        if (!this.f1826S) {
            if ((Build.VERSION.SDK_INT < 28 ? new L3.a(4) : new x(4)).p(spannable)) {
                this.f1827T = new SpannableString(spannable);
            }
        }
        this.f1826S = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i5) {
        return this.f1827T.charAt(i5);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1827T.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1827T.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1827T.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1827T.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1827T.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i5, int i6, Class cls) {
        return this.f1827T.getSpans(i5, i6, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1827T.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f1827T.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f1827T.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i5, int i6, int i7) {
        a();
        this.f1827T.setSpan(obj, i5, i6, i7);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i5, int i6) {
        return this.f1827T.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1827T.toString();
    }
}
