package N;

import androidx.camera.core.V;

/* JADX INFO: renamed from: N.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0903i extends O.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f4800b;

    public C0903i(int i10, V v10) {
        this.f4799a = i10;
        if (v10 == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f4800b = v10;
    }

    @Override // N.O.a
    public final V a() {
        return this.f4800b;
    }

    @Override // N.O.a
    public final int b() {
        return this.f4799a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O.a)) {
            return false;
        }
        O.a aVar = (O.a) obj;
        return this.f4799a == aVar.b() && this.f4800b.equals(aVar.a());
    }

    public final int hashCode() {
        return ((this.f4799a ^ 1000003) * 1000003) ^ this.f4800b.hashCode();
    }

    public final String toString() {
        return "CaptureError{requestId=" + this.f4799a + ", imageCaptureException=" + this.f4800b + "}";
    }
}
