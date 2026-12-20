package N;

import androidx.camera.core.InterfaceC1414b0;

/* JADX INFO: renamed from: N.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0902h extends H.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f4797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1414b0 f4798b;

    public C0902h(I i10, InterfaceC1414b0 interfaceC1414b0) {
        if (i10 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f4797a = i10;
        if (interfaceC1414b0 == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f4798b = interfaceC1414b0;
    }

    @Override // N.H.b
    public final InterfaceC1414b0 a() {
        return this.f4798b;
    }

    @Override // N.H.b
    public final I b() {
        return this.f4797a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof H.b)) {
            return false;
        }
        H.b bVar = (H.b) obj;
        return this.f4797a.equals(bVar.b()) && this.f4798b.equals(bVar.a());
    }

    public final int hashCode() {
        return ((this.f4797a.hashCode() ^ 1000003) * 1000003) ^ this.f4798b.hashCode();
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.f4797a + ", imageProxy=" + this.f4798b + "}";
    }
}
