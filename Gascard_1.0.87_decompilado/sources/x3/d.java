package x3;

import io.sentry.C1174q;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f14058H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ f f14059L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Runnable f14060M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ C1174q f14061Q;

    public /* synthetic */ d(f fVar, Runnable runnable, C1174q c1174q, int i6) {
        this.f14058H = i6;
        this.f14059L = fVar;
        this.f14060M = runnable;
        this.f14061Q = c1174q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14058H) {
            case 0:
                ExecutorService executorService = this.f14059L.f14065H;
                final int i6 = 0;
                final Runnable runnable = this.f14060M;
                final C1174q c1174q = this.f14061Q;
                executorService.execute(new Runnable() { // from class: x3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e5) {
                                    ((h) c1174q.f10241H).k(e5);
                                    throw e5;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e6) {
                                    ((h) c1174q.f10241H).k(e6);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                h hVar = (h) c1174q.f10241H;
                                try {
                                    runnable2.run();
                                    hVar.j(null);
                                    return;
                                } catch (Exception e7) {
                                    hVar.k(e7);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                ExecutorService executorService2 = this.f14059L.f14065H;
                final int i7 = 2;
                final Runnable runnable2 = this.f14060M;
                final C1174q c1174q2 = this.f14061Q;
                executorService2.execute(new Runnable() { // from class: x3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e5) {
                                    ((h) c1174q2.f10241H).k(e5);
                                    throw e5;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e6) {
                                    ((h) c1174q2.f10241H).k(e6);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                h hVar = (h) c1174q2.f10241H;
                                try {
                                    runnable22.run();
                                    hVar.j(null);
                                    return;
                                } catch (Exception e7) {
                                    hVar.k(e7);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                ExecutorService executorService3 = this.f14059L.f14065H;
                final int i8 = 1;
                final Runnable runnable3 = this.f14060M;
                final C1174q c1174q3 = this.f14061Q;
                executorService3.execute(new Runnable() { // from class: x3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i8) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e5) {
                                    ((h) c1174q3.f10241H).k(e5);
                                    throw e5;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e6) {
                                    ((h) c1174q3.f10241H).k(e6);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                h hVar = (h) c1174q3.f10241H;
                                try {
                                    runnable22.run();
                                    hVar.j(null);
                                    return;
                                } catch (Exception e7) {
                                    hVar.k(e7);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
