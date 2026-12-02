package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.s8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0342s8 implements InterfaceC0324r0 {
    UNRECOGNIZED(0),
    CODE_128(1),
    CODE_39(2),
    CODE_93(3),
    CODABAR(4),
    DATA_MATRIX(5),
    EAN_13(6),
    EAN_8(7),
    ITF(8),
    QR_CODE(9),
    UPC_A(10),
    UPC_E(11),
    PDF417(12),
    AZTEC(13),
    DATABAR(14),
    TEZ_CODE(16);

    private final int zzr;

    EnumC0342s8(int i6) {
        this.zzr = i6;
    }

    @Override // O2.InterfaceC0324r0
    public final int a() {
        return this.zzr;
    }
}
