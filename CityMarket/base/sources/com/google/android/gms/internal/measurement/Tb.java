package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Tb implements Pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f17719a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f17720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f17721c;

    public Tb() {
        new ConcurrentHashMap();
        this.f17720b = new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.f17721c = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0031 A[EDGE_INSN: B:42:0x0031->B:40:0x0031 BREAK  A[LOOP:1: B:12:0x0051->B:45:?], SYNTHETIC] */
    public final void a(AbstractC1754m1 abstractC1754m1, Set set, String str) {
        Sb[] sbArr;
        if (!set.isEmpty() && !this.f17719a.getAndSet(true)) {
            U4.a().f17734a.add(0, new Rb(this, null));
        }
        final byte[] bArrQ = abstractC1754m1.q();
        this.f17720b.compute(str, new BiFunction() { // from class: com.google.android.gms.internal.measurement.Qb
            @Override // java.util.function.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                byte[] bArr = (byte[]) obj2;
                byte[] bArr2 = bArrQ;
                return Arrays.equals(bArr, bArr2) ? bArr : bArr2;
            }
        });
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AtomicReference atomicReference = (AtomicReference) this.f17721c.putIfAbsent((String) it.next(), new AtomicReference(new Sb(str, bArrQ, null)));
            if (atomicReference != null) {
                while (true) {
                    Object obj = atomicReference.get();
                    if (obj instanceof Sb) {
                        Sb sb2 = (Sb) obj;
                        if (str.equals(sb2.f17691a)) {
                            sb2.a(bArrQ);
                            break;
                        }
                        Sb sb3 = new Sb(str, bArrQ, null);
                        sbArr = str.compareTo(sb2.f17691a) < 0 ? new Sb[]{sb3, sb2} : new Sb[]{sb2, sb3};
                        do {
                            if (atomicReference.compareAndSet(obj, sbArr)) {
                                break;
                            }
                        } while (atomicReference.get() == obj);
                    } else {
                        Sb[] sbArr2 = (Sb[]) obj;
                        int iBinarySearch = Arrays.binarySearch(sbArr2, str);
                        if (iBinarySearch >= 0) {
                            sbArr2[iBinarySearch].a(bArrQ);
                            break;
                        }
                        int i10 = ~iBinarySearch;
                        int length = sbArr2.length;
                        int i11 = length + 1;
                        int i12 = length - i10;
                        if (i12 == 0) {
                            sbArr = (Sb[]) Arrays.copyOf(sbArr2, i11);
                        } else {
                            Sb[] sbArr3 = new Sb[i11];
                            System.arraycopy(sbArr2, 0, sbArr3, 0, i10);
                            System.arraycopy(sbArr2, i10, sbArr3, i10 + 1, i12);
                            sbArr = sbArr3;
                        }
                        sbArr[i10] = new Sb(str, bArrQ, null);
                        do {
                            if (atomicReference.compareAndSet(obj, sbArr)) {
                                break;
                                break;
                            }
                        } while (atomicReference.get() == obj);
                    }
                }
            }
        }
    }
}
