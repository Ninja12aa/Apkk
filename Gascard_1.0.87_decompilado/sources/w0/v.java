package w0;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import j$.util.stream.IntStream;
import java.util.stream.IntStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v implements Spannable {

    /* renamed from: H, reason: collision with root package name */
    public boolean f13921H = false;

    /* renamed from: L, reason: collision with root package name */
    public Spannable f13922L;

    public v(Spannable spannable) {
        this.f13922L = spannable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [o4.b] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final void a() {
        ?? r12;
        Spannable spannable = this.f13922L;
        if (!this.f13921H) {
            if (Build.VERSION.SDK_INT < 28) {
                r12 = new Object();
            } else {
                r12 = new Object();
            }
            if (r12.p(spannable)) {
                this.f13922L = new SpannableString(spannable);
            }
        }
        this.f13921H = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i6) {
        return this.f13922L.charAt(i6);
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ IntStream chars() {
        return IntStream.Wrapper.convert(chars());
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream codePoints() {
        return IntStream.Wrapper.convert(codePoints());
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f13922L.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f13922L.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f13922L.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i6, int i7, Class cls) {
        return this.f13922L.getSpans(i6, i7, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f13922L.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f13922L.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f13922L.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i6, int i7, int i8) {
        a();
        this.f13922L.setSpan(obj, i6, i7, i8);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i6, int i7) {
        return this.f13922L.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f13922L.toString();
    }

    @Override // java.lang.CharSequence
    public final j$.util.stream.IntStream chars() {
        j$.util.stream.IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(this.f13922L.chars());
        return convert;
    }

    @Override // java.lang.CharSequence
    public final j$.util.stream.IntStream codePoints() {
        j$.util.stream.IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(this.f13922L.codePoints());
        return convert;
    }
}
