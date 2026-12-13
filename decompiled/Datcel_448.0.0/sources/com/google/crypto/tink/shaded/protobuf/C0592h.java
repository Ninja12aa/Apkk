package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0368d;
import java.util.Iterator;

/* renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0592h extends AbstractC0593i {
    private static final long serialVersionUID = 1;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10867d;

    public C0592h(byte[] bArr) {
        this.f10870a = 0;
        bArr.getClass();
        this.f10867d = bArr;
    }

    public byte A(int i9) {
        return this.f10867d[i9];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0593i) || size() != ((AbstractC0593i) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0592h)) {
            return obj.equals(this);
        }
        C0592h c0592h = (C0592h) obj;
        int i9 = this.f10870a;
        int i10 = c0592h.f10870a;
        if (i9 != 0 && i10 != 0 && i9 != i10) {
            return false;
        }
        int size = size();
        if (size > c0592h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0592h.size()) {
            StringBuilder k2 = U4.e.k("Ran off end of other: 0, ", size, ", ");
            k2.append(c0592h.size());
            throw new IllegalArgumentException(k2.toString());
        }
        int z8 = z() + size;
        int z9 = z();
        int z10 = c0592h.z();
        while (z9 < z8) {
            if (this.f10867d[z9] != c0592h.f10867d[z10]) {
                return false;
            }
            z9++;
            z10++;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0593i
    public byte i(int i9) {
        return this.f10867d[i9];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0368d(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0593i
    public int size() {
        return this.f10867d.length;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0593i
    public void x(byte[] bArr, int i9) {
        System.arraycopy(this.f10867d, 0, bArr, 0, i9);
    }

    public int z() {
        return 0;
    }
}
