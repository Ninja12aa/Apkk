package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1220c implements InterfaceC1245o0 {
    protected int memoizedHashCode;

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC1218b.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(AbstractC1236k abstractC1236k) {
        if (!abstractC1236k.j()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public final String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract int getSerializedSize(A0 a02);

    public H0 newUninitializedMessageException() {
        return new H0();
    }

    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC1251s.f8409d;
            C1246p c1246p = new C1246p(bArr, serializedSize);
            writeTo(c1246p);
            if (c1246p.b0() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e6) {
            throw new RuntimeException(a("byte array"), e6);
        }
    }

    public AbstractC1236k toByteString() {
        try {
            int serializedSize = getSerializedSize();
            C1234j c1234j = AbstractC1236k.f8359T;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC1251s.f8409d;
            C1246p c1246p = new C1246p(bArr, serializedSize);
            writeTo(c1246p);
            if (c1246p.b0() == 0) {
                return new C1234j(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e6) {
            throw new RuntimeException(a("ByteString"), e6);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        int E5 = AbstractC1251s.E(serializedSize) + serializedSize;
        if (E5 > 4096) {
            E5 = 4096;
        }
        r rVar = new r(outputStream, E5);
        rVar.Y(serializedSize);
        writeTo(rVar);
        if (rVar.f8393h > 0) {
            rVar.g0();
        }
    }

    public void writeTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        Logger logger = AbstractC1251s.f8409d;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        r rVar = new r(outputStream, serializedSize);
        writeTo(rVar);
        if (rVar.f8393h > 0) {
            rVar.g0();
        }
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC1218b.addAll((Iterable) iterable, (List) list);
    }
}
