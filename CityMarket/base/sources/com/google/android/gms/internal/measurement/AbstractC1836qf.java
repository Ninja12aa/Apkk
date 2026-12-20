package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.common.collect.AbstractC2396u;
import com.google.common.collect.AbstractC2397v;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.qf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1836qf implements Vf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vf f18287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f18288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f18291e;

    public AbstractC1836qf(String str, Vf vf, Uf uf) {
        str.getClass();
        this.f18290d = str;
        this.f18287a = vf;
        this.f18288b = vf.zzc();
        this.f18289c = vf.zzd();
        uf.getClass();
        this.f18291e = Thread.currentThread();
    }

    public AbstractC1836qf(String str, UUID uuid, String str2, Uf uf) {
        str.getClass();
        this.f18290d = str;
        this.f18287a = null;
        this.f18288b = uuid;
        this.f18289c = str2;
        uf.getClass();
        this.f18291e = Thread.currentThread();
    }

    public static String a(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Uf ufB = Cf.b();
        Vf vf = ufB.f17749b;
        String str = this.f18290d;
        if (vf == null) {
            throw new C1971yf(Dc.a.m(new StringBuilder(String.valueOf(str).length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == vf) {
            Cf.a(ufB, vf.zzb());
            this.f18291e = null;
            return;
        }
        String strZze = vf.zze();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(strZze).length() + 1);
        Dc.a.q(sb2, "Tried to end span ", str, ", but that span is not the current span. The current span is ", strZze);
        sb2.append('.');
        throw new C1988zf(sb2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    public final String toString() {
        int i10;
        int i11;
        Sf sf;
        Qf qf;
        AtomicReference atomicReference = Cf.f17330a;
        Vf vfZzb = this;
        int i12 = 0;
        int length = 0;
        while (vfZzb != null) {
            i12++;
            length += vfZzb.zze().length();
            vfZzb = vfZzb.zzb();
            if (vfZzb != null) {
                length += 4;
            }
        }
        if (i12 > 250) {
            String[] strArr = new String[i12];
            Vf vfZzb2 = this;
            for (int i13 = i12 - 1; i13 >= 0; i13--) {
                strArr[i13] = vfZzb2.zze();
                vfZzb2 = vfZzb2.zzb();
            }
            AbstractC2396u.a aVar = new AbstractC2396u.a();
            com.google.common.collect.l0 it = (i12 != 0 ? i12 != 1 ? AbstractC2397v.p(i12, (Object[]) strArr.clone()) : new com.google.common.collect.c0(strArr[0]) : com.google.common.collect.X.f20821j).iterator();
            int i14 = 0;
            while (it.hasNext()) {
                aVar.b(it.next(), Integer.valueOf(i14));
                i14++;
            }
            com.google.common.collect.W wA = aVar.a(true);
            int i15 = i12 >> 2;
            if (wA.f20809f > i15) {
                sf = null;
            } else {
                int[] iArr = new int[i12 + 1];
                for (int i16 = 0; i16 < i12; i16++) {
                    iArr[i16] = ((Integer) wA.get(strArr[i16])).intValue();
                }
                iArr[i12] = wA.f20809f;
                Tf tfA = Tf.a(iArr);
                ArrayDeque arrayDeque = new ArrayDeque();
                Rf rf = tfA.f17726b;
                Qf qf2 = new Qf(rf, 0, -1, -1, null);
                arrayDeque.push(qf2);
                Qf qf3 = qf2;
                while (!arrayDeque.isEmpty()) {
                    Qf qf4 = (Qf) arrayDeque.pop();
                    for (Rf rf2 : qf4.f17660d.f17679d.values()) {
                        int i17 = rf2.f17676a;
                        int i18 = qf4.f17658b;
                        int i19 = qf4.f17659c;
                        int i20 = rf2.f17677b;
                        if (tfA.e(i18, i19, i17, i20)) {
                            qf = new Qf(rf2, qf4.f17657a + 1, i18, i19, null);
                        } else {
                            if (rf2.f17679d.isEmpty()) {
                                int i21 = rf2.f17676a;
                                if (tfA.e(i18, i19, i21, (i21 + i19) - i18)) {
                                    qf = new Qf(rf2, qf4.f17657a + 1, i18, i19, null);
                                }
                            }
                            qf = new Qf(rf2, 1, rf2.f17676a, i20, null);
                        }
                        if (qf3.f17657a < qf.f17657a) {
                            qf3 = qf;
                        }
                        arrayDeque.push(qf);
                    }
                }
                int i22 = qf3.f17659c + 1;
                int[] iArr2 = tfA.f17725a;
                int iMin = Math.min(iArr2.length, i22);
                Rf rf3 = rf;
                int i23 = 0;
                loop6: while (true) {
                    i10 = qf3.f17658b;
                    i11 = iMin - i10;
                    rf3 = (Rf) rf3.f17679d.get(Integer.valueOf(iArr2[(i23 % i11) + i10]));
                    if (rf3 == null) {
                        break;
                    }
                    for (int i24 = rf3.f17676a; i24 < rf3.f17677b + 1 && i24 < iArr2.length; i24++) {
                        if (iArr2[(i23 % i11) + i10] != iArr2[i24]) {
                            break loop6;
                        }
                        i23++;
                    }
                }
                Sf sf2 = new Sf(i10, iMin, i23 / i11);
                if ((sf2.f17699b - sf2.f17698a) * sf2.f17700c < i15) {
                    sf = null;
                } else {
                    sf = sf2;
                }
            }
            String strConcat = "";
            if (sf != null) {
                int i25 = sf.f17698a;
                String strConcat2 = i25 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i25))).concat(" -> ") : "";
                int i26 = sf.f17699b;
                int i27 = sf.f17700c;
                int i28 = ((i26 - i25) * i27) + i25;
                strConcat = i28 < i12 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i28, i12)))) : "";
                String strJoin = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i25, i26));
                Locale locale = Locale.US;
                strConcat = strConcat2 + "{" + strJoin + "}x" + i27 + strConcat;
            }
            if (!strConcat.isEmpty()) {
                return strConcat;
            }
        }
        char[] cArr = new char[length];
        Vf vfZzb3 = this;
        while (vfZzb3 != null) {
            String strZze = vfZzb3.zze();
            length -= strZze.length();
            strZze.getChars(0, strZze.length(), cArr, length);
            vfZzb3 = vfZzb3.zzb();
            if (vfZzb3 != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Thread zza() {
        return this.f18291e;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final Vf zzb() {
        return this.f18287a;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final UUID zzc() {
        return this.f18288b;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final String zzd() {
        return this.f18289c;
    }

    @Override // com.google.android.gms.internal.measurement.Vf
    public final String zze() {
        return this.f18290d;
    }
}
