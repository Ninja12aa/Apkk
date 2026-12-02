package androidx.datastore.preferences.protobuf;

import B.AbstractC0025m0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0683f extends C0684g {

    /* renamed from: X, reason: collision with root package name */
    public final int f5900X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f5901Y;

    public C0683f(byte[] bArr, int i6, int i7) {
        super(bArr);
        C0684g.e(i6, i6 + i7, bArr.length);
        this.f5900X = i6;
        this.f5901Y = i7;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.C0684g
    public final byte d(int i6) {
        int i7 = this.f5901Y;
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.i(i6, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "Index > length: ", ", "));
        }
        return this.f5908L[this.f5900X + i6];
    }

    @Override // androidx.datastore.preferences.protobuf.C0684g
    public final void g(byte[] bArr, int i6) {
        System.arraycopy(this.f5908L, this.f5900X, bArr, 0, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.C0684g
    public final int h() {
        return this.f5900X;
    }

    @Override // androidx.datastore.preferences.protobuf.C0684g
    public final byte i(int i6) {
        return this.f5908L[this.f5900X + i6];
    }

    @Override // androidx.datastore.preferences.protobuf.C0684g
    public final int size() {
        return this.f5901Y;
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = D.f5837b;
        } else {
            byte[] bArr2 = new byte[size];
            g(bArr2, size);
            bArr = bArr2;
        }
        return new C0684g(bArr);
    }
}
