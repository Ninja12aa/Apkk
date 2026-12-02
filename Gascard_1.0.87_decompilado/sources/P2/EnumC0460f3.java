package P2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.f3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0460f3 implements InterfaceC0432b {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int zzh;

    EnumC0460f3(int i6) {
        this.zzh = i6;
    }

    @Override // P2.InterfaceC0432b
    public final int a() {
        return this.zzh;
    }
}
