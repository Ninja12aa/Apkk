package c0;

import X2.K3;
import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0718g implements InterfaceC0720i {

    /* renamed from: S, reason: collision with root package name */
    public final ByteBuffer f6438S;

    /* renamed from: T, reason: collision with root package name */
    public final MediaCodec.BufferInfo f6439T;

    /* renamed from: U, reason: collision with root package name */
    public final androidx.concurrent.futures.k f6440U;

    public C0718g(InterfaceC0720i interfaceC0720i) {
        MediaCodec.BufferInfo o6 = interfaceC0720i.o();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, o6.size, o6.presentationTimeUs, o6.flags);
        this.f6439T = bufferInfo;
        ByteBuffer h6 = interfaceC0720i.h();
        MediaCodec.BufferInfo o7 = interfaceC0720i.o();
        h6.position(o7.offset);
        h6.limit(o7.offset + o7.size);
        ByteBuffer allocate = ByteBuffer.allocate(o7.size);
        allocate.order(h6.order());
        allocate.put(h6);
        allocate.flip();
        this.f6438S = allocate;
        AtomicReference atomicReference = new AtomicReference();
        K3.a(new C0717f(atomicReference, 0));
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) atomicReference.get();
        kVar.getClass();
        this.f6440U = kVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f6440U.b(null);
    }

    @Override // c0.InterfaceC0720i
    public final ByteBuffer h() {
        return this.f6438S;
    }

    @Override // c0.InterfaceC0720i
    public final long j() {
        return this.f6439T.presentationTimeUs;
    }

    @Override // c0.InterfaceC0720i
    public final MediaCodec.BufferInfo o() {
        return this.f6439T;
    }

    @Override // c0.InterfaceC0720i
    public final boolean s() {
        return (this.f6439T.flags & 1) != 0;
    }

    @Override // c0.InterfaceC0720i
    public final long size() {
        return this.f6439T.size;
    }
}
