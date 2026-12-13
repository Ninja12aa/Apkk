package Q7;

/* loaded from: classes.dex */
public final class Q implements InterfaceC0216b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5534a;

    public Q(boolean z8) {
        this.f5534a = z8;
    }

    @Override // Q7.InterfaceC0216b0
    public final v0 d() {
        return null;
    }

    @Override // Q7.InterfaceC0216b0
    public final boolean isActive() {
        return this.f5534a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f5534a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
