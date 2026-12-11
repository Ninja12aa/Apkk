package C;

import B.C0015f0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f412a;

    /* renamed from: b, reason: collision with root package name */
    public final C0015f0 f413b;

    public e(int i5, C0015f0 c0015f0) {
        this.f412a = i5;
        this.f413b = c0015f0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f412a == eVar.f412a && this.f413b.equals(eVar.f413b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f412a ^ 1000003) * 1000003) ^ this.f413b.hashCode();
    }

    public final String toString() {
        return "CaptureError{requestId=" + this.f412a + ", imageCaptureException=" + this.f413b + "}";
    }
}
