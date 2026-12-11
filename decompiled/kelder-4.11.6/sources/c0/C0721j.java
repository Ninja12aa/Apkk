package c0;

import X2.K3;
import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0721j implements InterfaceC0720i {

    /* renamed from: S, reason: collision with root package name */
    public final MediaCodec f6441S;

    /* renamed from: T, reason: collision with root package name */
    public final MediaCodec.BufferInfo f6442T;

    /* renamed from: U, reason: collision with root package name */
    public final int f6443U;

    /* renamed from: V, reason: collision with root package name */
    public final ByteBuffer f6444V;

    /* renamed from: W, reason: collision with root package name */
    public final androidx.concurrent.futures.n f6445W;

    /* renamed from: X, reason: collision with root package name */
    public final androidx.concurrent.futures.k f6446X;

    /* renamed from: Y, reason: collision with root package name */
    public final AtomicBoolean f6447Y = new AtomicBoolean(false);

    public C0721j(MediaCodec mediaCodec, int i5, MediaCodec.BufferInfo bufferInfo) {
        mediaCodec.getClass();
        this.f6441S = mediaCodec;
        this.f6443U = i5;
        this.f6444V = mediaCodec.getOutputBuffer(i5);
        this.f6442T = bufferInfo;
        AtomicReference atomicReference = new AtomicReference();
        this.f6445W = K3.a(new C0717f(atomicReference, 1));
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) atomicReference.get();
        kVar.getClass();
        this.f6446X = kVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        androidx.concurrent.futures.k kVar = this.f6446X;
        if (this.f6447Y.getAndSet(true)) {
            return;
        }
        try {
            this.f6441S.releaseOutputBuffer(this.f6443U, false);
            kVar.b(null);
        } catch (IllegalStateException e6) {
            kVar.d(e6);
        }
    }

    @Override // c0.InterfaceC0720i
    public final ByteBuffer h() {
        if (this.f6447Y.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
        MediaCodec.BufferInfo bufferInfo = this.f6442T;
        int i5 = bufferInfo.offset;
        ByteBuffer byteBuffer = this.f6444V;
        byteBuffer.position(i5);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return byteBuffer;
    }

    @Override // c0.InterfaceC0720i
    public final long j() {
        return this.f6442T.presentationTimeUs;
    }

    @Override // c0.InterfaceC0720i
    public final MediaCodec.BufferInfo o() {
        return this.f6442T;
    }

    @Override // c0.InterfaceC0720i
    public final boolean s() {
        return (this.f6442T.flags & 1) != 0;
    }

    @Override // c0.InterfaceC0720i
    public final long size() {
        return this.f6442T.size;
    }
}
