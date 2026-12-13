package G6;

import com.google.protobuf.InterfaceC0641y;

/* loaded from: classes.dex */
public enum e implements InterfaceC0641y {
    unknown(0),
    aztec(1),
    code39(2),
    code93(3),
    ean8(4),
    ean13(5),
    code128(6),
    dataMatrix(7),
    qr(8),
    interleaved2of5(9),
    upce(10),
    pdf417(11),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f2465a;

    e(int i9) {
        this.f2465a = i9;
    }

    @Override // com.google.protobuf.InterfaceC0641y
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f2465a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
