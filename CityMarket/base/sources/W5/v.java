package W5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f8944a;

    public v(w wVar) {
        Objects.requireNonNull(wVar);
        this.f8944a = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f8944a;
        synchronized (wVar.f8946b) {
            try {
                InterfaceC1240e interfaceC1240e = wVar.f8947c;
                if (interfaceC1240e != null) {
                    interfaceC1240e.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
