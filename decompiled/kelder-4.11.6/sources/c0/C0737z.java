package c0;

import X2.K3;
import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0737z {

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f6520a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6521b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f6522c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.concurrent.futures.n f6523d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.concurrent.futures.k f6524e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f6525f = new AtomicBoolean(false);

    /* renamed from: g, reason: collision with root package name */
    public long f6526g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6527h = false;

    public C0737z(MediaCodec mediaCodec, int i5) {
        mediaCodec.getClass();
        this.f6520a = mediaCodec;
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
        this.f6521b = i5;
        this.f6522c = mediaCodec.getInputBuffer(i5);
        AtomicReference atomicReference = new AtomicReference();
        this.f6523d = K3.a(new C0717f(atomicReference, 4));
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) atomicReference.get();
        kVar.getClass();
        this.f6524e = kVar;
    }

    public final void a() {
        androidx.concurrent.futures.k kVar = this.f6524e;
        if (this.f6525f.getAndSet(true)) {
            return;
        }
        try {
            this.f6520a.queueInputBuffer(this.f6521b, 0, 0, 0L, 0);
            kVar.b(null);
        } catch (IllegalStateException e6) {
            kVar.d(e6);
        }
    }

    public final void b() {
        androidx.concurrent.futures.k kVar = this.f6524e;
        ByteBuffer byteBuffer = this.f6522c;
        if (this.f6525f.getAndSet(true)) {
            return;
        }
        try {
            this.f6520a.queueInputBuffer(this.f6521b, byteBuffer.position(), byteBuffer.limit(), this.f6526g, this.f6527h ? 4 : 0);
            kVar.b(null);
        } catch (IllegalStateException e6) {
            kVar.d(e6);
        }
    }
}
