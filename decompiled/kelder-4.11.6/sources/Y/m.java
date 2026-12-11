package Y;

import V.r;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f4103a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f4104b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedQueue f4105c = new ConcurrentLinkedQueue();

    /* renamed from: d, reason: collision with root package name */
    public final G.k f4106d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f4107e;

    /* renamed from: f, reason: collision with root package name */
    public l f4108f;

    /* renamed from: g, reason: collision with root package name */
    public final h f4109g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4110h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4111i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f4112k;

    /* renamed from: l, reason: collision with root package name */
    public int f4113l;

    public m(h hVar, i iVar) {
        G.a aVar;
        if (G.a.f1661U != null) {
            aVar = G.a.f1661U;
        } else {
            synchronized (G.a.class) {
                try {
                    if (G.a.f1661U == null) {
                        G.a.f1661U = new G.a(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            aVar = G.a.f1661U;
        }
        this.f4106d = new G.k(aVar);
        this.f4107e = new Object();
        this.f4108f = null;
        this.f4112k = new AtomicBoolean(false);
        this.f4109g = hVar;
        int a3 = iVar.a();
        this.f4110h = a3;
        int i5 = iVar.f4092b;
        this.f4111i = i5;
        v0.e.b(((long) a3) > 0, "mBytesPerFrame must be greater than 0.");
        v0.e.b(((long) i5) > 0, "mSampleRate must be greater than 0.");
        this.j = 500;
        this.f4113l = a3 * UserMetadata.MAX_ATTRIBUTE_SIZE;
    }

    public final void a() {
        v0.e.g(!this.f4104b.get(), "AudioStream has been released.");
    }

    public final void b() {
        if (this.f4112k.get()) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.f4113l);
            l lVar = new l(allocateDirect, this.f4109g.read(allocateDirect), this.f4110h, this.f4111i);
            int i5 = this.j;
            synchronized (this.f4107e) {
                try {
                    this.f4105c.offer(lVar);
                    while (this.f4105c.size() > i5) {
                        this.f4105c.poll();
                        B5.a.h("BufferedAudioStream", "Drop audio data due to full of queue.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f4112k.get()) {
                this.f4106d.execute(new k(this, 2));
            }
        }
    }

    public final void c() {
        a();
        AtomicBoolean atomicBoolean = this.f4103a;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new k(this, 1), null);
        this.f4106d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e6) {
            atomicBoolean.set(false);
            throw new e(e6);
        }
    }

    @Override // Y.f
    public final j read(ByteBuffer byteBuffer) {
        boolean z2;
        a();
        v0.e.g(this.f4103a.get(), "AudioStream has not been started.");
        this.f4106d.execute(new r(this, byteBuffer.remaining(), 1));
        j jVar = new j(0, 0L);
        do {
            synchronized (this.f4107e) {
                try {
                    l lVar = this.f4108f;
                    this.f4108f = null;
                    if (lVar == null) {
                        lVar = (l) this.f4105c.poll();
                    }
                    if (lVar != null) {
                        jVar = lVar.a(byteBuffer);
                        if (lVar.f4101c.remaining() > 0) {
                            this.f4108f = lVar;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z2 = jVar.f4095a <= 0 && this.f4103a.get() && !this.f4104b.get();
            if (z2) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException e6) {
                    B5.a.i("BufferedAudioStream", "Interruption while waiting for audio data", e6);
                }
            }
        } while (z2);
        return jVar;
    }
}
