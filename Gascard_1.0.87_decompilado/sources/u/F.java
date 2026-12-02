package u;

import B.C0034w;
import H.InterfaceC0082j0;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import m4.C1402a;
import t.C1692e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F implements InterfaceC0082j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13132a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f13133b;

    /* renamed from: c, reason: collision with root package name */
    public final C1402a f13134c;

    /* renamed from: d, reason: collision with root package name */
    public final v.p f13135d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f13136e;

    /* JADX WARN: Type inference failed for: r0v0, types: [m4.a, java.lang.Object] */
    public F(Context context, Object obj, LinkedHashSet linkedHashSet) {
        ?? obj2 = new Object();
        this.f13132a = new Object();
        this.f13133b = new HashMap();
        this.f13134c = obj2;
        this.f13136e = context;
        if (obj instanceof v.p) {
            this.f13135d = (v.p) obj;
        } else {
            this.f13135d = v.p.a(context, I.f.a());
        }
        try {
            a(new ArrayList(linkedHashSet));
        } catch (H.N e5) {
            if (e5.getCause() instanceof C0034w) {
                throw ((C0034w) e5.getCause());
            }
            throw new Exception(e5);
        }
    }

    @Override // H.InterfaceC0082j0
    public final void a(List list) {
        HashSet hashSet;
        HashMap hashMap = new HashMap();
        synchronized (this.f13132a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f13133b.keySet());
        }
        try {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                hashMap.put(str, b(str));
            }
            synchronized (this.f13132a) {
                try {
                    HashMap hashMap2 = new HashMap();
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        if (this.f13133b.containsKey(str2)) {
                            hashMap2.put(str2, (j0) this.f13133b.get(str2));
                        } else {
                            hashMap2.put(str2, (j0) hashMap.get(str2));
                        }
                    }
                    this.f13133b.clear();
                    this.f13133b.putAll(hashMap2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (C0034w | RuntimeException e5) {
            throw new Exception("Failed to create SupportedSurfaceCombination", e5);
        }
    }

    public final j0 b(String str) {
        D.b bVar;
        if (Build.VERSION.SDK_INT >= 35) {
            bVar = new C1692e(this.f13136e, str, this.f13135d);
        } else {
            bVar = D.b.f733a;
        }
        D.b bVar2 = bVar;
        return new j0(this.f13136e, str, this.f13135d, this.f13134c, bVar2);
    }
}
