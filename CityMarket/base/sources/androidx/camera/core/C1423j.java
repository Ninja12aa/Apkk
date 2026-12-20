package androidx.camera.core;

/* JADX INFO: renamed from: androidx.camera.core.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1423j extends w0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f13864b;

    public C1423j(int i10, w0 w0Var) {
        this.f13863a = i10;
        if (w0Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f13864b = w0Var;
    }

    @Override // androidx.camera.core.w0.b
    public final int a() {
        return this.f13863a;
    }

    @Override // androidx.camera.core.w0.b
    public final w0 b() {
        return this.f13864b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0.b)) {
            return false;
        }
        w0.b bVar = (w0.b) obj;
        return this.f13863a == bVar.a() && this.f13864b.equals(bVar.b());
    }

    public final int hashCode() {
        return ((this.f13863a ^ 1000003) * 1000003) ^ this.f13864b.hashCode();
    }

    public final String toString() {
        return "Event{eventCode=" + this.f13863a + ", surfaceOutput=" + this.f13864b + "}";
    }
}
