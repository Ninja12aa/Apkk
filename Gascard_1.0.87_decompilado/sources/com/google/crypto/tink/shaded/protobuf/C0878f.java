package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0878f extends C0879g {

    /* renamed from: X, reason: collision with root package name */
    public final int f7007X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f7008Y;

    public C0878f(byte[] bArr, int i6, int i7) {
        super(bArr);
        AbstractC0880h.e(i6, i6 + i7, bArr.length);
        this.f7007X = i6;
        this.f7008Y = i7;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0879g, com.google.crypto.tink.shaded.protobuf.AbstractC0880h
    public final byte d(int i6) {
        int i7 = this.f7008Y;
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.i(i6, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "Index > length: ", ", "));
        }
        return this.f7012Q[this.f7007X + i6];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0879g, com.google.crypto.tink.shaded.protobuf.AbstractC0880h
    public final void g(byte[] bArr, int i6) {
        System.arraycopy(this.f7012Q, this.f7007X, bArr, 0, i6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0879g
    public final int i() {
        return this.f7007X;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0879g
    public final byte j(int i6) {
        return this.f7012Q[this.f7007X + i6];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0879g, com.google.crypto.tink.shaded.protobuf.AbstractC0880h
    public final int size() {
        return this.f7008Y;
    }

    public Object writeReplace() {
        return new C0879g(h());
    }
}
