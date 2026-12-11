package c0;

import X2.AbstractC0329u;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: c0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0730s implements androidx.concurrent.futures.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6463S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0732u f6464T;

    public /* synthetic */ C0730s(C0732u c0732u, int i5) {
        this.f6463S = i5;
        this.f6464T = c0732u;
    }

    @Override // androidx.concurrent.futures.l
    public final Object s(final androidx.concurrent.futures.k kVar) {
        switch (this.f6463S) {
            case 0:
                final C0732u c0732u = this.f6464T;
                final int i5 = 0;
                c0732u.f6471V.f6502h.execute(new Runnable() { // from class: c0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                kVar.b(c0732u.f6469T);
                                break;
                            default:
                                final C0732u c0732u2 = c0732u;
                                X.b bVar = c0732u2.f6469T;
                                X.b bVar2 = X.b.f3642S;
                                androidx.concurrent.futures.k kVar2 = kVar;
                                if (bVar != bVar2) {
                                    if (bVar != X.b.f3643T) {
                                        kVar2.d(new IllegalStateException("Unknown state: " + c0732u2.f6469T));
                                        break;
                                    } else {
                                        kVar2.d(new IllegalStateException("BufferProvider is not active."));
                                        break;
                                    }
                                } else {
                                    C0736y c0736y = c0732u2.f6471V;
                                    final ListenableFuture a3 = c0736y.a();
                                    H.l.g(a3, kVar2);
                                    final int i6 = 0;
                                    kVar2.a(new Runnable() { // from class: c0.r
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i6) {
                                                case 0:
                                                    C0732u c0732u3 = c0732u2;
                                                    c0732u3.getClass();
                                                    ListenableFuture listenableFuture = a3;
                                                    if (!listenableFuture.cancel(true)) {
                                                        v0.e.g(listenableFuture.isDone(), null);
                                                        try {
                                                            ((C0737z) listenableFuture.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e6) {
                                                            B5.a.h(c0732u3.f6471V.f6495a, "Unable to cancel the input buffer: " + e6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c0732u2.f6470U.remove(a3);
                                                    break;
                                            }
                                        }
                                    }, AbstractC0329u.a());
                                    c0732u2.f6470U.add(a3);
                                    final int i7 = 1;
                                    a3.addListener(new Runnable() { // from class: c0.r
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i7) {
                                                case 0:
                                                    C0732u c0732u3 = c0732u2;
                                                    c0732u3.getClass();
                                                    ListenableFuture listenableFuture = a3;
                                                    if (!listenableFuture.cancel(true)) {
                                                        v0.e.g(listenableFuture.isDone(), null);
                                                        try {
                                                            ((C0737z) listenableFuture.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e6) {
                                                            B5.a.h(c0732u3.f6471V.f6495a, "Unable to cancel the input buffer: " + e6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c0732u2.f6470U.remove(a3);
                                                    break;
                                            }
                                        }
                                    }, c0736y.f6502h);
                                    break;
                                }
                        }
                    }
                });
                return "fetchData";
            default:
                final C0732u c0732u2 = this.f6464T;
                final int i6 = 1;
                c0732u2.f6471V.f6502h.execute(new Runnable() { // from class: c0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                kVar.b(c0732u2.f6469T);
                                break;
                            default:
                                final C0732u c0732u22 = c0732u2;
                                X.b bVar = c0732u22.f6469T;
                                X.b bVar2 = X.b.f3642S;
                                androidx.concurrent.futures.k kVar2 = kVar;
                                if (bVar != bVar2) {
                                    if (bVar != X.b.f3643T) {
                                        kVar2.d(new IllegalStateException("Unknown state: " + c0732u22.f6469T));
                                        break;
                                    } else {
                                        kVar2.d(new IllegalStateException("BufferProvider is not active."));
                                        break;
                                    }
                                } else {
                                    C0736y c0736y = c0732u22.f6471V;
                                    final ListenableFuture a3 = c0736y.a();
                                    H.l.g(a3, kVar2);
                                    final int i62 = 0;
                                    kVar2.a(new Runnable() { // from class: c0.r
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i62) {
                                                case 0:
                                                    C0732u c0732u3 = c0732u22;
                                                    c0732u3.getClass();
                                                    ListenableFuture listenableFuture = a3;
                                                    if (!listenableFuture.cancel(true)) {
                                                        v0.e.g(listenableFuture.isDone(), null);
                                                        try {
                                                            ((C0737z) listenableFuture.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e6) {
                                                            B5.a.h(c0732u3.f6471V.f6495a, "Unable to cancel the input buffer: " + e6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c0732u22.f6470U.remove(a3);
                                                    break;
                                            }
                                        }
                                    }, AbstractC0329u.a());
                                    c0732u22.f6470U.add(a3);
                                    final int i7 = 1;
                                    a3.addListener(new Runnable() { // from class: c0.r
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (i7) {
                                                case 0:
                                                    C0732u c0732u3 = c0732u22;
                                                    c0732u3.getClass();
                                                    ListenableFuture listenableFuture = a3;
                                                    if (!listenableFuture.cancel(true)) {
                                                        v0.e.g(listenableFuture.isDone(), null);
                                                        try {
                                                            ((C0737z) listenableFuture.get()).a();
                                                            break;
                                                        } catch (InterruptedException | CancellationException | ExecutionException e6) {
                                                            B5.a.h(c0732u3.f6471V.f6495a, "Unable to cancel the input buffer: " + e6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    c0732u22.f6470U.remove(a3);
                                                    break;
                                            }
                                        }
                                    }, c0736y.f6502h);
                                    break;
                                }
                        }
                    }
                });
                return "acquireBuffer";
        }
    }
}
