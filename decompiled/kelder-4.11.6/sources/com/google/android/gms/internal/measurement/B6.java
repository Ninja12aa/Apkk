package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import r3.C1714s;
import r3.InterfaceC1721z;

/* loaded from: classes.dex */
public final /* synthetic */ class B6 implements InterfaceC1721z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6752a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6753b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6754c;

    public /* synthetic */ B6(int i5, Object obj, Object obj2) {
        this.f6752a = i5;
        this.f6753b = obj;
        this.f6754c = obj2;
    }

    @Override // r3.InterfaceC1721z
    public final ListenableFuture apply(Object obj) {
        int i5 = 4;
        switch (this.f6752a) {
            case 0:
                E6 e6 = (E6) this.f6753b;
                return ((I5) e6.f6805d.get()).a(new D6(e6, (I6) this.f6754c));
            case 1:
                C0990w7 c0990w7 = (C0990w7) obj;
                n3.h hVar = (n3.h) this.f6753b;
                int size = hVar.size();
                ArrayList arrayList = new ArrayList(size);
                Iterator it = hVar.iterator();
                if (it.hasNext()) {
                    throw AbstractC0020i.h(it);
                }
                C0928p7 c0928p7 = new C0928p7(this, arrayList, size);
                int i6 = X7.f7196a;
                B6 b6 = new B6(i5, I7.a(), c0928p7);
                r3.C c6 = r3.C.f11609S;
                return r3.K.g(r3.K.f(r3.K.g(r3.K.e(c0990w7.f7651a.f7521e.j()), new B6(i5, I7.a(), new B6(3, c0990w7, b6)), c6), new m3.e(), c6), new B6(i5, I7.a(), new C0928p7(this, size, arrayList)), c6);
            case 2:
                C0981v7 c0981v7 = (C0981v7) this.f6753b;
                C1714s c1714s = (C1714s) this.f6754c;
                c0981v7.e((Uri) r3.K.b((ListenableFuture) c0981v7.f7616b), obj);
                synchronized (c0981v7.f7623i) {
                    c0981v7.f7617c = c1714s;
                }
                return r3.K.d(obj);
            case 3:
                return ((C0990w7) this.f6753b).f7651a.f7519c.c((B6) this.f6754c, r3.C.f11609S);
            default:
                W7 w7 = (W7) this.f6753b;
                kotlin.jvm.internal.l.c(w7);
                W7 b2 = I7.b(I7.c(), w7);
                try {
                    ListenableFuture apply = ((InterfaceC1721z) this.f6754c).apply(obj);
                    if (apply != null) {
                        return apply;
                    }
                    throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
                } finally {
                }
        }
    }

    public String toString() {
        switch (this.f6752a) {
            case 4:
                InterfaceC1721z interfaceC1721z = (InterfaceC1721z) this.f6754c;
                StringBuilder sb = new StringBuilder(interfaceC1721z.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(interfaceC1721z);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
