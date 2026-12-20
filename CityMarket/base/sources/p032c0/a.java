package p032c0;

import androidx.camera.core.C1432t;

/* JADX INFO: compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1432t f16415b;

    public a(int i10, C1432t c1432t) {
        this.f16414a = i10;
        if (c1432t == null) {
            throw new NullPointerException("Null cameraIdentifier");
        }
        this.f16415b = c1432t;
    }

    @Override // c0.g.a
    public final C1432t a() {
        return this.f16415b;
    }

    @Override // c0.g.a
    public final int b() {
        return this.f16414a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g.a)) {
            return false;
        }
        g.a aVar = (g.a) obj;
        return this.f16414a == aVar.b() && this.f16415b.equals(aVar.a());
    }

    public final int hashCode() {
        return ((this.f16414a ^ 1000003) * 1000003) ^ this.f16415b.hashCode();
    }

    public final String toString() {
        return "Key{lifecycleOwnerHash=" + this.f16414a + ", cameraIdentifier=" + this.f16415b + "}";
    }
}
