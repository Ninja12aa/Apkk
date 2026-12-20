package com.google.common.cache;

import java.io.Serializable;

/* JADX INFO: compiled from: LongAdder.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends m implements Serializable, g {
    @Override // com.google.common.cache.g
    public final void a() {
        b(1L);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    @Override // com.google.common.cache.g
    public final void b(long j10) {
        boolean zA;
        int iNextInt;
        m.b[] bVarArr;
        boolean z10;
        int length;
        boolean z11;
        int length2;
        int length3;
        m.b bVar;
        m.b[] bVarArr2 = this.f20686a;
        if (bVarArr2 == null) {
            long j11 = this.f20687b;
            if (d(j11, j11 + j10)) {
                return;
            }
        }
        ThreadLocal<int[]> threadLocal = m.f20680d;
        int[] iArr = threadLocal.get();
        if (iArr == null || bVarArr2 == null || (length3 = bVarArr2.length) < 1 || (bVar = bVarArr2[(length3 - 1) & iArr[0]]) == null) {
            zA = true;
        } else {
            long j12 = bVar.f20691a;
            zA = bVar.a(j12, j12 + j10);
            if (zA) {
                return;
            }
        }
        if (iArr == null) {
            iArr = new int[1];
            threadLocal.set(iArr);
            iNextInt = m.f20681e.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
        }
        while (true) {
            boolean z12 = false;
            while (true) {
                bVarArr = this.f20686a;
                if (bVarArr != null && (length = bVarArr.length) > 0) {
                    m.b bVar2 = bVarArr[(length - 1) & iNextInt];
                    if (bVar2 != null) {
                        if (zA) {
                            long j13 = bVar2.f20691a;
                            if (bVar2.a(j13, j13 + j10)) {
                                return;
                            }
                            if (length < m.f20682f && this.f20686a == bVarArr) {
                                if (z12) {
                                    if (this.f20688c == 0 && e()) {
                                        break;
                                    }
                                } else {
                                    z12 = true;
                                }
                            }
                        } else {
                            zA = true;
                        }
                        int i10 = iNextInt ^ (iNextInt << 13);
                        int i11 = i10 ^ (i10 >>> 17);
                        iNextInt = i11 ^ (i11 << 5);
                        iArr[0] = iNextInt;
                    } else if (this.f20688c == 0) {
                        m.b bVar3 = new m.b(j10);
                        if (this.f20688c == 0 && e()) {
                            try {
                                m.b[] bVarArr3 = this.f20686a;
                                if (bVarArr3 == null || (length2 = bVarArr3.length) <= 0) {
                                    z11 = false;
                                } else {
                                    int i12 = (length2 - 1) & iNextInt;
                                    if (bVarArr3[i12] == null) {
                                        bVarArr3[i12] = bVar3;
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                }
                                this.f20688c = 0;
                                if (z11) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.f20688c = 0;
                                throw th;
                            }
                        }
                    }
                    z12 = false;
                    int i13 = iNextInt ^ (iNextInt << 13);
                    int i14 = i13 ^ (i13 >>> 17);
                    iNextInt = i14 ^ (i14 << 5);
                    iArr[0] = iNextInt;
                } else if (this.f20688c == 0 && this.f20686a == bVarArr && e()) {
                    try {
                        if (this.f20686a == bVarArr) {
                            m.b[] bVarArr4 = new m.b[2];
                            bVarArr4[iNextInt & 1] = new m.b(j10);
                            this.f20686a = bVarArr4;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.f20688c = 0;
                        if (z10) {
                            return;
                        }
                    } catch (Throwable th2) {
                        this.f20688c = 0;
                        throw th2;
                    }
                } else {
                    long j14 = this.f20687b;
                    if (d(j14, j14 + j10)) {
                        return;
                    }
                }
            }
            try {
                if (this.f20686a == bVarArr) {
                    m.b[] bVarArr5 = new m.b[length << 1];
                    for (int i15 = 0; i15 < length; i15++) {
                        bVarArr5[i15] = bVarArr[i15];
                    }
                    this.f20686a = bVarArr5;
                }
                this.f20688c = 0;
            } catch (Throwable th3) {
                this.f20688c = 0;
                throw th3;
            }
        }
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return g();
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return g();
    }

    public final long g() {
        long j10 = this.f20687b;
        m.b[] bVarArr = this.f20686a;
        if (bVarArr != null) {
            for (m.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f20691a;
                }
            }
        }
        return j10;
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) g();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return g();
    }

    public final String toString() {
        return Long.toString(g());
    }
}
