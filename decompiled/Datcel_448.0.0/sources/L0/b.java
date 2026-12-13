package L0;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements MediaCodec.OnFrameRenderedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4142a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y0.k f4143b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f4144c;

    public /* synthetic */ b(l lVar, Y0.k kVar, int i9) {
        this.f4142a = i9;
        this.f4144c = lVar;
        this.f4143b = kVar;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j9, long j10) {
        switch (this.f4142a) {
            case 0:
                ((d) this.f4144c).getClass();
                int i9 = Build.VERSION.SDK_INT;
                Y0.k kVar = this.f4143b;
                if (i9 >= 30) {
                    kVar.a(j9);
                    break;
                } else {
                    Handler handler = kVar.f7690a;
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j9 >> 32), (int) j9));
                    break;
                }
            default:
                ((A0.l) this.f4144c).getClass();
                int i10 = Build.VERSION.SDK_INT;
                Y0.k kVar2 = this.f4143b;
                if (i10 >= 30) {
                    kVar2.a(j9);
                    break;
                } else {
                    Handler handler2 = kVar2.f7690a;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j9 >> 32), (int) j9));
                    break;
                }
        }
    }
}
