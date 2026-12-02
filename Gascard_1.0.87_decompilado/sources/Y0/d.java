package Y0;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements X0.a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f5269a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f5270b = new ReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f5271c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f5272d = new LinkedHashMap();

    public d(WindowLayoutComponent windowLayoutComponent) {
        this.f5269a = windowLayoutComponent;
    }

    @Override // X0.a
    public final void a(G.c cVar) {
        LinkedHashMap linkedHashMap = this.f5271c;
        LinkedHashMap linkedHashMap2 = this.f5272d;
        ReentrantLock reentrantLock = this.f5270b;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(cVar);
            if (context == null) {
                return;
            }
            f fVar = (f) linkedHashMap.get(context);
            if (fVar == null) {
                return;
            }
            LinkedHashSet linkedHashSet = fVar.f5276d;
            ReentrantLock reentrantLock2 = fVar.f5274b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(cVar);
                reentrantLock2.unlock();
                linkedHashMap2.remove(cVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    this.f5269a.removeWindowLayoutInfoListener(fVar);
                }
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // X0.a
    public final void b(Context context, J0.d dVar, G.c cVar) {
        C1686n c1686n;
        LinkedHashMap linkedHashMap = this.f5271c;
        ReentrantLock reentrantLock = this.f5270b;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f5272d;
            if (fVar != null) {
                fVar.b(cVar);
                linkedHashMap2.put(cVar, context);
                c1686n = C1686n.f12852a;
            } else {
                c1686n = null;
            }
            if (c1686n == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(cVar, context);
                fVar2.b(cVar);
                this.f5269a.addWindowLayoutInfoListener(context, fVar2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
