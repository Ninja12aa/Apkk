package Y2;

/* renamed from: Y2.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0461k5 implements H {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    /* JADX INFO: Fake field, exist only in values array */
    JPEG(8),
    BITMAP(4),
    /* JADX INFO: Fake field, exist only in values array */
    CM_SAMPLE_BUFFER_REF(5),
    /* JADX INFO: Fake field, exist only in values array */
    UI_IMAGE(6),
    /* JADX INFO: Fake field, exist only in values array */
    CV_PIXEL_BUFFER_REF(9);


    /* renamed from: S, reason: collision with root package name */
    public final int f4783S;

    EnumC0461k5(int i5) {
        this.f4783S = i5;
    }

    @Override // Y2.H
    public final int zza() {
        return this.f4783S;
    }
}
