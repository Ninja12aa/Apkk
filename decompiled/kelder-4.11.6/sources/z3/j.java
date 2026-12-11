package z3;

import U2.C0184d;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class j extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12741a = false;

    /* renamed from: b, reason: collision with root package name */
    public i f12742b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f12743c;

    public j(k kVar) {
        this.f12743c = kVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        c3.o oVar;
        i iVar;
        c3.o oVar2;
        float f6;
        Executor executor;
        if (message.what == 1) {
            this.f12741a = false;
            if (this.f12742b != null) {
                sendEmptyMessage(0);
                return;
            }
            return;
        }
        removeMessages(0);
        if (this.f12741a || this.f12742b == null) {
            return;
        }
        oVar = this.f12743c.mMap;
        C0184d d4 = oVar.d();
        synchronized (this) {
            iVar = this.f12742b;
            this.f12742b = null;
            this.f12741a = true;
        }
        iVar.f12739X = new com.facebook.appevents.b(20, this);
        iVar.f12736U = d4;
        oVar2 = this.f12743c.mMap;
        iVar.f12738W = oVar2.c().f8010T;
        f6 = ((k) iVar.f12740Y).mZoom;
        iVar.f12737V = new D3.b(Math.pow(2.0d, Math.min(r7, f6)) * 256.0d);
        executor = this.f12743c.mExecutor;
        executor.execute(iVar);
    }
}
