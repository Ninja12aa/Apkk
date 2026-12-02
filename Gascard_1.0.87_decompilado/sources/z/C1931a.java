package z;

import B.C0023l0;
import E1.x;
import H.C;
import H.InterfaceC0082j0;
import H.N;
import O2.X7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m0.AbstractC1394c;
import u.C1738B;
import v.C1821a;
import v.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1931a implements InterfaceC0082j0 {

    /* renamed from: b, reason: collision with root package name */
    public final p f14142b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f14141a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public HashMap f14144d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public HashSet f14145e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f14146f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public int f14147g = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f14143c = new ArrayList();

    public C1931a(p pVar) {
        this.f14142b = pVar;
        try {
            a(Arrays.asList(pVar.c()));
        } catch (N | C1821a e5) {
            x.d("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e5);
        }
    }

    @Override // H.InterfaceC0082j0
    public final void a(List list) {
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set set : this.f14142b.f13676a.t()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (X7.a(str, this.f14142b) && X7.a(str2, this.f14142b)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!hashMap.containsKey(str)) {
                                    hashMap.put(str, new ArrayList());
                                }
                                ((List) hashMap.get(str)).add(str2);
                                if (!hashMap.containsKey(str2)) {
                                    hashMap.put(str2, new ArrayList());
                                }
                                ((List) hashMap.get(str2)).add(str);
                            }
                        } catch (C0023l0 unused) {
                            x.a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.f14141a) {
                this.f14144d = hashMap;
                this.f14145e = hashSet;
                x.a("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.f14144d);
            }
        } catch (C1821a e5) {
            throw new Exception("Failed to retrieve concurrent camera id info.", e5);
        }
    }

    public final int b() {
        int i6;
        synchronized (this.f14141a) {
            i6 = this.f14147g;
        }
        return i6;
    }

    public final String c(String str) {
        synchronized (this.f14141a) {
            try {
                if (!this.f14144d.containsKey(str)) {
                    return null;
                }
                List<String> list = (List) this.f14144d.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    Iterator it = this.f14146f.iterator();
                    while (it.hasNext()) {
                        C i6 = ((C) it.next()).i();
                        AbstractC1394c.a("CameraInfo doesn't contain Camera2 implementation.", i6 instanceof C1738B);
                        if (str2.equals(((C1738B) ((C1738B) i6).f13122c.f3867L).f13120a)) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
