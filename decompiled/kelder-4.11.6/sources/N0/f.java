package N0;

import B.C0007b0;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class f implements AutoCloseable {

    /* renamed from: S, reason: collision with root package name */
    public final int f2550S;

    /* renamed from: T, reason: collision with root package name */
    public final Handler f2551T;

    /* renamed from: U, reason: collision with root package name */
    public int f2552U;

    /* renamed from: V, reason: collision with root package name */
    public final int f2553V;

    /* renamed from: X, reason: collision with root package name */
    public MediaMuxer f2555X;

    /* renamed from: Y, reason: collision with root package name */
    public e f2556Y;

    /* renamed from: a0, reason: collision with root package name */
    public int[] f2558a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f2559b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f2560c0;

    /* renamed from: W, reason: collision with root package name */
    public final C0007b0 f2554W = new C0007b0(2);

    /* renamed from: Z, reason: collision with root package name */
    public final AtomicBoolean f2557Z = new AtomicBoolean(false);

    /* renamed from: d0, reason: collision with root package name */
    public final ArrayList f2561d0 = new ArrayList();

    public f(int i5, int i6, int i7, String str) {
        MediaFormat.createVideoFormat("image/vnd.android.heic", i5, i6);
        this.f2552U = 1;
        this.f2550S = 2;
        this.f2553V = 1;
        HandlerThread handlerThread = new HandlerThread("HeifEncoderThread", -2);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f2551T = handler;
        this.f2555X = new MediaMuxer(str, 3);
        this.f2556Y = new e(i5, i6, i7, handler, new C0007b0(this));
    }

    public final void a() {
        MediaMuxer mediaMuxer = this.f2555X;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
            this.f2555X.release();
            this.f2555X = null;
        }
        e eVar = this.f2556Y;
        if (eVar != null) {
            eVar.close();
            synchronized (this) {
                this.f2556Y = null;
            }
        }
    }

    public final void c() {
        Pair pair;
        if (!this.f2557Z.get()) {
            return;
        }
        while (true) {
            synchronized (this.f2561d0) {
                try {
                    if (this.f2561d0.isEmpty()) {
                        return;
                    } else {
                        pair = (Pair) this.f2561d0.remove(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.set(((ByteBuffer) pair.second).position(), ((ByteBuffer) pair.second).remaining(), 0L, 16);
            this.f2555X.writeSampleData(this.f2558a0[((Integer) pair.first).intValue()], (ByteBuffer) pair.second, bufferInfo);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f2551T.postAtFrontOfQueue(new A3.a(10, this));
    }
}
