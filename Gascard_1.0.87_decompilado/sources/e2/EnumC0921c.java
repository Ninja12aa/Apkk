package e2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0921c implements D3.d {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);

    private final int number_;

    EnumC0921c(int i6) {
        this.number_ = i6;
    }

    @Override // D3.d
    public final int a() {
        return this.number_;
    }
}
