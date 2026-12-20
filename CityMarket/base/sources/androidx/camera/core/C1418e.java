package androidx.camera.core;

/* JADX INFO: renamed from: androidx.camera.core.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1418e extends CameraState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraState.Type f13603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraState.a f13604b;

    public C1418e(CameraState.Type type, CameraState.a aVar) {
        if (type == null) {
            throw new NullPointerException("Null type");
        }
        this.f13603a = type;
        this.f13604b = aVar;
    }

    @Override // androidx.camera.core.CameraState
    public final CameraState.a a() {
        return this.f13604b;
    }

    @Override // androidx.camera.core.CameraState
    public final CameraState.Type b() {
        return this.f13603a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState)) {
            return false;
        }
        CameraState cameraState = (CameraState) obj;
        if (this.f13603a.equals(cameraState.b())) {
            CameraState.a aVar = this.f13604b;
            if (aVar == null) {
                if (cameraState.a() == null) {
                    return true;
                }
            } else if (aVar.equals(cameraState.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f13603a.hashCode() ^ 1000003) * 1000003;
        CameraState.a aVar = this.f13604b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "CameraState{type=" + this.f13603a + ", error=" + this.f13604b + "}";
    }
}
