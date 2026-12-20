package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: AbstractStreamingHasher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f20904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20906c;

    public d(int i10) {
        this(i10, i10);
    }

    public d(int i10, int i11) {
        com.google.common.base.o.e(i11 % i10 == 0);
        this.f20904a = ByteBuffer.allocate(i11 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f20905b = i11;
        this.f20906c = i10;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.o
    public final /* bridge */ /* synthetic */ o b(int i10) {
        b(i10);
        return this;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.o
    public final /* bridge */ /* synthetic */ o c(long j10) {
        c(j10);
        return this;
    }

    @Override // com.google.common.hash.c
    public final g d() {
        l();
        ByteBuffer byteBuffer = this.f20904a;
        byteBuffer.flip();
        if (byteBuffer.remaining() > 0) {
            o(byteBuffer);
            byteBuffer.position(byteBuffer.limit());
        }
        return k();
    }

    @Override // com.google.common.hash.c
    public final c e(byte b10) {
        this.f20904a.put(b10);
        m();
        return this;
    }

    @Override // com.google.common.hash.c
    public final c f(int i10, byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, i10).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = this.f20904a;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            m();
        } else {
            int iPosition = this.f20905b - byteBuffer.position();
            for (int i11 = 0; i11 < iPosition; i11++) {
                byteBuffer.put(byteBufferOrder.get());
            }
            l();
            while (byteBufferOrder.remaining() >= this.f20906c) {
                n(byteBufferOrder);
            }
            byteBuffer.put(byteBufferOrder);
        }
        return this;
    }

    @Override // com.google.common.hash.c
    public final void h(char c10) {
        this.f20904a.putChar(c10);
        m();
    }

    @Override // com.google.common.hash.c
    /* JADX INFO: renamed from: i */
    public final c b(int i10) {
        this.f20904a.putInt(i10);
        m();
        return this;
    }

    @Override // com.google.common.hash.c
    /* JADX INFO: renamed from: j */
    public final c c(long j10) {
        this.f20904a.putLong(j10);
        m();
        return this;
    }

    public abstract g.a k();

    public final void l() {
        ByteBuffer byteBuffer = this.f20904a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f20906c) {
            n(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void m() {
        if (this.f20904a.remaining() < 8) {
            l();
        }
    }

    public abstract void n(ByteBuffer byteBuffer);

    public void o(ByteBuffer byteBuffer) {
        byteBuffer.position(byteBuffer.limit());
        int i10 = this.f20906c;
        byteBuffer.limit(i10 + 7);
        while (byteBuffer.position() < i10) {
            byteBuffer.putLong(0L);
        }
        byteBuffer.limit(i10);
        byteBuffer.flip();
        n(byteBuffer);
    }
}
