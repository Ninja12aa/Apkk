package S3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends n {

    /* renamed from: H, reason: collision with root package name */
    public final U3.o f4069H = new U3.o(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof q) || !((q) obj).f4069H.equals(this.f4069H)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4069H.hashCode();
    }
}
