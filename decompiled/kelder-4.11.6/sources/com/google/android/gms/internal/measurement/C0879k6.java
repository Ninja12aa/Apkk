package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.gms.internal.measurement.k6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0879k6 implements Comparable {

    /* renamed from: U, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f7418U = AtomicReferenceFieldUpdater.newUpdater(C0879k6.class, Object.class, "T");

    /* renamed from: S, reason: collision with root package name */
    public final String f7419S;

    /* renamed from: T, reason: collision with root package name */
    public volatile Object f7420T;

    public /* synthetic */ C0879k6(String str, byte[] bArr) {
        this.f7419S = str;
        this.f7420T = bArr;
    }

    public final /* synthetic */ void a(byte[] bArr) {
        byte[][] bArr2;
        int i5 = 0;
        while (true) {
            Object obj = this.f7420T;
            if (!(obj instanceof byte[])) {
                byte[][] bArr3 = (byte[][]) obj;
                while (true) {
                    int length = bArr3.length;
                    if (i5 >= length) {
                        bArr2 = (byte[][]) Arrays.copyOf(bArr3, length + 1);
                        bArr2[length] = bArr;
                        break;
                    } else if (Arrays.equals(bArr, bArr3[i5])) {
                        return;
                    } else {
                        i5++;
                    }
                }
            } else {
                byte[] bArr4 = (byte[]) obj;
                if (Arrays.equals(bArr, bArr4)) {
                    return;
                }
                i5 = 1;
                bArr2 = new byte[][]{bArr4, bArr};
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7418U;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, bArr2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f7419S.compareTo((String) obj);
    }
}
