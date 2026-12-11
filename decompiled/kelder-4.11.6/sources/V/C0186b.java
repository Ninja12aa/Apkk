package V;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: V.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0186b {

    /* renamed from: a, reason: collision with root package name */
    public final int f3329a;

    /* renamed from: b, reason: collision with root package name */
    public final double f3330b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f3331c;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList(2, 3, 4)));
    }

    public C0186b(int i5, double d4, Throwable th) {
        this.f3329a = i5;
        this.f3330b = d4;
        this.f3331c = th;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0186b) {
            C0186b c0186b = (C0186b) obj;
            if (this.f3329a == c0186b.f3329a && Double.doubleToLongBits(this.f3330b) == Double.doubleToLongBits(c0186b.f3330b)) {
                Throwable th = c0186b.f3331c;
                Throwable th2 = this.f3331c;
                if (th2 != null ? th2.equals(th) : th == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i5 = (this.f3329a ^ 1000003) * 1000003;
        double d4 = this.f3330b;
        int doubleToLongBits = (i5 ^ ((int) (Double.doubleToLongBits(d4) ^ (Double.doubleToLongBits(d4) >>> 32)))) * 1000003;
        Throwable th = this.f3331c;
        return doubleToLongBits ^ (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "AudioStats{audioState=" + this.f3329a + ", audioAmplitudeInternal=" + this.f3330b + ", errorCause=" + this.f3331c + "}";
    }
}
