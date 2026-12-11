package p1;

import M.p;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import o1.InterfaceC1660a;

/* loaded from: classes.dex */
public final class d implements InterfaceC1660a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f11477a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f11478b = new ReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f11479c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11480d = new LinkedHashMap();

    public d(WindowLayoutComponent windowLayoutComponent) {
        this.f11477a = windowLayoutComponent;
    }

    @Override // o1.InterfaceC1660a
    public final void a(Context context, X0.c cVar, p pVar) {
        F4.p pVar2;
        ReentrantLock reentrantLock = this.f11478b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11479c;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f11480d;
            if (fVar != null) {
                fVar.b(pVar);
                linkedHashMap2.put(pVar, context);
                pVar2 = F4.p.f1660a;
            } else {
                pVar2 = null;
            }
            if (pVar2 == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(pVar, context);
                fVar2.b(pVar);
                this.f11477a.addWindowLayoutInfoListener(context, fVar2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // o1.InterfaceC1660a
    public final void b(p pVar) {
        ReentrantLock reentrantLock = this.f11478b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11480d;
        try {
            Context context = (Context) linkedHashMap.get(pVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f11479c;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            ReentrantLock reentrantLock2 = fVar.f11482b;
            reentrantLock2.lock();
            LinkedHashSet linkedHashSet = fVar.f11484d;
            try {
                linkedHashSet.remove(pVar);
                reentrantLock2.unlock();
                linkedHashMap.remove(pVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap2.remove(context);
                    this.f11477a.removeWindowLayoutInfoListener(fVar);
                }
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
