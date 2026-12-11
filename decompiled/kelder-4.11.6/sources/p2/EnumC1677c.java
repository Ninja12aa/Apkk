package p2;

import com.google.firebase.encoders.proto.ProtoEnum;

/* renamed from: p2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1677c implements ProtoEnum {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);


    /* renamed from: S, reason: collision with root package name */
    public final int f11499S;

    EnumC1677c(int i5) {
        this.f11499S = i5;
    }

    @Override // com.google.firebase.encoders.proto.ProtoEnum
    public final int getNumber() {
        return this.f11499S;
    }
}
