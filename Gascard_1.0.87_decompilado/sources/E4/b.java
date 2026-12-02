package E4;

import K.l;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.lifecycle.G;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import n.AbstractC1440v;
import n.C1441w;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f903a;

    /* renamed from: b, reason: collision with root package name */
    public final int f904b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f905c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f906d;

    public b(String str, int i6, int i7) {
        this.f905c = str;
        this.f904b = i6;
        this.f903a = i7;
        byte[] bArr = new byte[i6 * i7];
        this.f906d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public void a() {
        new Handler(Looper.getMainLooper()).post(new G(4, this));
    }

    public void b(int i6, int i7, int i8, int i9) {
        if (i6 < 0) {
            int i10 = this.f903a;
            i6 += i10;
            i7 += 4 - ((i10 + 4) % 8);
        }
        int i11 = this.f904b;
        if (i7 < 0) {
            i7 += i11;
            i6 += 4 - ((i11 + 4) % 8);
        }
        int i12 = 1;
        if ((((CharSequence) this.f905c).charAt(i8) & (1 << (8 - i9))) == 0) {
            i12 = 0;
        }
        ((byte[]) this.f906d)[(i6 * i11) + i7] = (byte) i12;
    }

    public void c(Typeface typeface) {
        int i6;
        boolean z3;
        if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f903a) != -1) {
            if ((this.f904b & 2) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            typeface = AbstractC1440v.a(typeface, i6, z3);
        }
        C1441w c1441w = (C1441w) this.f906d;
        WeakReference weakReference = (WeakReference) this.f905c;
        if (c1441w.f12024m) {
            c1441w.f12023l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new l(textView, typeface, c1441w.j));
                } else {
                    textView.setTypeface(typeface, c1441w.j);
                }
            }
        }
    }

    public void d(int i6, int i7, int i8) {
        int i9 = i6 - 2;
        int i10 = i7 - 2;
        b(i9, i10, i8, 1);
        int i11 = i7 - 1;
        b(i9, i11, i8, 2);
        int i12 = i6 - 1;
        b(i12, i10, i8, 3);
        b(i12, i11, i8, 4);
        b(i12, i7, i8, 5);
        b(i6, i10, i8, 6);
        b(i6, i11, i8, 7);
        b(i6, i7, i8, 8);
    }

    public b(int i6, int i7, String str, String str2) {
        this.f903a = i6;
        this.f905c = str;
        this.f904b = i7;
        this.f906d = str2;
    }

    public b(C1441w c1441w, int i6, int i7, WeakReference weakReference) {
        this.f906d = c1441w;
        this.f903a = i6;
        this.f904b = i7;
        this.f905c = weakReference;
    }
}
