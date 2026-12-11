package S3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f3045a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1102k3 f3046b;

    public b(int i5, AbstractC1102k3 abstractC1102k3) {
        this.f3045a = i5;
        this.f3046b = abstractC1102k3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3045a == bVar.f3045a && this.f3046b.equals(bVar.f3046b);
    }

    public final int hashCode() {
        return ((this.f3045a ^ 1000003) * 1000003) ^ this.f3046b.hashCode();
    }

    public final String toString() {
        return "VkpStatus{exceptionType=" + this.f3045a + ", remoteException=" + this.f3046b.toString() + "}";
    }
}
