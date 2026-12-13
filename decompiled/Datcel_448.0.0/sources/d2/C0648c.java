package d2;

import O6.r;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import c2.InterfaceC0519a;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.s;
import x7.C1502k;
import y7.o;

/* renamed from: d2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0648c implements InterfaceC0519a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f11420a;

    /* renamed from: b, reason: collision with root package name */
    public final X1.b f11421b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f11422c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11423d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f11424e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f11425f = new LinkedHashMap();

    public C0648c(WindowLayoutComponent windowLayoutComponent, X1.b bVar) {
        this.f11420a = windowLayoutComponent;
        this.f11421b = bVar;
    }

    @Override // c2.InterfaceC0519a
    public final void a(r rVar) {
        ReentrantLock reentrantLock = this.f11422c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11424e;
        try {
            Context context = (Context) linkedHashMap.get(rVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f11423d;
            C0651f c0651f = (C0651f) linkedHashMap2.get(context);
            if (c0651f == null) {
                return;
            }
            ReentrantLock reentrantLock2 = c0651f.f11431b;
            reentrantLock2.lock();
            LinkedHashSet linkedHashSet = c0651f.f11433d;
            try {
                linkedHashSet.remove(rVar);
                reentrantLock2.unlock();
                linkedHashMap.remove(rVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap2.remove(context);
                    Y1.c cVar = (Y1.c) this.f11425f.remove(c0651f);
                    if (cVar != null) {
                        cVar.f7820a.invoke(cVar.f7821b, cVar.f7822c);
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

    @Override // c2.InterfaceC0519a
    public final void b(Context context, L1.b bVar, r rVar) {
        C1502k c1502k;
        ReentrantLock reentrantLock = this.f11422c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11423d;
        try {
            C0651f c0651f = (C0651f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f11424e;
            if (c0651f != null) {
                c0651f.b(rVar);
                linkedHashMap2.put(rVar, context);
                c1502k = C1502k.f17666a;
            } else {
                c1502k = null;
            }
            if (c1502k == null) {
                C0651f c0651f2 = new C0651f(context);
                linkedHashMap.put(context, c0651f2);
                linkedHashMap2.put(rVar, context);
                c0651f2.b(rVar);
                if (!(context instanceof Activity)) {
                    c0651f2.accept(new WindowLayoutInfo(o.f17859a));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.f11425f.put(c0651f2, this.f11421b.a(this.f11420a, s.a(WindowLayoutInfo.class), (Activity) context, new C0647b(1, c0651f2, C0651f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0)));
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
