package N;

import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.U;

/* JADX INFO: renamed from: N.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_DngImage2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0897c extends t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1414b0 f4784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U.h f4786c;

    public C0897c(InterfaceC1414b0 interfaceC1414b0, int i10, U.h hVar) {
        if (interfaceC1414b0 == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f4784a = interfaceC1414b0;
        this.f4785b = i10;
        if (hVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f4786c = hVar;
    }

    @Override // N.t.a
    public final InterfaceC1414b0 a() {
        return this.f4784a;
    }

    @Override // N.t.a
    public final U.h b() {
        return this.f4786c;
    }

    @Override // N.t.a
    public final int c() {
        return this.f4785b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t.a)) {
            return false;
        }
        t.a aVar = (t.a) obj;
        return this.f4784a.equals(aVar.a()) && this.f4785b == aVar.c() && this.f4786c.equals(aVar.b());
    }

    public final int hashCode() {
        return ((((this.f4784a.hashCode() ^ 1000003) * 1000003) ^ this.f4785b) * 1000003) ^ this.f4786c.hashCode();
    }

    public final String toString() {
        return "In{imageProxy=" + this.f4784a + ", rotationDegrees=" + this.f4785b + ", outputFileOptions=" + this.f4786c + "}";
    }
}
