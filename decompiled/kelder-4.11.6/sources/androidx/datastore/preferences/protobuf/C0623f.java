package androidx.datastore.preferences.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0623f extends C0625h {
    private static final long serialVersionUID = 1;

    /* renamed from: W, reason: collision with root package name */
    public final int f5728W;

    /* renamed from: X, reason: collision with root package name */
    public final int f5729X;

    public C0623f(byte[] bArr, int i5, int i6) {
        super(bArr);
        AbstractC0626i.b(i5, i5 + i6, bArr.length);
        this.f5728W = i5;
        this.f5729X = i6;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.C0625h, androidx.datastore.preferences.protobuf.AbstractC0626i
    public final byte a(int i5) {
        int i6 = this.f5729X;
        if (((i6 - (i5 + 1)) | i5) >= 0) {
            return this.f5736V[this.f5728W + i5];
        }
        if (i5 < 0) {
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.a.l(i5, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "Index > length: ", ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C0625h, androidx.datastore.preferences.protobuf.AbstractC0626i
    public final void f(byte[] bArr, int i5) {
        System.arraycopy(this.f5736V, this.f5728W, bArr, 0, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.C0625h, androidx.datastore.preferences.protobuf.AbstractC0626i
    public final byte i(int i5) {
        return this.f5736V[this.f5728W + i5];
    }

    @Override // androidx.datastore.preferences.protobuf.C0625h
    public final int j() {
        return this.f5728W;
    }

    @Override // androidx.datastore.preferences.protobuf.C0625h, androidx.datastore.preferences.protobuf.AbstractC0626i
    public final int size() {
        return this.f5729X;
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = A.f5645b;
        } else {
            byte[] bArr2 = new byte[size];
            f(bArr2, size);
            bArr = bArr2;
        }
        return new C0625h(bArr);
    }
}
