package c0;

import D.RunnableC0092l0;
import V.J;
import a0.AbstractC0599a;
import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import e0.C1280c;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;

/* renamed from: c0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0734w extends MediaCodec.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final C1280c f6474a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6475b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6476c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6477d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6478e = false;

    /* renamed from: f, reason: collision with root package name */
    public long f6479f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f6480g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6481h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6482i = false;
    public boolean j = false;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0736y f6483k;

    public C0734w(C0736y c0736y) {
        this.f6483k = c0736y;
        this.f6475b = true;
        if (c0736y.f6497c) {
            this.f6474a = new C1280c(c0736y.f6510q, c0736y.f6509p, (CameraUseInconsistentTimebaseQuirk) AbstractC0599a.f5117a.c(CameraUseInconsistentTimebaseQuirk.class));
        } else {
            this.f6474a = null;
        }
        if (((CodecStuckOnFlushQuirk) AbstractC0599a.f5117a.c(CodecStuckOnFlushQuirk.class)) == null || !"video/mp4v-es".equals(c0736y.f6498d.getString("mime"))) {
            return;
        }
        this.f6475b = false;
    }

    public final void a() {
        C0736y c0736y;
        InterfaceC0724m interfaceC0724m;
        Executor executor;
        if (this.f6478e) {
            return;
        }
        this.f6478e = true;
        ScheduledFuture scheduledFuture = this.f6483k.f6493C;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f6483k.f6493C = null;
        }
        synchronized (this.f6483k.f6496b) {
            c0736y = this.f6483k;
            interfaceC0724m = c0736y.f6511r;
            executor = c0736y.f6512s;
        }
        c0736y.l(new RunnableC0092l0(this, executor, interfaceC0724m, 19));
    }

    public final void b(C0721j c0721j, InterfaceC0724m interfaceC0724m, Executor executor) {
        C0736y c0736y = this.f6483k;
        c0736y.f6507n.add(c0721j);
        H.l.a(H.l.f(c0721j.f6445W), new U.g(18, this, c0721j, false), c0736y.f6502h);
        try {
            executor.execute(new J(17, interfaceC0724m, c0721j));
        } catch (RejectedExecutionException e6) {
            B5.a.d(c0736y.f6495a, "Unable to post to the supplied executor.", e6);
            c0721j.close();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        this.f6483k.f6502h.execute(new J(14, this, codecException));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i5) {
        this.f6483k.f6502h.execute(new V.r(this, i5, 2));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i5, MediaCodec.BufferInfo bufferInfo) {
        this.f6483k.f6502h.execute(new RunnableC0726o(this, bufferInfo, mediaCodec, i5));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.f6483k.f6502h.execute(new J(15, this, mediaFormat));
    }
}
