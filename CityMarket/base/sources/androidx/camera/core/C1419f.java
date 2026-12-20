package androidx.camera.core;

/* JADX INFO: renamed from: androidx.camera.core.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1419f extends CameraState.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f13606b;

    public C1419f(int i10, Throwable th) {
        this.f13605a = i10;
        this.f13606b = th;
    }

    @Override // androidx.camera.core.CameraState.a
    public final Throwable a() {
        return this.f13606b;
    }

    @Override // androidx.camera.core.CameraState.a
    public final int b() {
        return this.f13605a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState.a)) {
            return false;
        }
        CameraState.a aVar = (CameraState.a) obj;
        if (this.f13605a == aVar.b()) {
            Throwable th = this.f13606b;
            if (th == null) {
                if (aVar.a() == null) {
                    return true;
                }
            } else if (th.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (this.f13605a ^ 1000003) * 1000003;
        Throwable th = this.f13606b;
        return i10 ^ (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "StateError{code=" + this.f13605a + ", cause=" + this.f13606b + "}";
    }
}
