package com.google.crypto.tink.shaded.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: com.google.crypto.tink.shaded.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0591g extends C0592h {
    private static final long serialVersionUID = 1;

    /* renamed from: e, reason: collision with root package name */
    public final int f10859e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10860f;

    public C0591g(byte[] bArr, int i9, int i10) {
        super(bArr);
        AbstractC0593i.v(i9, i9 + i10, bArr.length);
        this.f10859e = i9;
        this.f10860f = i10;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0592h
    public final byte A(int i9) {
        return this.f10867d[this.f10859e + i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0592h, com.google.crypto.tink.shaded.protobuf.AbstractC0593i
    public final byte i(int i9) {
        int i10 = this.f10860f;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.f10867d[this.f10859e + i9];
        }
        if (i9 < 0) {
            throw new ArrayIndexOutOfBoundsException(h.e.i(i9, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(U4.e.f("Index > length: ", i9, i10, ", "));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0592h, com.google.crypto.tink.shaded.protobuf.AbstractC0593i
    public final int size() {
        return this.f10860f;
    }

    public Object writeReplace() {
        return new C0592h(y());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0592h, com.google.crypto.tink.shaded.protobuf.AbstractC0593i
    public final void x(byte[] bArr, int i9) {
        System.arraycopy(this.f10867d, this.f10859e, bArr, 0, i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0592h
    public final int z() {
        return this.f10859e;
    }
}
