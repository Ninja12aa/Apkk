package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: InvalidProtocolBufferException.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f32485a;

    public j(String str) {
        super(str);
        this.f32485a = null;
    }

    public static j a() {
        return new j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
