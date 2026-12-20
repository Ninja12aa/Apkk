package N6;

import W5.C1246k;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f5073n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f5075b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f5081h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f5085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f5086m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5077d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f5078e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5079f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f5083j = new IBinder.DeathRecipient() { // from class: N6.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t tVar = this.f5065a;
            tVar.f5075b.a("reportBinderDeath", new Object[0]);
            o oVar = (o) tVar.f5082i.get();
            i iVar = tVar.f5075b;
            if (oVar != null) {
                iVar.a("calling onBinderDied", new Object[0]);
                oVar.zza();
            } else {
                String str = tVar.f5076c;
                iVar.a("%s : Binder has died.", str);
                ArrayList<j> arrayList = tVar.f5077d;
                for (j jVar : arrayList) {
                    RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                    C1246k c1246k = jVar.f5062a;
                    if (c1246k != null) {
                        c1246k.c(remoteException);
                    }
                }
                arrayList.clear();
            }
            tVar.b();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f5084k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5076c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f5082i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r3v4, types: [N6.l] */
    public t(Context context, i iVar, String str, Intent intent, M6.h hVar, o oVar, byte[] bArr) {
        this.f5074a = context;
        this.f5075b = iVar;
        this.f5081h = intent;
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f5073n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f5076c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f5076c, 10);
                    handlerThread.start();
                    map.put(this.f5076c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f5076c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void b() {
        synchronized (this.f5079f) {
            try {
                Iterator it = this.f5078e.iterator();
                while (it.hasNext()) {
                    ((C1246k) it.next()).c(new RemoteException(String.valueOf(this.f5076c).concat(" : Binder has died.")));
                }
                this.f5078e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
