package za;

import aa.k;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import n9.u;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f36974a;

    /* renamed from: b, reason: collision with root package name */
    private a f36975b;

    /* renamed from: c, reason: collision with root package name */
    private final List f36976c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f36977d;

    /* renamed from: e, reason: collision with root package name */
    private final e f36978e;

    /* renamed from: f, reason: collision with root package name */
    private final String f36979f;

    public d(e eVar, String str) {
        k.f(eVar, "taskRunner");
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f36978e = eVar;
        this.f36979f = str;
        this.f36976c = new ArrayList();
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        dVar.i(aVar, j10);
    }

    public final void a() {
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this.f36978e) {
            try {
                if (b()) {
                    this.f36978e.h(this);
                }
                u uVar = u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f36975b;
        if (aVar != null) {
            k.c(aVar);
            if (aVar.a()) {
                this.f36977d = true;
            }
        }
        boolean z10 = false;
        for (int size = this.f36976c.size() - 1; size >= 0; size--) {
            if (((a) this.f36976c.get(size)).a()) {
                a aVar2 = (a) this.f36976c.get(size);
                if (e.f36982j.a().isLoggable(Level.FINE)) {
                    b.c(aVar2, this, "canceled");
                }
                this.f36976c.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final a c() {
        return this.f36975b;
    }

    public final boolean d() {
        return this.f36977d;
    }

    public final List e() {
        return this.f36976c;
    }

    public final String f() {
        return this.f36979f;
    }

    public final boolean g() {
        return this.f36974a;
    }

    public final e h() {
        return this.f36978e;
    }

    public final void i(a aVar, long j10) {
        k.f(aVar, "task");
        synchronized (this.f36978e) {
            if (!this.f36974a) {
                if (k(aVar, j10, false)) {
                    this.f36978e.h(this);
                }
                u uVar = u.f31761a;
            } else if (aVar.a()) {
                if (e.f36982j.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f36982j.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a aVar, long j10, boolean z10) {
        StringBuilder sb2;
        String str;
        k.f(aVar, "task");
        aVar.e(this);
        long nanoTime = this.f36978e.g().nanoTime();
        long j11 = nanoTime + j10;
        int indexOf = this.f36976c.indexOf(aVar);
        if (indexOf != -1) {
            if (aVar.c() <= j11) {
                if (e.f36982j.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "already scheduled");
                }
                return false;
            }
            this.f36976c.remove(indexOf);
        }
        aVar.g(j11);
        if (e.f36982j.a().isLoggable(Level.FINE)) {
            if (z10) {
                sb2 = new StringBuilder();
                str = "run again after ";
            } else {
                sb2 = new StringBuilder();
                str = "scheduled after ";
            }
            sb2.append(str);
            sb2.append(b.b(j11 - nanoTime));
            b.c(aVar, this, sb2.toString());
        }
        Iterator it = this.f36976c.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (((a) it.next()).c() - nanoTime > j10) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            i10 = this.f36976c.size();
        }
        this.f36976c.add(i10, aVar);
        return i10 == 0;
    }

    public final void l(a aVar) {
        this.f36975b = aVar;
    }

    public final void m(boolean z10) {
        this.f36977d = z10;
    }

    public final void n() {
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this.f36978e) {
            try {
                this.f36974a = true;
                if (b()) {
                    this.f36978e.h(this);
                }
                u uVar = u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f36979f;
    }
}
