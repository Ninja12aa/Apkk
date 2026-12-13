package E0;

import android.os.Build;
import java.util.Objects;
import java.util.Set;
import x4.AbstractC1461W;
import x4.C1459U;
import x4.x0;
import y0.AbstractC1527v;

/* renamed from: E0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0036a {

    /* renamed from: d, reason: collision with root package name */
    public static final C0036a f1892d;

    /* renamed from: a, reason: collision with root package name */
    public final int f1893a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1894b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1461W f1895c;

    static {
        C0036a c0036a;
        if (Build.VERSION.SDK_INT >= 33) {
            C1459U c1459u = new C1459U(4);
            for (int i9 = 1; i9 <= 10; i9++) {
                c1459u.a(Integer.valueOf(AbstractC1527v.q(i9)));
            }
            c0036a = new C0036a(2, c1459u.f());
        } else {
            c0036a = new C0036a(2, 10);
        }
        f1892d = c0036a;
    }

    public C0036a(int i9, Set set) {
        this.f1893a = i9;
        AbstractC1461W D8 = AbstractC1461W.D(set);
        this.f1895c = D8;
        x0 it = D8.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 = Math.max(i10, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f1894b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0036a)) {
            return false;
        }
        C0036a c0036a = (C0036a) obj;
        return this.f1893a == c0036a.f1893a && this.f1894b == c0036a.f1894b && Objects.equals(this.f1895c, c0036a.f1895c);
    }

    public final int hashCode() {
        int i9 = ((this.f1893a * 31) + this.f1894b) * 31;
        AbstractC1461W abstractC1461W = this.f1895c;
        return i9 + (abstractC1461W == null ? 0 : abstractC1461W.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f1893a + ", maxChannelCount=" + this.f1894b + ", channelMasks=" + this.f1895c + "]";
    }

    public C0036a(int i9, int i10) {
        this.f1893a = i9;
        this.f1894b = i10;
        this.f1895c = null;
    }
}
