package c4;

import B0.AbstractC0050m;
import Y.j;
import f4.C0959a;
import h4.C1037a;
import io.flutter.plugins.googlemaps.C1093u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public final C0782b f6439b;

    /* renamed from: c, reason: collision with root package name */
    public final j f6440c;

    /* renamed from: d, reason: collision with root package name */
    public final ReentrantReadWriteLock f6441d;

    /* renamed from: e, reason: collision with root package name */
    public final ExecutorService f6442e;

    public d(C0782b c0782b) {
        super(3);
        this.f6440c = new j(5);
        this.f6441d = new ReentrantReadWriteLock();
        this.f6442e = Executors.newCachedThreadPool();
        this.f6439b = c0782b;
    }

    public final boolean o(C1093u c1093u) {
        boolean add;
        C0782b c0782b = this.f6439b;
        c0782b.getClass();
        C0781a c0781a = new C0781a(c1093u);
        synchronized (c0782b.f6435d) {
            try {
                add = c0782b.f6434c.add(c0781a);
                if (add) {
                    i4.b bVar = c0782b.f6435d;
                    bVar.getClass();
                    C1037a a6 = c0781a.a();
                    if (bVar.f7741a.a(a6.f7677a, a6.f7678b)) {
                        bVar.a(a6.f7677a, a6.f7678b, c0781a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (add) {
            this.f6440c.c(-1);
        }
        return add;
    }

    public final Set p(float f2) {
        int i6 = (int) f2;
        Set q6 = q(i6);
        int i7 = i6 + 1;
        Integer valueOf = Integer.valueOf(i7);
        j jVar = this.f6440c;
        Object a6 = jVar.a(valueOf);
        ExecutorService executorService = this.f6442e;
        if (a6 == null) {
            executorService.execute(new c(this, i7, 0));
        }
        int i8 = i6 - 1;
        if (jVar.a(Integer.valueOf(i8)) == null) {
            executorService.execute(new c(this, i8, 0));
        }
        return q6;
    }

    public final Set q(int i6) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock reentrantReadWriteLock2 = this.f6441d;
        reentrantReadWriteLock2.readLock().lock();
        j jVar = this.f6440c;
        Set set = (Set) jVar.a(Integer.valueOf(i6));
        reentrantReadWriteLock2.readLock().unlock();
        if (set == null) {
            reentrantReadWriteLock2.writeLock().lock();
            set = (Set) jVar.a(Integer.valueOf(i6));
            if (set == null) {
                C0782b c0782b = this.f6439b;
                double d6 = 2.0d;
                double pow = (c0782b.f6433b / Math.pow(2.0d, i6)) / 256.0d;
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                synchronized (c0782b.f6435d) {
                    try {
                        for (C0781a c0781a : c0782b.f6434c) {
                            if (!hashSet.contains(c0781a)) {
                                double d7 = d6;
                                C1037a c1037a = c0781a.f6430b;
                                double d8 = pow / d7;
                                ReentrantReadWriteLock reentrantReadWriteLock3 = reentrantReadWriteLock2;
                                double d9 = c1037a.f7677a;
                                double d10 = d9 - d8;
                                double d11 = d9 + d8;
                                double d12 = c1037a.f7678b;
                                C0959a c0959a = new C0959a(d10, d11, d12 - d8, d12 + d8);
                                i4.b bVar = c0782b.f6435d;
                                bVar.getClass();
                                ArrayList arrayList = new ArrayList();
                                bVar.c(c0959a, arrayList);
                                if (arrayList.size() == 1) {
                                    hashSet2.add(c0781a);
                                    hashSet.add(c0781a);
                                    hashMap.put(c0781a, Double.valueOf(0.0d));
                                    reentrantReadWriteLock2 = reentrantReadWriteLock3;
                                    d6 = d7;
                                } else {
                                    f fVar = new f(c0781a.f6429a.f8269a.f4867H);
                                    hashSet2.add(fVar);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = it;
                                        C0781a c0781a2 = (C0781a) it.next();
                                        Double d13 = (Double) hashMap.get(c0781a2);
                                        C0782b c0782b2 = c0782b;
                                        C1037a c1037a2 = c0781a2.f6430b;
                                        C1037a c1037a3 = c0781a.f6430b;
                                        double d14 = pow;
                                        double d15 = c1037a2.f7677a - c1037a3.f7677a;
                                        double d16 = d15 * d15;
                                        double d17 = c1037a2.f7678b - c1037a3.f7678b;
                                        double d18 = (d17 * d17) + d16;
                                        if (d13 != null) {
                                            if (d13.doubleValue() < d18) {
                                                it = it2;
                                                c0782b = c0782b2;
                                                pow = d14;
                                            } else {
                                                ((f) hashMap2.get(c0781a2)).f6445b.remove(c0781a2.f6429a);
                                            }
                                        }
                                        hashMap.put(c0781a2, Double.valueOf(d18));
                                        fVar.f6445b.add(c0781a2.f6429a);
                                        hashMap2.put(c0781a2, fVar);
                                        it = it2;
                                        c0782b = c0782b2;
                                        pow = d14;
                                    }
                                    hashSet.addAll(arrayList);
                                    reentrantReadWriteLock2 = reentrantReadWriteLock3;
                                    d6 = d7;
                                    c0782b = c0782b;
                                    pow = pow;
                                }
                            }
                        }
                        reentrantReadWriteLock = reentrantReadWriteLock2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                jVar.b(Integer.valueOf(i6), hashSet2);
                set = hashSet2;
            } else {
                reentrantReadWriteLock = reentrantReadWriteLock2;
            }
            reentrantReadWriteLock.writeLock().unlock();
        }
        return set;
    }

    public final boolean r(C1093u c1093u) {
        boolean remove;
        C0782b c0782b = this.f6439b;
        c0782b.getClass();
        C0781a c0781a = new C0781a(c1093u);
        synchronized (c0782b.f6435d) {
            try {
                remove = c0782b.f6434c.remove(c0781a);
                if (remove) {
                    i4.b bVar = c0782b.f6435d;
                    bVar.getClass();
                    C1037a c1037a = c0781a.f6430b;
                    if (bVar.f7741a.a(c1037a.f7677a, c1037a.f7678b)) {
                        bVar.b(c1037a.f7677a, c1037a.f7678b, c0781a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (remove) {
            this.f6440c.c(-1);
        }
        return remove;
    }
}
