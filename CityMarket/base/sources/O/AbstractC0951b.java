package O;

import android.util.Log;
import androidx.camera.core.C1432t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractCameraPresenceSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0951b implements c0<List<C1432t>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<C1432t> f5327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f5328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5329e;

    /* JADX INFO: renamed from: O.b$a */
    /* JADX INFO: compiled from: AbstractCameraPresenceSource.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f5330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c0.a<? super List<C1432t>> f5331b;

        public a(Executor executor, c0.a<? super List<C1432t>> aVar) {
            this.f5330a = executor;
            this.f5331b = aVar;
        }
    }

    public AbstractC0951b() {
        this(Collections.emptyList());
    }

    public AbstractC0951b(List<String> list) {
        this.f5325a = new Object();
        this.f5326b = new CopyOnWriteArrayList();
        this.f5328d = null;
        this.f5329e = false;
        ArrayList arrayList = new ArrayList();
        for (String primaryCameraId : list) {
            int i10 = C1432t.a.f13960a;
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            arrayList.add(C1432t.a.a(primaryCameraId, null, null));
        }
        this.f5327c = arrayList;
    }

    @Override // O.c0
    public final void a(c0.a<? super List<C1432t>> aVar) {
        a aVar2;
        aVar.getClass();
        Iterator it = this.f5326b.iterator();
        do {
            if (!it.hasNext()) {
                aVar2 = null;
                break;
            }
            aVar2 = (a) it.next();
        } while (!aVar2.f5331b.equals(aVar));
        if (aVar2 != null) {
            this.f5326b.remove(aVar2);
        }
        synchronized (this.f5325a) {
            try {
                if (this.f5329e && this.f5326b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.f5329e = false;
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.c0
    public final void c(Executor executor, c0.a<? super List<C1432t>> aVar) {
        List listUnmodifiableList;
        Throwable th;
        aVar.getClass();
        this.f5326b.add(new a(executor, aVar));
        synchronized (this.f5325a) {
            try {
                if (!this.f5329e && !this.f5326b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.f5329e = true;
                    d();
                }
                listUnmodifiableList = Collections.unmodifiableList(this.f5327c);
                th = this.f5328d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        a aVar2 = new a(executor, aVar);
        aVar2.f5330a.execute(new RunnableC0950a(0, th, aVar2, listUnmodifiableList));
    }

    public abstract void d();

    public abstract void e();

    public final void f(List<C1432t> list, Throwable th) {
        boolean z10;
        List listUnmodifiableList;
        Throwable th2;
        synchronized (this.f5325a) {
            try {
                if (th != null) {
                    z10 = this.f5328d == null || !this.f5327c.isEmpty();
                    this.f5328d = th;
                    this.f5327c = Collections.emptyList();
                } else {
                    list.getClass();
                    boolean z11 = (this.f5328d == null && this.f5327c.equals(list)) ? false : true;
                    this.f5328d = null;
                    this.f5327c = list;
                    z10 = z11;
                }
                listUnmodifiableList = Collections.unmodifiableList(this.f5327c);
                th2 = this.f5328d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder("Data changed. Notifying ");
            sb2.append(this.f5326b.size());
            sb2.append(" observers. Error: ");
            sb2.append(th2 != null);
            Log.d("CameraPresenceSrc", sb2.toString());
            for (a aVar : this.f5326b) {
                aVar.f5330a.execute(new RunnableC0950a(0, th2, aVar, listUnmodifiableList));
            }
        }
    }
}
