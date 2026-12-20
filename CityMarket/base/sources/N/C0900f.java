package N;

import android.util.Size;

/* JADX INFO: renamed from: N.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_PostviewSettings.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0900f extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f4791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4792b;

    public C0900f(Size size, int i10) {
        if (size == null) {
            throw new NullPointerException("Null resolution");
        }
        this.f4791a = size;
        this.f4792b = i10;
    }

    @Override // N.E
    public final int a() {
        return this.f4792b;
    }

    @Override // N.E
    public final Size b() {
        return this.f4791a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f4791a.equals(e10.b()) && this.f4792b == e10.a();
    }

    public final int hashCode() {
        return ((this.f4791a.hashCode() ^ 1000003) * 1000003) ^ this.f4792b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PostviewSettings{resolution=");
        sb2.append(this.f4791a);
        sb2.append(", inputFormat=");
        return p183l7.h.g(sb2, this.f4792b, "}");
    }
}
