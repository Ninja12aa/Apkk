package e3;

/* renamed from: e3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1309d extends C1310e {

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ int f8641V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1309d(int i5) {
        super(0, null, null);
        this.f8641V = i5;
        switch (i5) {
            case 1:
                super(2, null, null);
                break;
            case 2:
                super(1, null, null);
                break;
            default:
                break;
        }
    }

    @Override // e3.C1310e
    public final String toString() {
        switch (this.f8641V) {
            case 0:
                return "[ButtCap]";
            case 1:
                return "[RoundCap]";
            default:
                return "[SquareCap]";
        }
    }
}
