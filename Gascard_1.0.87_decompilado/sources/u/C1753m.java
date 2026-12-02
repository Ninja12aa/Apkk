package u;

import B.C0023l0;
import B.C0032u;
import H.C0073f;
import O2.AbstractC0163a8;
import O2.X7;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import v.C1821a;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1753m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13315a;

    /* renamed from: b, reason: collision with root package name */
    public final C1931a f13316b;

    /* renamed from: c, reason: collision with root package name */
    public final C0073f f13317c;

    /* renamed from: d, reason: collision with root package name */
    public final H.M f13318d;

    /* renamed from: e, reason: collision with root package name */
    public final v.p f13319e;

    /* renamed from: f, reason: collision with root package name */
    public final V f13320f;

    /* renamed from: g, reason: collision with root package name */
    public final long f13321g;

    /* renamed from: i, reason: collision with root package name */
    public final B.C f13323i;
    public final B.n0 j;

    /* renamed from: k, reason: collision with root package name */
    public final C0032u f13324k;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f13322h = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public final Object f13325l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f13326m = new ArrayList();

    public C1753m(Context context, C0073f c0073f, C0032u c0032u, long j, B.C c6, io.sentry.internal.debugmeta.b bVar) {
        this.f13315a = context;
        this.f13317c = c0073f;
        v.p a6 = v.p.a(context, c0073f.f1309b);
        this.f13319e = a6;
        this.f13320f = V.b(context);
        C1931a c1931a = new C1931a(a6);
        this.f13316b = c1931a;
        H.M m6 = new H.M(c1931a);
        this.f13318d = m6;
        synchronized (c1931a.f14141a) {
            c1931a.f14143c.add(m6);
        }
        this.f13321g = j;
        this.f13323i = c6;
        this.f13324k = c0032u;
        try {
            List asList = Arrays.asList(a6.c());
            this.j = new B.n0(asList, a6, c0073f.f1308a);
            e(asList);
        } catch (C1821a e5) {
            throw new Exception(new Exception(e5));
        }
    }

    public final LinkedHashSet a() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f13325l) {
            linkedHashSet = new LinkedHashSet(this.f13326m);
        }
        return linkedHashSet;
    }

    public final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!str.equals("0") && !str.equals("1")) {
                if (X7.a(str, this.f13319e)) {
                    arrayList2.add(str);
                } else {
                    E1.x.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                }
            } else {
                arrayList2.add(str);
            }
        }
        return arrayList2;
    }

    public final C1737A c(String str) {
        synchronized (this.f13325l) {
            if (!this.f13326m.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        Context context = this.f13315a;
        v.p pVar = this.f13319e;
        C1738B d6 = d(str);
        C1931a c1931a = this.f13316b;
        H.M m6 = this.f13318d;
        C0073f c0073f = this.f13317c;
        return new C1737A(context, pVar, str, d6, c1931a, m6, c0073f.f1308a, c0073f.f1309b, this.f13320f, this.f13321g, this.f13323i);
    }

    public final C1738B d(String str) {
        HashMap hashMap = this.f13322h;
        try {
            C1738B c1738b = (C1738B) hashMap.get(str);
            if (c1738b == null) {
                C1738B c1738b2 = new C1738B(str, this.f13319e);
                hashMap.put(str, c1738b2);
                return c1738b2;
            }
            return c1738b;
        } catch (C1821a e5) {
            throw new Exception(e5);
        }
    }

    public final void e(List list) {
        try {
            ArrayList b6 = b(AbstractC0163a8.b(this, this.f13324k, new ArrayList(list)));
            synchronized (this.f13325l) {
                try {
                    if (this.f13326m.equals(b6)) {
                        return;
                    }
                    E1.x.a("Camera2CameraFactory", "Updated available camera list: " + this.f13326m + " -> " + b6);
                    this.f13326m = b6;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (C0023l0 e5) {
            Log.e("Camera2CameraFactory", "Unable to get backward compatible camera ids", e5);
            throw e5;
        }
    }
}
