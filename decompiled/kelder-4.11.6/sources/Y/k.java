package Y;

import a0.AbstractC0599a;
import android.os.Build;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4097S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ m f4098T;

    public /* synthetic */ k(m mVar, int i5) {
        this.f4097S = i5;
        this.f4098T = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar;
        switch (this.f4097S) {
            case 0:
                m mVar = this.f4098T;
                mVar.f4112k.set(false);
                h hVar = mVar.f4109g;
                hVar.a();
                if (hVar.f4082d.getAndSet(false)) {
                    hVar.f4079a.stop();
                    if (hVar.f4079a.getRecordingState() != 1) {
                        B5.a.h("AudioStreamImpl", "Failed to stop AudioRecord with state: " + hVar.f4079a.getRecordingState());
                    }
                    if (AbstractC0599a.f5117a.c(AudioTimestampFramePositionIncorrectQuirk.class) != null) {
                        hVar.f4079a.release();
                        hVar.f4079a = h.b(hVar.f4084f, hVar.f4080b, null);
                    }
                }
                synchronized (mVar.f4107e) {
                    mVar.f4108f = null;
                    mVar.f4105c.clear();
                }
                return;
            case 1:
                m mVar2 = this.f4098T;
                mVar2.getClass();
                try {
                    mVar2.f4109g.d();
                    if (mVar2.f4112k.getAndSet(true)) {
                        return;
                    }
                    mVar2.b();
                    return;
                } catch (e e6) {
                    throw new RuntimeException(e6);
                }
            case 2:
                this.f4098T.b();
                return;
            default:
                m mVar3 = this.f4098T;
                mVar3.f4112k.set(false);
                h hVar2 = mVar3.f4109g;
                if (!hVar2.f4081c.getAndSet(true)) {
                    if (Build.VERSION.SDK_INT >= 29 && (gVar = hVar2.f4088k) != null) {
                        Z.a.i(hVar2.f4079a, gVar);
                    }
                    hVar2.f4079a.release();
                }
                synchronized (mVar3.f4107e) {
                    mVar3.f4108f = null;
                    mVar3.f4105c.clear();
                }
                return;
        }
    }
}
