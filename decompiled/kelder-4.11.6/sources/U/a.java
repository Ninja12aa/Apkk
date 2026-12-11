package U;

import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0695u f3108a;

    /* renamed from: b, reason: collision with root package name */
    public final I.a f3109b;

    public a(InterfaceC0695u interfaceC0695u, I.a aVar) {
        if (interfaceC0695u == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f3108a = interfaceC0695u;
        if (aVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f3109b = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3108a.equals(aVar.f3108a) && this.f3109b.equals(aVar.f3109b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3108a.hashCode() ^ 1000003) * 1000003) ^ this.f3109b.hashCode();
    }

    public final String toString() {
        return "Key{lifecycleOwner=" + this.f3108a + ", cameraId=" + this.f3109b + "}";
    }
}
