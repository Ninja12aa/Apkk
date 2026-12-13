package androidx.datastore.preferences.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0370f extends C0372h {
    private static final long serialVersionUID = 1;

    /* renamed from: e, reason: collision with root package name */
    public final int f8952e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8953f;

    public C0370f(byte[] bArr, int i9, int i10) {
        super(bArr);
        AbstractC0373i.v(i9, i9 + i10, bArr.length);
        this.f8952e = i9;
        this.f8953f = i10;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.C0372h, androidx.datastore.preferences.protobuf.AbstractC0373i
    public final byte i(int i9) {
        int i10 = this.f8953f;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.f8954d[this.f8952e + i9];
        }
        if (i9 < 0) {
            throw new ArrayIndexOutOfBoundsException(h.e.i(i9, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(U4.e.f("Index > length: ", i9, i10, ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C0372h, androidx.datastore.preferences.protobuf.AbstractC0373i
    public final int size() {
        return this.f8953f;
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = AbstractC0389z.f9031b;
        } else {
            byte[] bArr2 = new byte[size];
            x(bArr2, size);
            bArr = bArr2;
        }
        return new C0372h(bArr);
    }

    @Override // androidx.datastore.preferences.protobuf.C0372h, androidx.datastore.preferences.protobuf.AbstractC0373i
    public final void x(byte[] bArr, int i9) {
        System.arraycopy(this.f8954d, this.f8952e, bArr, 0, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.C0372h, androidx.datastore.preferences.protobuf.AbstractC0373i
    public final byte y(int i9) {
        return this.f8954d[this.f8952e + i9];
    }

    @Override // androidx.datastore.preferences.protobuf.C0372h
    public final int z() {
        return this.f8952e;
    }
}
