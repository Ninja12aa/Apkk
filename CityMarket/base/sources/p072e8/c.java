package p072e8;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p056d8.b;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T extends b> extends p072e8.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p151j8.b f26814e = new p151j8.b(1.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26815b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f26816c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p167k8.a<a<T>> f26817d = new p167k8.a<>(0.0d, 1.0d, 0.0d, 1.0d);

    /* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
    public static class a<T extends b> implements k8.a.b, p056d8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f26818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p151j8.a f26819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LatLng f26820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<T> f26821d;

        private a(T t10) {
            this.f26818a = t10;
            LatLng position = t10.getPosition();
            this.f26820c = position;
            this.f26819b = c.f26814e.b(position);
            this.f26821d = Collections.singleton(t10);
        }

        public /* synthetic */ a(b bVar, int i10) {
            this(bVar);
        }

        @Override // k8.a.b
        /* JADX INFO: renamed from: a */
        public final p119h8.b getF28807b() {
            return this.f26819b;
        }

        @Override // p056d8.a
        public final Collection b() {
            return this.f26821d;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return ((a) obj).f26818a.equals(this.f26818a);
            }
            return false;
        }

        @Override // p056d8.a
        public final int g() {
            return 1;
        }

        @Override // p056d8.a
        public final LatLng getPosition() {
            return this.f26820c;
        }

        public final int hashCode() {
            return this.f26818a.hashCode();
        }
    }

    @Override // p072e8.b
    public final boolean a(T t10) {
        boolean zRemove;
        a aVar = new a(t10, 0);
        synchronized (this.f26817d) {
            try {
                zRemove = this.f26816c.remove(aVar);
                if (zRemove) {
                    this.f26817d.b(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    @Override // p072e8.b
    public final Set<? extends p056d8.a<T>> b(float f10) {
        c<T> cVar = this;
        double d10 = 2.0d;
        double dPow = (((double) cVar.f26815b) / Math.pow(2.0d, (int) f10)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (cVar.f26817d) {
            try {
                Iterator it = cVar.f26816c.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (!hashSet.contains(aVar)) {
                        p151j8.a aVar2 = aVar.f26819b;
                        double d11 = dPow / d10;
                        double d12 = aVar2.f28703a;
                        double d13 = d12 - d11;
                        double d14 = d12 + d11;
                        double d15 = aVar2.f28704b;
                        ArrayList<a> arrayListD = cVar.f26817d.d(new p119h8.a(d13, d14, d15 - d11, d15 + d11));
                        if (arrayListD.size() == 1) {
                            hashSet2.add(aVar);
                            hashSet.add(aVar);
                            map.put(aVar, Double.valueOf(0.0d));
                            d10 = 2.0d;
                        } else {
                            f fVar = new f(aVar.f26818a.getPosition());
                            hashSet2.add(fVar);
                            for (a aVar3 : arrayListD) {
                                Double d16 = (Double) map.get(aVar3);
                                p151j8.a aVar4 = aVar3.f26819b;
                                p151j8.a aVar5 = aVar.f26819b;
                                double d17 = dPow;
                                Iterator it2 = it;
                                a aVar6 = aVar;
                                double d18 = aVar4.f28703a - aVar5.f28703a;
                                double d19 = aVar4.f28704b;
                                HashSet hashSet3 = hashSet;
                                double d20 = d19 - aVar5.f28704b;
                                double d21 = (d20 * d20) + (d18 * d18);
                                if (d16 == null) {
                                    map.put(aVar3, Double.valueOf(d21));
                                    fVar.f26830b.add(aVar3.f26818a);
                                    map2.put(aVar3, fVar);
                                } else if (d16.doubleValue() >= d21) {
                                    ((f) map2.get(aVar3)).f26830b.remove(aVar3.f26818a);
                                    map.put(aVar3, Double.valueOf(d21));
                                    fVar.f26830b.add(aVar3.f26818a);
                                    map2.put(aVar3, fVar);
                                }
                                it = it2;
                                hashSet = hashSet3;
                                dPow = d17;
                                aVar = aVar6;
                            }
                            hashSet.addAll(arrayListD);
                            d10 = 2.0d;
                            cVar = this;
                            it = it;
                            dPow = dPow;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet2;
    }

    @Override // p072e8.b
    public final boolean c(List list) {
        Iterator it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (d((b) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // p072e8.b
    public final boolean d(T t10) {
        boolean zAdd;
        a item = new a(t10, 0);
        synchronized (this.f26817d) {
            try {
                zAdd = this.f26816c.add(item);
                if (zAdd) {
                    p167k8.a<a<T>> aVar = this.f26817d;
                    aVar.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    p119h8.b f28807b = item.getF28807b();
                    if (aVar.f31071a.a(f28807b.f28703a, f28807b.f28704b)) {
                        aVar.a(f28807b.f28703a, f28807b.f28704b, item);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    @Override // p072e8.b
    public final void e() {
        synchronized (this.f26817d) {
            this.f26816c.clear();
            p167k8.a<a<T>> aVar = this.f26817d;
            aVar.f31074d = null;
            LinkedHashSet linkedHashSet = aVar.f31073c;
            if (linkedHashSet != null) {
                linkedHashSet.clear();
            }
        }
    }

    @Override // p072e8.b
    public final boolean f(List list) {
        boolean z10;
        synchronized (this.f26817d) {
            try {
                Iterator it = list.iterator();
                int i10 = 0;
                z10 = false;
                while (it.hasNext()) {
                    a aVar = new a((b) it.next(), i10);
                    if (this.f26816c.remove(aVar)) {
                        this.f26817d.b(aVar);
                        z10 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // p072e8.b
    public final int g() {
        return this.f26815b;
    }
}
