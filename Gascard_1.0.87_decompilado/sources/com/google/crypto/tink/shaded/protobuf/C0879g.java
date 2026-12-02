package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import androidx.datastore.preferences.protobuf.C0681d;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0879g extends AbstractC0880h {

    /* renamed from: Q, reason: collision with root package name */
    public final byte[] f7012Q;

    public C0879g(byte[] bArr) {
        this.f7019H = 0;
        bArr.getClass();
        this.f7012Q = bArr;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0880h
    public byte d(int i6) {
        return this.f7012Q[i6];
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof AbstractC0880h) && size() == ((AbstractC0880h) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof C0879g) {
                        C0879g c0879g = (C0879g) obj;
                        int i6 = this.f7019H;
                        int i7 = c0879g.f7019H;
                        if (i6 == 0 || i7 == 0 || i6 == i7) {
                            int size = size();
                            if (size <= c0879g.size()) {
                                if (size <= c0879g.size()) {
                                    byte[] bArr = c0879g.f7012Q;
                                    int i8 = i() + size;
                                    int i9 = i();
                                    int i10 = c0879g.i();
                                    while (i9 < i8) {
                                        if (this.f7012Q[i9] != bArr[i10]) {
                                            return false;
                                        }
                                        i9++;
                                        i10++;
                                    }
                                    return true;
                                }
                                StringBuilder p6 = AbstractC0025m0.p("Ran off end of other: 0, ", size, ", ");
                                p6.append(c0879g.size());
                                throw new IllegalArgumentException(p6.toString());
                            }
                            throw new IllegalArgumentException("Length too large: " + size + size());
                        }
                        return false;
                    }
                    return obj.equals(this);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0880h
    public void g(byte[] bArr, int i6) {
        System.arraycopy(this.f7012Q, 0, bArr, 0, i6);
    }

    public int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0681d(this);
    }

    public byte j(int i6) {
        return this.f7012Q[i6];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0880h
    public int size() {
        return this.f7012Q.length;
    }
}
