package c5;

/* loaded from: classes.dex */
public final class G implements P {

    /* renamed from: S, reason: collision with root package name */
    public final boolean f6564S;

    public G(boolean z2) {
        this.f6564S = z2;
    }

    @Override // c5.P
    public final boolean a() {
        return this.f6564S;
    }

    @Override // c5.P
    public final d0 c() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f6564S ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
