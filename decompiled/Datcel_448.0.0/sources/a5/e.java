package a5;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8439b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f8440c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y6.f f8441d;

    public /* synthetic */ e(g gVar, Runnable runnable, Y6.f fVar, int i9) {
        this.f8438a = i9;
        this.f8439b = gVar;
        this.f8440c = runnable;
        this.f8441d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8438a) {
            case 0:
                g gVar = this.f8439b;
                final Y6.f fVar = this.f8441d;
                final Runnable runnable = this.f8440c;
                final int i9 = 0;
                gVar.f8445a.execute(new Runnable() { // from class: a5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e9) {
                                    fVar.x(e9);
                                    throw e9;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e10) {
                                    fVar.x(e10);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                Y6.f fVar2 = fVar;
                                try {
                                    runnable2.run();
                                    i iVar = (i) fVar2.f8065b;
                                    iVar.getClass();
                                    if (z.h.f17895f.g(iVar, null, z.h.f17896t)) {
                                        z.h.c(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e11) {
                                    fVar2.x(e11);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                g gVar2 = this.f8439b;
                final Y6.f fVar2 = this.f8441d;
                final Runnable runnable2 = this.f8440c;
                final int i10 = 2;
                gVar2.f8445a.execute(new Runnable() { // from class: a5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e9) {
                                    fVar2.x(e9);
                                    throw e9;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e10) {
                                    fVar2.x(e10);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                Y6.f fVar22 = fVar2;
                                try {
                                    runnable22.run();
                                    i iVar = (i) fVar22.f8065b;
                                    iVar.getClass();
                                    if (z.h.f17895f.g(iVar, null, z.h.f17896t)) {
                                        z.h.c(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e11) {
                                    fVar22.x(e11);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                g gVar3 = this.f8439b;
                final Y6.f fVar3 = this.f8441d;
                final Runnable runnable3 = this.f8440c;
                final int i11 = 1;
                gVar3.f8445a.execute(new Runnable() { // from class: a5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e9) {
                                    fVar3.x(e9);
                                    throw e9;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e10) {
                                    fVar3.x(e10);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                Y6.f fVar22 = fVar3;
                                try {
                                    runnable22.run();
                                    i iVar = (i) fVar22.f8065b;
                                    iVar.getClass();
                                    if (z.h.f17895f.g(iVar, null, z.h.f17896t)) {
                                        z.h.c(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e11) {
                                    fVar22.x(e11);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
