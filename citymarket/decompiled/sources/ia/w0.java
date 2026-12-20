package ia;

/* loaded from: classes3.dex */
final class w0 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f29450a;

    public w0(boolean z10) {
        this.f29450a = z10;
    }

    @Override // ia.f1
    public u1 e() {
        return null;
    }

    @Override // ia.f1
    public boolean isActive() {
        return this.f29450a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
