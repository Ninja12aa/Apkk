package Y0;

import G5.g;
import G5.q;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import s5.C1686n;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements X0.a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f5263a;

    /* renamed from: b, reason: collision with root package name */
    public final S0.b f5264b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f5265c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f5266d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f5267e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f5268f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, S0.b bVar) {
        this.f5263a = windowLayoutComponent;
        this.f5264b = bVar;
    }

    @Override // X0.a
    public final void a(G.c cVar) {
        LinkedHashMap linkedHashMap = this.f5266d;
        LinkedHashMap linkedHashMap2 = this.f5267e;
        ReentrantLock reentrantLock = this.f5265c;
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
                    T0.d dVar = (T0.d) this.f5268f.remove(fVar);
                    if (dVar != null) {
                        dVar.f4209a.invoke(dVar.f4210b, dVar.f4211c);
                    }
                }
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [Y0.b, G5.g] */
    @Override // X0.a
    public final void b(Context context, J0.d dVar, G.c cVar) {
        C1686n c1686n;
        LinkedHashMap linkedHashMap = this.f5266d;
        ReentrantLock reentrantLock = this.f5265c;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f5267e;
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
                if (context instanceof Activity) {
                    this.f5268f.put(fVar2, this.f5264b.a(this.f5263a, q.a(WindowLayoutInfo.class), (Activity) context, new g(1, fVar2, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0, 0)));
                } else {
                    fVar2.accept(new WindowLayoutInfo(p.f13078H));
                    reentrantLock.unlock();
                    return;
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
