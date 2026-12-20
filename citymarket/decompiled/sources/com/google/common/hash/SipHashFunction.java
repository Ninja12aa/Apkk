package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;

@Immutable
/* loaded from: classes2.dex */
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* renamed from: c, reason: collision with root package name */
    private final int f8715c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8716d;

    /* renamed from: k0, reason: collision with root package name */
    private final long f8717k0;

    /* renamed from: k1, reason: collision with root package name */
    private final long f8718k1;

    private static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* renamed from: b, reason: collision with root package name */
        private long f8719b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8720c;

        /* renamed from: d, reason: collision with root package name */
        private final int f8721d;
        private long finalM;

        /* renamed from: v0, reason: collision with root package name */
        private long f8722v0;

        /* renamed from: v1, reason: collision with root package name */
        private long f8723v1;

        /* renamed from: v2, reason: collision with root package name */
        private long f8724v2;

        /* renamed from: v3, reason: collision with root package name */
        private long f8725v3;

        SipHasher(int i10, int i11, long j10, long j11) {
            super(8);
            this.f8719b = 0L;
            this.finalM = 0L;
            this.f8720c = i10;
            this.f8721d = i11;
            this.f8722v0 = 8317987319222330741L ^ j10;
            this.f8723v1 = 7237128888997146477L ^ j11;
            this.f8724v2 = 7816392313619706465L ^ j10;
            this.f8725v3 = 8387220255154660723L ^ j11;
        }

        private void processM(long j10) {
            this.f8725v3 ^= j10;
            sipRound(this.f8720c);
            this.f8722v0 = j10 ^ this.f8722v0;
        }

        private void sipRound(int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                long j10 = this.f8722v0;
                long j11 = this.f8723v1;
                this.f8722v0 = j10 + j11;
                this.f8724v2 += this.f8725v3;
                this.f8723v1 = Long.rotateLeft(j11, 13);
                long rotateLeft = Long.rotateLeft(this.f8725v3, 16);
                long j12 = this.f8723v1;
                long j13 = this.f8722v0;
                this.f8723v1 = j12 ^ j13;
                this.f8725v3 = rotateLeft ^ this.f8724v2;
                long rotateLeft2 = Long.rotateLeft(j13, 32);
                long j14 = this.f8724v2;
                long j15 = this.f8723v1;
                this.f8724v2 = j14 + j15;
                this.f8722v0 = rotateLeft2 + this.f8725v3;
                this.f8723v1 = Long.rotateLeft(j15, 17);
                long rotateLeft3 = Long.rotateLeft(this.f8725v3, 21);
                long j16 = this.f8723v1;
                long j17 = this.f8724v2;
                this.f8723v1 = j16 ^ j17;
                this.f8725v3 = rotateLeft3 ^ this.f8722v0;
                this.f8724v2 = Long.rotateLeft(j17, 32);
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode makeHash() {
            long j10 = this.finalM ^ (this.f8719b << 56);
            this.finalM = j10;
            processM(j10);
            this.f8724v2 ^= 255;
            sipRound(this.f8721d);
            return HashCode.fromLong(((this.f8722v0 ^ this.f8723v1) ^ this.f8724v2) ^ this.f8725v3);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void process(ByteBuffer byteBuffer) {
            this.f8719b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void processRemaining(ByteBuffer byteBuffer) {
            this.f8719b += byteBuffer.remaining();
            int i10 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (byteBuffer.get() & 255) << i10;
                i10 += 8;
            }
        }
    }

    SipHashFunction(int i10, int i11, long j10, long j11) {
        Preconditions.checkArgument(i10 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i10);
        Preconditions.checkArgument(i11 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i11);
        this.f8715c = i10;
        this.f8716d = i11;
        this.f8717k0 = j10;
        this.f8718k1 = j11;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f8715c == sipHashFunction.f8715c && this.f8716d == sipHashFunction.f8716d && this.f8717k0 == sipHashFunction.f8717k0 && this.f8718k1 == sipHashFunction.f8718k1;
    }

    public int hashCode() {
        return (int) ((((SipHashFunction.class.hashCode() ^ this.f8715c) ^ this.f8716d) ^ this.f8717k0) ^ this.f8718k1);
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f8715c, this.f8716d, this.f8717k0, this.f8718k1);
    }

    public String toString() {
        return "Hashing.sipHash" + this.f8715c + "" + this.f8716d + "(" + this.f8717k0 + ", " + this.f8718k1 + ")";
    }
}
