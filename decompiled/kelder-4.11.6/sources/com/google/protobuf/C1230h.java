package com.google.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: com.google.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1230h extends C1234j {
    private static final long serialVersionUID = 1;

    /* renamed from: W, reason: collision with root package name */
    public final int f8349W;

    /* renamed from: X, reason: collision with root package name */
    public final int f8350X;

    public C1230h(byte[] bArr, int i5, int i6) {
        super(bArr);
        AbstractC1236k.b(i5, i5 + i6, bArr.length);
        this.f8349W = i5;
        this.f8350X = i6;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.C1234j, com.google.protobuf.AbstractC1236k
    public final byte a(int i5) {
        int i6 = this.f8350X;
        if (((i6 - (i5 + 1)) | i5) >= 0) {
            return this.f8356V[this.f8349W + i5];
        }
        if (i5 < 0) {
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.a.l(i5, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "Index > length: ", ", "));
    }

    @Override // com.google.protobuf.C1234j, com.google.protobuf.AbstractC1236k
    public final byte i(int i5) {
        return this.f8356V[this.f8349W + i5];
    }

    @Override // com.google.protobuf.C1234j, com.google.protobuf.AbstractC1236k
    public final int size() {
        return this.f8350X;
    }

    @Override // com.google.protobuf.C1234j
    public final int t() {
        return this.f8349W;
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = V.f8301b;
        } else {
            byte[] bArr2 = new byte[size];
            System.arraycopy(this.f8356V, this.f8349W, bArr2, 0, size);
            bArr = bArr2;
        }
        return new C1234j(bArr);
    }
}
