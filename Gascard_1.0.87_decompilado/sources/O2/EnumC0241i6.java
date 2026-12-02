package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.i6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0241i6 implements InterfaceC0324r0 {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);

    private final int zzf;

    EnumC0241i6(int i6) {
        this.zzf = i6;
    }

    @Override // O2.InterfaceC0324r0
    public final int a() {
        return this.zzf;
    }
}
