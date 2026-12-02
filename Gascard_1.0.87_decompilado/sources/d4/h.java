package d4;

import android.os.Handler;
import android.os.Message;
import androidx.lifecycle.G;
import h4.C1038b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7165a = false;

    /* renamed from: b, reason: collision with root package name */
    public g f7166b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f7167c;

    public h(i iVar) {
        this.f7167c = iVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        g gVar;
        if (message.what == 1) {
            this.f7165a = false;
            if (this.f7166b != null) {
                sendEmptyMessage(0);
                return;
            }
            return;
        }
        removeMessages(0);
        if (this.f7165a || this.f7166b == null) {
            return;
        }
        A2.f I4 = this.f7167c.f7170a.I();
        synchronized (this) {
            gVar = this.f7166b;
            this.f7166b = null;
            this.f7165a = true;
        }
        gVar.f7160L = new G(1, this);
        gVar.f7161M = I4;
        gVar.f7163X = this.f7167c.f7170a.G().f6958L;
        gVar.f7162Q = new C1038b(Math.pow(2.0d, Math.min(r7, gVar.f7164Y.f7182n)) * 256.0d);
        this.f7167c.f7175f.execute(gVar);
    }
}
