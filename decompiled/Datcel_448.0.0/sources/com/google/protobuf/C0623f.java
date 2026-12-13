package com.google.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: com.google.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0623f extends C0625h {
    private static final long serialVersionUID = 1;

    /* renamed from: e, reason: collision with root package name */
    public final int f11346e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11347f;

    public C0623f(byte[] bArr, int i9, int i10) {
        super(bArr);
        AbstractC0626i.v(i9, i9 + i10, bArr.length);
        this.f11346e = i9;
        this.f11347f = i10;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.C0625h, com.google.protobuf.AbstractC0626i
    public final byte i(int i9) {
        int i10 = this.f11347f;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.f11358d[this.f11346e + i9];
        }
        if (i9 < 0) {
            throw new ArrayIndexOutOfBoundsException(h.e.i(i9, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(U4.e.f("Index > length: ", i9, i10, ", "));
    }

    @Override // com.google.protobuf.C0625h, com.google.protobuf.AbstractC0626i
    public final int size() {
        return this.f11347f;
    }

    public Object writeReplace() {
        byte[] bArr;
        int i9 = this.f11347f;
        if (i9 == 0) {
            bArr = D.f11275b;
        } else {
            byte[] bArr2 = new byte[i9];
            System.arraycopy(this.f11358d, this.f11346e, bArr2, 0, i9);
            bArr = bArr2;
        }
        return new C0625h(bArr);
    }

    @Override // com.google.protobuf.C0625h, com.google.protobuf.AbstractC0626i
    public final byte x(int i9) {
        return this.f11358d[this.f11346e + i9];
    }

    @Override // com.google.protobuf.C0625h
    public final int y() {
        return this.f11346e;
    }
}
