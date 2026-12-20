package com.google.common.hash;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Murmur3_128HashFunction.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends b implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f20917b = new n(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20918a;

    /* JADX INFO: compiled from: Murmur3_128HashFunction.java */
    public static final class a extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f20919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f20920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20921f;

        public a(int i10) {
            super(16);
            long j10 = i10;
            this.f20919d = j10;
            this.f20920e = j10;
            this.f20921f = 0;
        }

        @Override // com.google.common.hash.d
        public final g.a k() {
            long j10 = this.f20919d;
            long j11 = this.f20921f;
            long j12 = j10 ^ j11;
            long j13 = j11 ^ this.f20920e;
            long j14 = j12 + j13;
            long j15 = j13 + j14;
            long j16 = (j14 ^ (j14 >>> 33)) * (-49064778989728563L);
            long j17 = (j16 ^ (j16 >>> 33)) * (-4265267296055464877L);
            long j18 = (j15 ^ (j15 >>> 33)) * (-49064778989728563L);
            long j19 = (j18 ^ (j18 >>> 33)) * (-4265267296055464877L);
            long j20 = j19 ^ (j19 >>> 33);
            long j21 = (j17 ^ (j17 >>> 33)) + j20;
            this.f20919d = j21;
            this.f20920e = j20 + j21;
            byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f20919d).putLong(this.f20920e).array();
            char[] cArr = g.f20912a;
            return new g.a(bArrArray);
        }

        @Override // com.google.common.hash.d
        public final void n(ByteBuffer byteBuffer) {
            long j10 = byteBuffer.getLong();
            long j11 = byteBuffer.getLong();
            long jRotateLeft = (Long.rotateLeft(j10 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
            this.f20919d = jRotateLeft;
            long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
            long j12 = this.f20920e;
            this.f20919d = ((jRotateLeft2 + j12) * 5) + 1390208809;
            long jRotateLeft3 = (Long.rotateLeft(j11 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j12;
            this.f20920e = jRotateLeft3;
            this.f20920e = ((Long.rotateLeft(jRotateLeft3, 31) + this.f20919d) * 5) + 944331445;
            this.f20921f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.d
        public final void o(ByteBuffer byteBuffer) {
            long j10;
            long j11;
            long j12;
            long j13;
            long j14;
            long j15;
            long j16;
            this.f20921f = byteBuffer.remaining() + this.f20921f;
            long j17 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    j10 = 0;
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 2:
                    j11 = 0;
                    j10 = j11 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 3:
                    j12 = 0;
                    j11 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 4:
                    j13 = 0;
                    j12 = j13 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                    j11 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 5:
                    j14 = 0;
                    j13 = j14 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                    j12 = j13 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                    j11 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 6:
                    j15 = 0;
                    j14 = (((long) (byteBuffer.get(5) & 255)) << 40) ^ j15;
                    j13 = j14 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                    j12 = j13 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                    j11 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 7:
                    j15 = ((long) (byteBuffer.get(6) & 255)) << 48;
                    j14 = (((long) (byteBuffer.get(5) & 255)) << 40) ^ j15;
                    j13 = j14 ^ (((long) (byteBuffer.get(4) & 255)) << 32);
                    j12 = j13 ^ (((long) (byteBuffer.get(3) & 255)) << 24);
                    j11 = (((long) (byteBuffer.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (byteBuffer.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (byteBuffer.get(0) & 255));
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 8:
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 9:
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 10:
                    j17 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 11:
                    j17 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                    j17 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 12:
                    j17 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                    j17 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                    j17 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 13:
                    j17 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                    j17 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                    j17 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                    j17 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 14:
                    j17 ^= ((long) (byteBuffer.get(13) & 255)) << 40;
                    j17 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                    j17 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                    j17 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                    j17 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                case 15:
                    j17 = ((long) (byteBuffer.get(14) & 255)) << 48;
                    j17 ^= ((long) (byteBuffer.get(13) & 255)) << 40;
                    j17 ^= ((long) (byteBuffer.get(12) & 255)) << 32;
                    j17 ^= ((long) (byteBuffer.get(11) & 255)) << 24;
                    j17 ^= ((long) (byteBuffer.get(10) & 255)) << 16;
                    j17 ^= ((long) (byteBuffer.get(9) & 255)) << 8;
                    j17 ^= (long) (byteBuffer.get(8) & 255);
                    j16 = byteBuffer.getLong();
                    this.f20919d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f20919d;
                    this.f20920e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    static {
        new n(Hashing.f20902a);
    }

    public n(int i10) {
        this.f20918a = i10;
    }

    @Override // com.google.common.hash.h
    public final c a() {
        return new a(this.f20918a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n) && this.f20918a == ((n) obj).f20918a;
    }

    public final int hashCode() {
        return n.class.hashCode() ^ this.f20918a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("Hashing.murmur3_128(");
        sb2.append(this.f20918a);
        sb2.append(")");
        return sb2.toString();
    }
}
