package com.google.protobuf;

import java.nio.charset.Charset;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1234j extends AbstractC1232i {
    private static final long serialVersionUID = 1;

    /* renamed from: V, reason: collision with root package name */
    public final byte[] f8356V;

    public C1234j(byte[] bArr) {
        this.f8361S = 0;
        bArr.getClass();
        this.f8356V = bArr;
    }

    @Override // com.google.protobuf.AbstractC1236k
    public byte a(int i5) {
        return this.f8356V[i5];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1236k) || size() != ((AbstractC1236k) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C1234j)) {
            return obj.equals(this);
        }
        C1234j c1234j = (C1234j) obj;
        int i5 = this.f8361S;
        int i6 = c1234j.f8361S;
        if (i5 != 0 && i6 != 0 && i5 != i6) {
            return false;
        }
        int size = size();
        if (size > c1234j.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c1234j.size()) {
            StringBuilder g2 = AbstractC1781v.g(size, "Ran off end of other: 0, ", ", ");
            g2.append(c1234j.size());
            throw new IllegalArgumentException(g2.toString());
        }
        int t3 = t() + size;
        int t6 = t();
        int t7 = c1234j.t();
        while (t6 < t3) {
            if (this.f8356V[t6] != c1234j.f8356V[t7]) {
                return false;
            }
            t6++;
            t7++;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1236k
    public byte i(int i5) {
        return this.f8356V[i5];
    }

    @Override // com.google.protobuf.AbstractC1236k
    public final boolean j() {
        int t3 = t();
        return U0.f8299a.t(this.f8356V, t3, size() + t3);
    }

    @Override // com.google.protobuf.AbstractC1236k
    public final AbstractC1244o l() {
        return AbstractC1244o.f(this.f8356V, t(), size(), true);
    }

    @Override // com.google.protobuf.AbstractC1236k
    public final int o(int i5, int i6) {
        int t3 = t();
        Charset charset = V.f8300a;
        for (int i7 = t3; i7 < t3 + i6; i7++) {
            i5 = (i5 * 31) + this.f8356V[i7];
        }
        return i5;
    }

    @Override // com.google.protobuf.AbstractC1236k
    public final AbstractC1236k p(int i5) {
        int b2 = AbstractC1236k.b(0, i5, size());
        if (b2 == 0) {
            return AbstractC1236k.f8359T;
        }
        return new C1230h(this.f8356V, t(), b2);
    }

    @Override // com.google.protobuf.AbstractC1236k
    public final String q(Charset charset) {
        return new String(this.f8356V, t(), size(), charset);
    }

    @Override // com.google.protobuf.AbstractC1236k
    public final void s(AbstractC1251s abstractC1251s) {
        abstractC1251s.y(this.f8356V, t(), size());
    }

    @Override // com.google.protobuf.AbstractC1236k
    public int size() {
        return this.f8356V.length;
    }

    public int t() {
        return 0;
    }
}
