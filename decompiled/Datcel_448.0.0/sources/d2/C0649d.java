package d2;

import O6.r;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import c2.InterfaceC0519a;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import x7.C1502k;

/* renamed from: d2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0649d implements InterfaceC0519a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f11426a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f11427b = new ReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f11428c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11429d = new LinkedHashMap();

    public C0649d(WindowLayoutComponent windowLayoutComponent) {
        this.f11426a = windowLayoutComponent;
    }

    @Override // c2.InterfaceC0519a
    public final void a(r rVar) {
        ReentrantLock reentrantLock = this.f11427b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11429d;
        try {
            Context context = (Context) linkedHashMap.get(rVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f11428c;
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
                    this.f11426a.removeWindowLayoutInfoListener(c0651f);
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
        ReentrantLock reentrantLock = this.f11427b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f11428c;
        try {
            C0651f c0651f = (C0651f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f11429d;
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
                this.f11426a.addWindowLayoutInfoListener(context, c0651f2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
