package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes.dex */
public class X extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: S, reason: collision with root package name */
    public boolean f8302S;

    public static X a() {
        return new X("Protocol message contained an invalid tag (zero).");
    }

    public static X b() {
        return new X("Protocol message had invalid UTF-8.");
    }

    public static W c() {
        return new W("Protocol message tag had invalid wire type.");
    }

    public static X d() {
        return new X("CodedInputStream encountered a malformed varint.");
    }

    public static X e() {
        return new X("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static X f() {
        return new X("Failed to parse the message.");
    }

    public static X g() {
        return new X("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
