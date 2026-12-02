package O2;

import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.t6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0350t6 implements InterfaceC0324r0 {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(RecognitionOptions.ITF),
    FORMAT_QR_CODE(RecognitionOptions.QR_CODE),
    FORMAT_UPC_A(RecognitionOptions.UPC_A),
    FORMAT_UPC_E(RecognitionOptions.UPC_E),
    FORMAT_PDF417(RecognitionOptions.PDF417),
    FORMAT_AZTEC(RecognitionOptions.AZTEC);

    private final int zzp;

    EnumC0350t6(int i6) {
        this.zzp = i6;
    }

    @Override // O2.InterfaceC0324r0
    public final int a() {
        return this.zzp;
    }
}
