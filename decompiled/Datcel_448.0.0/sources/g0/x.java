package g0;

import a1.C0355g;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* loaded from: classes.dex */
public final class x implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12096a = false;

    /* renamed from: b, reason: collision with root package name */
    public Spannable f12097b;

    public x(Spannable spannable) {
        this.f12097b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f12097b;
        if (!this.f12096a) {
            if ((Build.VERSION.SDK_INT < 28 ? new C0355g(15) : new w(15)).m(spannable)) {
                this.f12097b = new SpannableString(spannable);
            }
        }
        this.f12096a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i9) {
        return this.f12097b.charAt(i9);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f12097b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f12097b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f12097b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f12097b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f12097b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i9, int i10, Class cls) {
        return this.f12097b.getSpans(i9, i10, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f12097b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i9, int i10, Class cls) {
        return this.f12097b.nextSpanTransition(i9, i10, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f12097b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i9, int i10, int i11) {
        a();
        this.f12097b.setSpan(obj, i9, i10, i11);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i9, int i10) {
        return this.f12097b.subSequence(i9, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f12097b.toString();
    }
}
