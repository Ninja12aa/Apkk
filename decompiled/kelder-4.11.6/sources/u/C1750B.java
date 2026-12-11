package u;

import java.util.Iterator;
import java.util.Map;
import p.C1670b;

/* renamed from: u.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1750B extends androidx.lifecycle.E {

    /* renamed from: a, reason: collision with root package name */
    public p.f f11845a = new p.f();

    /* renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.E f11846b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11847c;

    public C1750B(Object obj) {
        this.f11847c = obj;
    }

    public final void b(androidx.lifecycle.E e6) {
        androidx.lifecycle.D d4;
        androidx.lifecycle.E e7 = this.f11846b;
        p.f fVar = this.f11845a;
        if (e7 != null && (d4 = (androidx.lifecycle.D) fVar.c(e7)) != null) {
            d4.f6120a.removeObserver(d4);
        }
        this.f11846b = e6;
        C1749A c1749a = new C1749A(this);
        if (e6 == null) {
            throw new NullPointerException("source cannot be null");
        }
        androidx.lifecycle.D d6 = new androidx.lifecycle.D(e6, c1749a);
        androidx.lifecycle.D d7 = (androidx.lifecycle.D) fVar.b(e6, d6);
        if (d7 != null && d7.f6121b != c1749a) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (d7 == null && hasActiveObservers()) {
            e6.observeForever(d6);
        }
    }

    @Override // androidx.lifecycle.C
    public final Object getValue() {
        androidx.lifecycle.E e6 = this.f11846b;
        return e6 == null ? this.f11847c : e6.getValue();
    }

    @Override // androidx.lifecycle.C
    public final void onActive() {
        Iterator it = this.f11845a.iterator();
        while (true) {
            C1670b c1670b = (C1670b) it;
            if (!c1670b.hasNext()) {
                return;
            }
            androidx.lifecycle.D d4 = (androidx.lifecycle.D) ((Map.Entry) c1670b.next()).getValue();
            d4.f6120a.observeForever(d4);
        }
    }

    @Override // androidx.lifecycle.C
    public final void onInactive() {
        Iterator it = this.f11845a.iterator();
        while (true) {
            C1670b c1670b = (C1670b) it;
            if (!c1670b.hasNext()) {
                return;
            }
            androidx.lifecycle.D d4 = (androidx.lifecycle.D) ((Map.Entry) c1670b.next()).getValue();
            d4.f6120a.removeObserver(d4);
        }
    }
}
