package W2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: W2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0644c extends C0645d {

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ int f4830Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0644c(int i6) {
        super(0, null, null);
        this.f4830Q = i6;
        switch (i6) {
            case 1:
                super(2, null, null);
                return;
            case 2:
                super(1, null, null);
                return;
            default:
                return;
        }
    }

    @Override // W2.C0645d
    public final String toString() {
        switch (this.f4830Q) {
            case 0:
                return "[ButtCap]";
            case 1:
                return "[RoundCap]";
            default:
                return "[SquareCap]";
        }
    }
}
