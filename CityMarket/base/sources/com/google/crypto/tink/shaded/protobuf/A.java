package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: InvalidProtocolBufferException.java */
/* JADX INFO: loaded from: classes.dex */
public class A extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21161a;

    /* JADX INFO: compiled from: InvalidProtocolBufferException.java */
    public static class a extends A {
        public a(String str) {
            super(str);
        }
    }

    public A(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public A(Exception exc) {
        super(exc.getMessage(), exc);
    }

    public A(String str) {
        super(str);
    }

    public A(String str, IOException iOException) {
        super(str, iOException);
    }

    public A(String str, Exception exc) {
        super(str, exc);
    }

    public static A a() {
        return new A("Protocol message contained an invalid tag (zero).");
    }

    public static A b() {
        return new A("Protocol message had invalid UTF-8.");
    }

    public static a c() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static A d() {
        return new A("CodedInputStream encountered a malformed varint.");
    }

    public static A e() {
        return new A("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static A f() {
        return new A("Failed to parse the message.");
    }

    public static A g() {
        return new A("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
