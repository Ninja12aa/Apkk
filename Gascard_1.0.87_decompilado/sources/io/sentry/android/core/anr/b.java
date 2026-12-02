package io.sentry.android.core.anr;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final StackTraceElement[] f9072a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9073b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9074c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9075d;

    public b(StackTraceElement[] stackTraceElementArr, int i6, int i7) {
        this.f9072a = stackTraceElementArr;
        this.f9073b = i6;
        this.f9074c = i7;
        int i8 = 1;
        while (i6 <= this.f9074c) {
            i8 = (i8 * 31) + this.f9072a[i6].hashCode();
            i6++;
        }
        this.f9075d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        int i6 = bVar.f9073b;
        if (this.f9075d != bVar.f9075d) {
            return false;
        }
        int i7 = this.f9074c;
        int i8 = this.f9073b;
        int i9 = (i7 - i8) + 1;
        if (i9 != (bVar.f9074c - i6) + 1) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (!this.f9072a[i8 + i10].equals(bVar.f9072a[i6 + i10])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f9075d;
    }
}
