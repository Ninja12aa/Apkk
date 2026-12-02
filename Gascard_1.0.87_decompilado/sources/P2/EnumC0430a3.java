package P2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.a3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0430a3 implements InterfaceC0432b {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);

    private final int zzl;

    EnumC0430a3(int i6) {
        this.zzl = i6;
    }

    @Override // P2.InterfaceC0432b
    public final int a() {
        return this.zzl;
    }
}
