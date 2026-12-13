package i6;

/* renamed from: i6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0816b {

    /* renamed from: a, reason: collision with root package name */
    public final int f12583a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12584b;

    public C0816b(int i9, int i10) {
        this.f12583a = i9;
        this.f12584b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0816b)) {
            return false;
        }
        C0816b c0816b = (C0816b) obj;
        return this.f12583a == c0816b.f12583a && this.f12584b == c0816b.f12584b;
    }

    public final int hashCode() {
        return this.f12583a ^ this.f12584b;
    }

    public final String toString() {
        return this.f12583a + "(" + this.f12584b + ')';
    }
}
