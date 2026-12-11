package p1;

import G4.s;
import M.p;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.v;
import o1.InterfaceC1660a;

/* renamed from: p1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1674c implements InterfaceC1660a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f11471a;

    /* renamed from: b, reason: collision with root package name */
    public final j1.b f11472b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f11473c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11474d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f11475e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f11476f = new LinkedHashMap();

    public C1674c(WindowLayoutComponent windowLayoutComponent, j1.b bVar) {
        this.f11471a = windowLayoutComponent;
        this.f11472b = bVar;
    }

    @Override // o1.InterfaceC1660a
    public final void a(Context context, X0.c cVar, p pVar) {
        F4.p pVar2;
        ReentrantLock reentrantLock = this.f11473c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11474d;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f11475e;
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
                if (!(context instanceof Activity)) {
                    fVar2.accept(new WindowLayoutInfo(s.f1729S));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.f11476f.put(fVar2, this.f11472b.a(this.f11471a, v.a(WindowLayoutInfo.class), (Activity) context, new C1673b(1, fVar2, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0)));
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // o1.InterfaceC1660a
    public final void b(p pVar) {
        ReentrantLock reentrantLock = this.f11473c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11475e;
        try {
            Context context = (Context) linkedHashMap.get(pVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f11474d;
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
                    k1.d dVar = (k1.d) this.f11476f.remove(fVar);
                    if (dVar != null) {
                        dVar.f10463a.invoke(dVar.f10464b, dVar.f10465c);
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
}
