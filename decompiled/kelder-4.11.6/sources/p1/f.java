package p1;

import M.p;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;
import n1.C1638j;

/* loaded from: classes.dex */
public final class f implements v0.a, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11481a;

    /* renamed from: c, reason: collision with root package name */
    public C1638j f11483c;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f11482b = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f11484d = new LinkedHashSet();

    public f(Context context) {
        this.f11481a = context;
    }

    @Override // v0.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo value) {
        l.f(value, "value");
        ReentrantLock reentrantLock = this.f11482b;
        reentrantLock.lock();
        try {
            this.f11483c = e.b(this.f11481a, value);
            Iterator it = this.f11484d.iterator();
            while (it.hasNext()) {
                ((v0.a) it.next()).accept(this.f11483c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(p pVar) {
        ReentrantLock reentrantLock = this.f11482b;
        reentrantLock.lock();
        try {
            C1638j c1638j = this.f11483c;
            if (c1638j != null) {
                pVar.accept(c1638j);
            }
            this.f11484d.add(pVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
