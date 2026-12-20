package Mc;

import Fc.c;
import Fc.r;
import Gc.b;
import Jc.d;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableSubscribeOn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Fc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f4703b;

    /* JADX INFO: renamed from: Mc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompletableSubscribeOn.java */
    public static final class RunnableC0066a extends AtomicReference<b> implements Fc.b, b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.b f4704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f4705b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f4706c;

        public RunnableC0066a(Fc.b bVar, c cVar) {
            this.f4704a = bVar;
            this.f4706c = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
            d dVar = this.f4705b;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
        }

        @Override // Fc.b, Fc.h
        public final void onComplete() {
            this.f4704a.onComplete();
        }

        @Override // Fc.b, Fc.h
        public final void onError(Throwable th) {
            this.f4704a.onError(th);
        }

        @Override // Fc.b, Fc.h
        public final void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f4706c.a(this);
        }
    }

    public a(c cVar, r rVar) {
        this.f4702a = cVar;
        this.f4703b = rVar;
    }

    @Override // Fc.a
    public final void d(Fc.b bVar) {
        RunnableC0066a runnableC0066a = new RunnableC0066a(bVar, this.f4702a);
        bVar.onSubscribe(runnableC0066a);
        b bVarC = this.f4703b.c(runnableC0066a);
        d dVar = runnableC0066a.f4705b;
        dVar.getClass();
        DisposableHelper.replace(dVar, bVarC);
    }
}
