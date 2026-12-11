package j4;

import android.os.HandlerThread;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: b, reason: collision with root package name */
    public final int f10313b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10314c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f10315d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f10316e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f10317f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f10318g = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f10312a = "Sqflite";

    public i(int i5, int i6) {
        this.f10313b = i5;
        this.f10314c = i6;
    }

    @Override // j4.h
    public final synchronized void b(f fVar) {
        this.f10315d.add(fVar);
        Iterator it = new HashSet(this.f10316e).iterator();
        while (it.hasNext()) {
            e((g) it.next());
        }
    }

    @Override // j4.h
    public final synchronized void c() {
        try {
            Iterator it = this.f10316e.iterator();
            while (it.hasNext()) {
                g gVar = (g) it.next();
                synchronized (gVar) {
                    HandlerThread handlerThread = gVar.f10308c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        gVar.f10308c = null;
                        gVar.f10309d = null;
                    }
                }
            }
            Iterator it2 = this.f10317f.iterator();
            while (it2.hasNext()) {
                g gVar2 = (g) it2.next();
                synchronized (gVar2) {
                    HandlerThread handlerThread2 = gVar2.f10308c;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        gVar2.f10308c = null;
                        gVar2.f10309d = null;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized f d(g gVar) {
        f fVar;
        g gVar2;
        try {
            ListIterator listIterator = this.f10315d.listIterator();
            do {
                if (!listIterator.hasNext()) {
                    return null;
                }
                fVar = (f) listIterator.next();
                gVar2 = fVar.a() != null ? (g) this.f10318g.get(fVar.a()) : null;
                if (gVar2 == null) {
                    break;
                }
            } while (gVar2 != gVar);
            listIterator.remove();
            return fVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(g gVar) {
        try {
            f d4 = d(gVar);
            if (d4 != null) {
                this.f10317f.add(gVar);
                this.f10316e.remove(gVar);
                if (d4.a() != null) {
                    this.f10318g.put(d4.a(), gVar);
                }
                gVar.f10309d.post(new e.c(6, gVar, d4));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // j4.h
    public final synchronized void start() {
        for (int i5 = 0; i5 < this.f10313b; i5++) {
            g gVar = new g(this.f10312a + i5, this.f10314c);
            gVar.a(new e.c(7, this, gVar));
            this.f10316e.add(gVar);
        }
    }
}
