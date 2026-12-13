package g5;

import j5.AbstractC0876n;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import l5.C0980c;

/* renamed from: g5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0763f {

    /* renamed from: b, reason: collision with root package name */
    public N f12190b;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f12189a = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public boolean f12191c = false;

    public abstract AbstractC0763f a(l5.i iVar);

    public abstract l5.d b(C0980c c0980c, l5.i iVar);

    public abstract void c(b5.c cVar);

    public abstract void d(l5.d dVar);

    public abstract l5.i e();

    public abstract boolean f(AbstractC0763f abstractC0763f);

    public abstract boolean g(int i9);

    public final void h() {
        N n2;
        int i9 = 0;
        boolean z8 = true;
        if (!this.f12189a.compareAndSet(false, true) || (n2 = this.f12190b) == null) {
            return;
        }
        synchronized (n2.f12165a) {
            try {
                List list = (List) n2.f12165a.get(this);
                int i10 = 0;
                if (list != null) {
                    while (true) {
                        if (i10 >= list.size()) {
                            i10 = 0;
                            break;
                        } else {
                            if (list.get(i10) == this) {
                                list.remove(i10);
                                i10 = 1;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (list.isEmpty()) {
                        n2.f12165a.remove(this);
                    }
                }
                if (i10 == 0 && this.f12191c) {
                    z8 = false;
                }
                AbstractC0876n.c(z8);
                if (!e().c()) {
                    AbstractC0763f a2 = a(l5.i.a(e().f14189a));
                    List list2 = (List) n2.f12165a.get(a2);
                    if (list2 != null) {
                        while (true) {
                            if (i9 >= list2.size()) {
                                break;
                            }
                            if (list2.get(i9) == this) {
                                list2.remove(i9);
                                break;
                            }
                            i9++;
                        }
                        if (list2.isEmpty()) {
                            n2.f12165a.remove(a2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12190b = null;
    }
}
