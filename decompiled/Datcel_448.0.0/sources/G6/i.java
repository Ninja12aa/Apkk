package G6;

import com.google.protobuf.InterfaceC0641y;

/* loaded from: classes.dex */
public enum i implements InterfaceC0641y {
    Barcode(0),
    Cancelled(1),
    Error(2),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f2472a;

    i(int i9) {
        this.f2472a = i9;
    }

    @Override // com.google.protobuf.InterfaceC0641y
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f2472a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
