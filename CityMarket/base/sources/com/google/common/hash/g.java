package com.google.common.hash;

import com.google.common.base.z;
import java.io.Serializable;

/* JADX INFO: compiled from: HashCode.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f20912a = "0123456789abcdef".toCharArray();

    /* JADX INFO: compiled from: HashCode.java */
    public static final class a extends g implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f20913b;

        public a(byte[] bArr) {
            bArr.getClass();
            this.f20913b = bArr;
        }

        @Override // com.google.common.hash.g
        public final byte[] a() {
            return (byte[]) this.f20913b.clone();
        }

        @Override // com.google.common.hash.g
        public final int b() {
            byte[] bArr = this.f20913b;
            boolean z10 = bArr.length >= 4;
            int length = bArr.length;
            if (z10) {
                return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
            }
            throw new IllegalStateException(z.a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }

        @Override // com.google.common.hash.g
        public final long c() {
            byte[] bArr = this.f20913b;
            boolean z10 = bArr.length >= 8;
            int length = bArr.length;
            if (!z10) {
                throw new IllegalStateException(z.a("HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", Integer.valueOf(length)));
            }
            long j10 = bArr[0] & 255;
            for (int i10 = 1; i10 < Math.min(bArr.length, 8); i10++) {
                j10 |= (((long) bArr[i10]) & 255) << (i10 * 8);
            }
            return j10;
        }

        @Override // com.google.common.hash.g
        public final int d() {
            return this.f20913b.length * 8;
        }

        @Override // com.google.common.hash.g
        public final boolean e(g gVar) {
            byte[] bArr = this.f20913b;
            if (bArr.length != gVar.f().length) {
                return false;
            }
            boolean z10 = true;
            for (int i10 = 0; i10 < bArr.length; i10++) {
                z10 &= bArr[i10] == gVar.f()[i10];
            }
            return z10;
        }

        @Override // com.google.common.hash.g
        public final byte[] f() {
            return this.f20913b;
        }
    }

    /* JADX INFO: compiled from: HashCode.java */
    public static final class b extends g implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20914b;

        public b(int i10) {
            this.f20914b = i10;
        }

        @Override // com.google.common.hash.g
        public final byte[] a() {
            int i10 = this.f20914b;
            return new byte[]{(byte) i10, (byte) (i10 >> 8), (byte) (i10 >> 16), (byte) (i10 >> 24)};
        }

        @Override // com.google.common.hash.g
        public final int b() {
            return this.f20914b;
        }

        @Override // com.google.common.hash.g
        public final long c() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.g
        public final int d() {
            return 32;
        }

        @Override // com.google.common.hash.g
        public final boolean e(g gVar) {
            return this.f20914b == gVar.b();
        }
    }

    /* JADX INFO: compiled from: HashCode.java */
    public static final class c extends g implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20915b;

        public c(long j10) {
            this.f20915b = j10;
        }

        @Override // com.google.common.hash.g
        public final byte[] a() {
            long j10 = this.f20915b;
            return new byte[]{(byte) j10, (byte) (j10 >> 8), (byte) (j10 >> 16), (byte) (j10 >> 24), (byte) (j10 >> 32), (byte) (j10 >> 40), (byte) (j10 >> 48), (byte) (j10 >> 56)};
        }

        @Override // com.google.common.hash.g
        public final int b() {
            return (int) this.f20915b;
        }

        @Override // com.google.common.hash.g
        public final long c() {
            return this.f20915b;
        }

        @Override // com.google.common.hash.g
        public final int d() {
            return 64;
        }

        @Override // com.google.common.hash.g
        public final boolean e(g gVar) {
            return this.f20915b == gVar.c();
        }
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract long c();

    public abstract int d();

    public abstract boolean e(g gVar);

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return d() == gVar.d() && e(gVar);
    }

    public byte[] f() {
        return a();
    }

    public final int hashCode() {
        if (d() >= 32) {
            return b();
        }
        byte[] bArrF = f();
        int i10 = bArrF[0] & 255;
        for (int i11 = 1; i11 < bArrF.length; i11++) {
            i10 |= (bArrF[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] bArrF = f();
        StringBuilder sb2 = new StringBuilder(bArrF.length * 2);
        for (byte b10 : bArrF) {
            char[] cArr = f20912a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}
