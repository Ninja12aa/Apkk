package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: AbstractByteHasher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f20903a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // com.google.common.hash.c, com.google.common.hash.o
    public final /* bridge */ /* synthetic */ o a(byte[] bArr) {
        a(bArr);
        return this;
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
    public final c e(byte b10) {
        k(b10);
        return this;
    }

    @Override // com.google.common.hash.c
    public final c f(int i10, byte[] bArr) {
        com.google.common.base.o.k(0, i10, bArr.length);
        m(i10, bArr);
        return this;
    }

    @Override // com.google.common.hash.c
    /* JADX INFO: renamed from: g */
    public final c a(byte[] bArr) {
        bArr.getClass();
        m(bArr.length, bArr);
        return this;
    }

    @Override // com.google.common.hash.c
    public final void h(char c10) {
        this.f20903a.putChar(c10);
        l(2);
    }

    @Override // com.google.common.hash.c
    /* JADX INFO: renamed from: i */
    public final c b(int i10) {
        this.f20903a.putInt(i10);
        l(4);
        return this;
    }

    @Override // com.google.common.hash.c
    /* JADX INFO: renamed from: j */
    public final c c(long j10) {
        this.f20903a.putLong(j10);
        l(8);
        return this;
    }

    public abstract void k(byte b10);

    public final void l(int i10) {
        ByteBuffer byteBuffer = this.f20903a;
        try {
            m(i10, byteBuffer.array());
        } finally {
            byteBuffer.clear();
        }
    }

    public void m(int i10, byte[] bArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            k(bArr[i11]);
        }
    }
}
