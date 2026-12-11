package Z3;

import H.o;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import n.AbstractC1617v;
import n.C1618w;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f5072a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5073b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5074c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5075d;

    public b(String str, int i5, int i6) {
        this.f5074c = str;
        this.f5073b = i5;
        this.f5072a = i6;
        byte[] bArr = new byte[i5 * i6];
        this.f5075d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public void a() {
        new Handler(Looper.getMainLooper()).post(new com.facebook.appevents.b(10, this));
    }

    public void b(int i5, int i6, int i7, int i8) {
        if (i5 < 0) {
            int i9 = this.f5072a;
            i5 += i9;
            i6 += 4 - ((i9 + 4) % 8);
        }
        int i10 = this.f5073b;
        if (i6 < 0) {
            i6 += i10;
            i5 += 4 - ((i10 + 4) % 8);
        }
        ((byte[]) this.f5075d)[(i5 * i10) + i6] = (byte) ((((String) this.f5074c).charAt(i7) & (1 << (8 - i8))) == 0 ? 0 : 1);
    }

    public void c(Typeface typeface) {
        int i5;
        if (Build.VERSION.SDK_INT >= 28 && (i5 = this.f5072a) != -1) {
            typeface = AbstractC1617v.a(typeface, i5, (this.f5073b & 2) != 0);
        }
        C1618w c1618w = (C1618w) this.f5075d;
        if (c1618w.f11227m) {
            c1618w.f11226l = typeface;
            TextView textView = (TextView) ((WeakReference) this.f5074c).get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new o(textView, typeface, c1618w.j));
                } else {
                    textView.setTypeface(typeface, c1618w.j);
                }
            }
        }
    }

    public void d(int i5, int i6, int i7) {
        int i8 = i5 - 2;
        int i9 = i6 - 2;
        b(i8, i9, i7, 1);
        int i10 = i6 - 1;
        b(i8, i10, i7, 2);
        int i11 = i5 - 1;
        b(i11, i9, i7, 3);
        b(i11, i10, i7, 4);
        b(i11, i6, i7, 5);
        b(i5, i9, i7, 6);
        b(i5, i10, i7, 7);
        b(i5, i6, i7, 8);
    }

    public b(C1618w c1618w, int i5, int i6, WeakReference weakReference) {
        this.f5075d = c1618w;
        this.f5072a = i5;
        this.f5073b = i6;
        this.f5074c = weakReference;
    }
}
