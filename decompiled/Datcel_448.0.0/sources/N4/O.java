package N4;

import com.google.crypto.tink.shaded.protobuf.InterfaceC0609z;

/* loaded from: classes.dex */
public enum O implements InterfaceC0609z {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f4726a;

    O(int i9) {
        this.f4726a = i9;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f4726a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
