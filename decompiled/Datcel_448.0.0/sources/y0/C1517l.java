package y0;

import S0.C0265o;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: y0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1517l {

    /* renamed from: a, reason: collision with root package name */
    public final C1523r f17695a;

    /* renamed from: b, reason: collision with root package name */
    public final C1525t f17696b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1515j f17697c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f17698d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque f17699e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f17700f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f17701g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17702h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f17703i;

    public C1517l(Looper looper, C1523r c1523r, InterfaceC1515j interfaceC1515j) {
        this(new CopyOnWriteArraySet(), looper, c1523r, interfaceC1515j, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.f17701g) {
            try {
                if (this.f17702h) {
                    return;
                }
                this.f17698d.add(new C1516k(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        f();
        ArrayDeque arrayDeque = this.f17700f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        C1525t c1525t = this.f17696b;
        if (!c1525t.f17726a.hasMessages(1)) {
            c1525t.getClass();
            C1524s b9 = C1525t.b();
            b9.f17724a = c1525t.f17726a.obtainMessage(1);
            c1525t.getClass();
            Message message = b9.f17724a;
            message.getClass();
            c1525t.f17726a.sendMessageAtFrontOfQueue(message);
            b9.a();
        }
        ArrayDeque arrayDeque2 = this.f17699e;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i9, InterfaceC1514i interfaceC1514i) {
        f();
        this.f17700f.add(new B2.f(new CopyOnWriteArraySet(this.f17698d), i9, 4, interfaceC1514i));
    }

    public final void d() {
        f();
        synchronized (this.f17701g) {
            this.f17702h = true;
        }
        Iterator it = this.f17698d.iterator();
        while (it.hasNext()) {
            C1516k c1516k = (C1516k) it.next();
            InterfaceC1515j interfaceC1515j = this.f17697c;
            c1516k.f17694d = true;
            if (c1516k.f17693c) {
                c1516k.f17693c = false;
                interfaceC1515j.b(c1516k.f17691a, c1516k.f17692b.c());
            }
        }
        this.f17698d.clear();
    }

    public final void e(int i9, InterfaceC1514i interfaceC1514i) {
        c(i9, interfaceC1514i);
        b();
    }

    public final void f() {
        if (this.f17703i) {
            AbstractC1506a.i(Thread.currentThread() == this.f17696b.f17726a.getLooper().getThread());
        }
    }

    public C1517l(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, C1523r c1523r, InterfaceC1515j interfaceC1515j, boolean z8) {
        this.f17695a = c1523r;
        this.f17698d = copyOnWriteArraySet;
        this.f17697c = interfaceC1515j;
        this.f17701g = new Object();
        this.f17699e = new ArrayDeque();
        this.f17700f = new ArrayDeque();
        this.f17696b = c1523r.a(looper, new C0265o(this, 1));
        this.f17703i = z8;
    }
}
