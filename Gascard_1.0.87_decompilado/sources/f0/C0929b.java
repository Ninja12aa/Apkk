package f0;

import O3.u;
import android.graphics.Insets;
import io.sentry.android.core.p0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0929b {

    /* renamed from: e, reason: collision with root package name */
    public static final C0929b f7366e = new C0929b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f7367a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7368b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7369c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7370d;

    public C0929b(int i6, int i7, int i8, int i9) {
        this.f7367a = i6;
        this.f7368b = i7;
        this.f7369c = i8;
        this.f7370d = i9;
    }

    public static C0929b a(int i6, int i7, int i8, int i9) {
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return f7366e;
        }
        return new C0929b(i6, i7, i8, i9);
    }

    public static C0929b b(Insets insets) {
        return a(p0.a(insets), p0.d(insets), p0.e(insets), p0.g(insets));
    }

    public final Insets c() {
        return u.f(this.f7367a, this.f7368b, this.f7369c, this.f7370d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0929b.class != obj.getClass()) {
            return false;
        }
        C0929b c0929b = (C0929b) obj;
        if (this.f7370d == c0929b.f7370d && this.f7367a == c0929b.f7367a && this.f7369c == c0929b.f7369c && this.f7368b == c0929b.f7368b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f7367a * 31) + this.f7368b) * 31) + this.f7369c) * 31) + this.f7370d;
    }

    public final String toString() {
        return "Insets{left=" + this.f7367a + ", top=" + this.f7368b + ", right=" + this.f7369c + ", bottom=" + this.f7370d + '}';
    }
}
