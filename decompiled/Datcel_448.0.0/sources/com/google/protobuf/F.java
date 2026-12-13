package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes.dex */
public class F extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11292a = 0;
    private static final long serialVersionUID = -1616151763072450476L;

    public static F a() {
        return new F("Protocol message had invalid UTF-8.");
    }

    public static F b() {
        return new F("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static F c() {
        return new F("Failed to parse the message.");
    }

    public static F d() {
        return new F("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
