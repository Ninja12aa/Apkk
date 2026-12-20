package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6 f17633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A4 f17634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f17635c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17636d = new HashMap();

    public P6(P6 p10, A4 a10) {
        this.f17633a = p10;
        this.f17634b = a10;
    }

    public final InterfaceC1858s4 a(InterfaceC1858s4 interfaceC1858s4) {
        return this.f17634b.b(this, interfaceC1858s4);
    }

    public final InterfaceC1858s4 b(X0 x10) {
        InterfaceC1858s4 interfaceC1858s4B = InterfaceC1858s4.f18327X2;
        Iterator itH = x10.h();
        while (itH.hasNext()) {
            interfaceC1858s4B = this.f17634b.b(this, x10.p(((Integer) itH.next()).intValue()));
            if (interfaceC1858s4B instanceof R1) {
                break;
            }
        }
        return interfaceC1858s4B;
    }

    public final P6 c() {
        return new P6(this, this.f17634b);
    }

    public final boolean d(String str) {
        if (this.f17635c.containsKey(str)) {
            return true;
        }
        P6 p10 = this.f17633a;
        if (p10 != null) {
            return p10.d(str);
        }
        return false;
    }

    public final void e(String str, InterfaceC1858s4 interfaceC1858s4) {
        P6 p10;
        HashMap map = this.f17635c;
        if (!map.containsKey(str) && (p10 = this.f17633a) != null && p10.d(str)) {
            p10.e(str, interfaceC1858s4);
        } else {
            if (this.f17636d.containsKey(str)) {
                return;
            }
            if (interfaceC1858s4 == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC1858s4);
            }
        }
    }

    public final void f(String str, InterfaceC1858s4 interfaceC1858s4) {
        if (this.f17636d.containsKey(str)) {
            return;
        }
        HashMap map = this.f17635c;
        if (interfaceC1858s4 == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC1858s4);
        }
    }

    public final InterfaceC1858s4 g(String str) {
        HashMap map = this.f17635c;
        if (map.containsKey(str)) {
            return (InterfaceC1858s4) map.get(str);
        }
        P6 p10 = this.f17633a;
        if (p10 != null) {
            return p10.g(str);
        }
        throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.l(str, " is not defined"));
    }
}
