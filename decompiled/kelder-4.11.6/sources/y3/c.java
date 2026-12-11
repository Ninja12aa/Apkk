package y3;

import E2.m;
import h0.C1438i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import x3.InterfaceC1883b;

/* loaded from: classes.dex */
public final class c extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public final b f12662T;

    /* renamed from: U, reason: collision with root package name */
    public final C1438i f12663U;

    /* renamed from: V, reason: collision with root package name */
    public final ReentrantReadWriteLock f12664V;

    /* renamed from: W, reason: collision with root package name */
    public final ExecutorService f12665W;

    public c(b bVar) {
        super(5);
        this.f12663U = new C1438i(5);
        this.f12664V = new ReentrantReadWriteLock();
        this.f12665W = Executors.newCachedThreadPool();
        this.f12662T = bVar;
    }

    public final Set D(float f6) {
        int i5 = (int) f6;
        Set E5 = E(i5);
        C1438i c1438i = this.f12663U;
        int i6 = i5 + 1;
        Object b2 = c1438i.b(Integer.valueOf(i6));
        ExecutorService executorService = this.f12665W;
        if (b2 == null) {
            executorService.execute(new m(this, i6));
        }
        int i7 = i5 - 1;
        if (c1438i.b(Integer.valueOf(i7)) == null) {
            executorService.execute(new m(this, i7));
        }
        return E5;
    }

    public final Set E(int i5) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock reentrantReadWriteLock2 = this.f12664V;
        reentrantReadWriteLock2.readLock().lock();
        C1438i c1438i = this.f12663U;
        Set set = (Set) c1438i.b(Integer.valueOf(i5));
        reentrantReadWriteLock2.readLock().unlock();
        if (set == null) {
            reentrantReadWriteLock2.writeLock().lock();
            set = (Set) c1438i.b(Integer.valueOf(i5));
            if (set == null) {
                b bVar = this.f12662T;
                double d4 = 2.0d;
                double pow = (bVar.f12659T / Math.pow(2.0d, i5)) / 256.0d;
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                synchronized (bVar.f12661V) {
                    try {
                        for (a aVar : bVar.f12660U) {
                            if (!hashSet.contains(aVar)) {
                                double d6 = d4;
                                D3.a aVar2 = aVar.f12656b;
                                double d7 = pow / d6;
                                ReentrantReadWriteLock reentrantReadWriteLock3 = reentrantReadWriteLock2;
                                double d8 = aVar2.f1210a;
                                double d9 = d8 - d7;
                                double d10 = d8 + d7;
                                double d11 = aVar2.f1211b;
                                B3.a aVar3 = new B3.a(d9, d10, d11 - d7, d11 + d7);
                                E3.b bVar2 = bVar.f12661V;
                                bVar2.getClass();
                                ArrayList arrayList = new ArrayList();
                                bVar2.d(aVar3, arrayList);
                                if (arrayList.size() == 1) {
                                    hashSet2.add(aVar);
                                    hashSet.add(aVar);
                                    hashMap.put(aVar, Double.valueOf(0.0d));
                                    reentrantReadWriteLock2 = reentrantReadWriteLock3;
                                    d4 = d6;
                                } else {
                                    e eVar = new e(aVar.f12655a.getPosition());
                                    hashSet2.add(eVar);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = it;
                                        a aVar4 = (a) it.next();
                                        Double d12 = (Double) hashMap.get(aVar4);
                                        b bVar3 = bVar;
                                        D3.a aVar5 = aVar4.f12656b;
                                        D3.a aVar6 = aVar.f12656b;
                                        double d13 = pow;
                                        double d14 = aVar5.f1210a - aVar6.f1210a;
                                        double d15 = d14 * d14;
                                        double d16 = aVar5.f1211b - aVar6.f1211b;
                                        double d17 = (d16 * d16) + d15;
                                        if (d12 != null) {
                                            if (d12.doubleValue() < d17) {
                                                it = it2;
                                                bVar = bVar3;
                                                pow = d13;
                                            } else {
                                                ((e) hashMap2.get(aVar4)).f12668b.remove(aVar4.f12655a);
                                            }
                                        }
                                        hashMap.put(aVar4, Double.valueOf(d17));
                                        eVar.f12668b.add(aVar4.f12655a);
                                        hashMap2.put(aVar4, eVar);
                                        it = it2;
                                        bVar = bVar3;
                                        pow = d13;
                                    }
                                    hashSet.addAll(arrayList);
                                    reentrantReadWriteLock2 = reentrantReadWriteLock3;
                                    d4 = d6;
                                    bVar = bVar;
                                    pow = pow;
                                }
                            }
                        }
                        reentrantReadWriteLock = reentrantReadWriteLock2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c1438i.c(Integer.valueOf(i5), hashSet2);
                set = hashSet2;
            } else {
                reentrantReadWriteLock = reentrantReadWriteLock2;
            }
            reentrantReadWriteLock.writeLock().unlock();
        }
        return set;
    }

    public final boolean F(InterfaceC1883b interfaceC1883b) {
        boolean remove;
        b bVar = this.f12662T;
        bVar.getClass();
        a aVar = new a(interfaceC1883b);
        synchronized (bVar.f12661V) {
            try {
                remove = bVar.f12660U.remove(aVar);
                if (remove) {
                    bVar.f12661V.b(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (remove) {
            this.f12663U.e(-1);
        }
        return remove;
    }

    public final boolean G(List list) {
        boolean z2;
        b bVar = this.f12662T;
        synchronized (bVar.f12661V) {
            try {
                Iterator it = list.iterator();
                z2 = false;
                while (it.hasNext()) {
                    a aVar = new a((InterfaceC1883b) it.next());
                    if (bVar.f12660U.remove(aVar)) {
                        bVar.f12661V.b(aVar);
                        z2 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f12663U.e(-1);
        }
        return z2;
    }
}
