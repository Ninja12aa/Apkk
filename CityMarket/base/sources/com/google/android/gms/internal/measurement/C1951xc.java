package com.google.android.gms.internal.measurement;

import com.google.android.apps.common.proguard.SideEffectFree;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1951xc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f18473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob f18474b;

    public C1951xc(Ob ob2, int i10) {
        this.f18474b = ob2;
        this.f18473a = new AtomicReferenceArray(i10);
    }

    @SideEffectFree
    public final Ub a(int i10, String str, boolean z10) {
        AtomicReferenceArray atomicReferenceArray = this.f18473a;
        Ub ub2 = (Ub) atomicReferenceArray.get(i10);
        if (ub2 != null) {
            return ub2;
        }
        Eb ebA = this.f18474b.a(str, z10);
        while (!atomicReferenceArray.compareAndSet(i10, null, ebA)) {
            if (atomicReferenceArray.get(i10) != null) {
                Ub ub3 = (Ub) atomicReferenceArray.get(i10);
                ub3.getClass();
                return ub3;
            }
        }
        return ebA;
    }

    @SideEffectFree
    public final Ub b(int i10, String str, long j10) {
        AtomicReferenceArray atomicReferenceArray = this.f18473a;
        Ub ub2 = (Ub) atomicReferenceArray.get(i10);
        if (ub2 != null) {
            return ub2;
        }
        Jb jb2 = new Jb("com.google.android.gms.measurement", str, this.f18474b.f17619a, j10);
        while (!atomicReferenceArray.compareAndSet(i10, null, jb2)) {
            if (atomicReferenceArray.get(i10) != null) {
                Ub ub3 = (Ub) atomicReferenceArray.get(i10);
                ub3.getClass();
                return ub3;
            }
        }
        return jb2;
    }

    @SideEffectFree
    public final Ub c(int i10, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = this.f18473a;
        Ub ub2 = (Ub) atomicReferenceArray.get(i10);
        if (ub2 != null) {
            return ub2;
        }
        Lb lb2 = new Lb("com.google.android.gms.measurement", str, this.f18474b.f17619a, str2);
        while (!atomicReferenceArray.compareAndSet(i10, null, lb2)) {
            if (atomicReferenceArray.get(i10) != null) {
                Ub ub3 = (Ub) atomicReferenceArray.get(i10);
                ub3.getClass();
                return ub3;
            }
        }
        return lb2;
    }
}
