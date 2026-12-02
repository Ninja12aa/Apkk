package Y0;

import G5.i;
import W0.j;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements InterfaceC1392a, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final Context f5273a;

    /* renamed from: c, reason: collision with root package name */
    public j f5275c;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f5274b = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f5276d = new LinkedHashSet();

    public f(Context context) {
        this.f5273a = context;
    }

    @Override // m0.InterfaceC1392a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        i.f("value", windowLayoutInfo);
        ReentrantLock reentrantLock = this.f5274b;
        reentrantLock.lock();
        try {
            this.f5275c = e.c(this.f5273a, windowLayoutInfo);
            Iterator it = this.f5276d.iterator();
            while (it.hasNext()) {
                ((InterfaceC1392a) it.next()).accept(this.f5275c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(G.c cVar) {
        ReentrantLock reentrantLock = this.f5274b;
        reentrantLock.lock();
        try {
            j jVar = this.f5275c;
            if (jVar != null) {
                cVar.accept(jVar);
            }
            this.f5276d.add(cVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
