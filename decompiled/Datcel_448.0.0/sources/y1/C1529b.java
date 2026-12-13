package y1;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import x0.C1435b;

/* renamed from: y1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1529b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f17745a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f17746b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f17747c;

    /* renamed from: d, reason: collision with root package name */
    public int f17748d;

    /* renamed from: e, reason: collision with root package name */
    public int f17749e;

    /* renamed from: f, reason: collision with root package name */
    public int f17750f;

    /* renamed from: g, reason: collision with root package name */
    public int f17751g;

    /* renamed from: h, reason: collision with root package name */
    public int f17752h;

    public C1529b(int i9, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f17745a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f17746b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f17747c = sb;
        this.f17751g = i9;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.f17748d = 15;
        this.f17749e = 0;
        this.f17750f = 0;
        this.f17752h = i10;
    }

    public final void a(char c3) {
        StringBuilder sb = this.f17747c;
        if (sb.length() < 32) {
            sb.append(c3);
        }
    }

    public final void b() {
        StringBuilder sb = this.f17747c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f17745a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C1528a c1528a = (C1528a) arrayList.get(size);
                int i9 = c1528a.f17744c;
                if (i9 != length) {
                    return;
                }
                c1528a.f17744c = i9 - 1;
            }
        }
    }

    public final C1435b c(int i9) {
        float f9;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17746b;
            if (i10 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i10));
            spannableStringBuilder.append('\n');
            i10++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i11 = this.f17749e + this.f17750f;
        int length = (32 - i11) - spannableStringBuilder.length();
        int i12 = i11 - length;
        int i13 = i9 != Integer.MIN_VALUE ? i9 : (this.f17751g != 2 || (Math.abs(i12) >= 3 && length >= 0)) ? (this.f17751g != 2 || i12 <= 0) ? 0 : 2 : 1;
        if (i13 != 1) {
            if (i13 == 2) {
                i11 = 32 - length;
            }
            f9 = ((i11 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f9 = 0.5f;
        }
        float f10 = f9;
        int i14 = this.f17748d;
        if (i14 > 7) {
            i14 -= 17;
        } else if (this.f17751g == 1) {
            i14 -= this.f17752h - 1;
        }
        return new C1435b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i14, 1, Integer.MIN_VALUE, f10, i13, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f17747c);
        int length = spannableStringBuilder.length();
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = 0;
        int i14 = 0;
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.f17745a;
            if (i13 >= arrayList.size()) {
                break;
            }
            C1528a c1528a = (C1528a) arrayList.get(i13);
            boolean z9 = c1528a.f17743b;
            int i15 = c1528a.f17742a;
            if (i15 != 8) {
                boolean z10 = i15 == 7;
                if (i15 != 7) {
                    i12 = C1530c.f17754B[i15];
                }
                z8 = z10;
            }
            int i16 = c1528a.f17744c;
            i13++;
            if (i16 != (i13 < arrayList.size() ? ((C1528a) arrayList.get(i13)).f17744c : length)) {
                if (i9 != -1 && !z9) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i9, i16, 33);
                    i9 = -1;
                } else if (i9 == -1 && z9) {
                    i9 = i16;
                }
                if (i10 != -1 && !z8) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i10, i16, 33);
                    i10 = -1;
                } else if (i10 == -1 && z8) {
                    i10 = i16;
                }
                if (i12 != i11) {
                    if (i11 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i14, i16, 33);
                    }
                    i11 = i12;
                    i14 = i16;
                }
            }
        }
        if (i9 != -1 && i9 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i9, length, 33);
        }
        if (i10 != -1 && i10 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
        }
        if (i14 != length && i11 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i14, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f17745a.isEmpty() && this.f17746b.isEmpty() && this.f17747c.length() == 0;
    }
}
