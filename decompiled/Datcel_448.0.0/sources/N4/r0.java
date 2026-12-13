package N4;

import com.google.crypto.tink.shaded.protobuf.InterfaceC0609z;

/* loaded from: classes.dex */
public enum r0 implements InterfaceC0609z {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f4749a;

    r0(int i9) {
        this.f4749a = i9;
    }

    public static r0 a(int i9) {
        if (i9 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i9 == 1) {
            return TINK;
        }
        if (i9 == 2) {
            return LEGACY;
        }
        if (i9 == 3) {
            return RAW;
        }
        if (i9 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f4749a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
