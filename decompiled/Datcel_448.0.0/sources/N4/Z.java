package N4;

import com.google.crypto.tink.shaded.protobuf.InterfaceC0609z;

/* loaded from: classes.dex */
public enum Z implements InterfaceC0609z {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f4741a;

    Z(int i9) {
        this.f4741a = i9;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f4741a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
