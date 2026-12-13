package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* loaded from: classes.dex */
public class B extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: a, reason: collision with root package name */
    public boolean f8864a;

    public static B a() {
        return new B("Protocol message had invalid UTF-8.");
    }

    public static A b() {
        return new A("Protocol message tag had invalid wire type.");
    }

    public static B c() {
        return new B("CodedInputStream encountered a malformed varint.");
    }

    public static B d() {
        return new B("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static B e() {
        return new B("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
