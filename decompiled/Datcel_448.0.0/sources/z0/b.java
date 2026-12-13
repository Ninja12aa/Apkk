package z0;

import v0.InterfaceC1339B;

/* loaded from: classes.dex */
public final class b implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final int f17904a;

    public b(int i9) {
        this.f17904a = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f17904a == ((b) obj).f17904a;
    }

    public final int hashCode() {
        return this.f17904a;
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.f17904a;
    }
}
