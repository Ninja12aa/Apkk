package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import k1.v;
import k1.y;

/* loaded from: classes.dex */
public class p {

    /* renamed from: e, reason: collision with root package name */
    public static Executor f6124e = Executors.newCachedThreadPool();

    /* renamed from: a, reason: collision with root package name */
    private final Set f6125a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f6126b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f6127c;

    /* renamed from: d, reason: collision with root package name */
    private volatile y f6128d;

    private class a extends FutureTask {
        a(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                p.this.k((y) get());
            } catch (InterruptedException | ExecutionException e10) {
                p.this.k(new y(e10));
            }
        }
    }

    public p(Callable callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        y yVar = this.f6128d;
        if (yVar == null) {
            return;
        }
        if (yVar.b() != null) {
            h(yVar.b());
        } else {
            f(yVar.a());
        }
    }

    private synchronized void f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f6126b);
        if (arrayList.isEmpty()) {
            w1.f.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((v) it.next()).a(th);
        }
    }

    private void g() {
        this.f6127c.post(new Runnable() { // from class: k1.z
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.p.this.e();
            }
        });
    }

    private synchronized void h(Object obj) {
        Iterator it = new ArrayList(this.f6125a).iterator();
        while (it.hasNext()) {
            ((v) it.next()).a(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(y yVar) {
        if (this.f6128d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f6128d = yVar;
        g();
    }

    public synchronized p c(v vVar) {
        try {
            y yVar = this.f6128d;
            if (yVar != null && yVar.a() != null) {
                vVar.a(yVar.a());
            }
            this.f6126b.add(vVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized p d(v vVar) {
        try {
            y yVar = this.f6128d;
            if (yVar != null && yVar.b() != null) {
                vVar.a(yVar.b());
            }
            this.f6125a.add(vVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized p i(v vVar) {
        this.f6126b.remove(vVar);
        return this;
    }

    public synchronized p j(v vVar) {
        this.f6125a.remove(vVar);
        return this;
    }

    p(Callable callable, boolean z10) {
        this.f6125a = new LinkedHashSet(1);
        this.f6126b = new LinkedHashSet(1);
        this.f6127c = new Handler(Looper.getMainLooper());
        this.f6128d = null;
        if (!z10) {
            f6124e.execute(new a(callable));
            return;
        }
        try {
            k((y) callable.call());
        } catch (Throwable th) {
            k(new y(th));
        }
    }
}
