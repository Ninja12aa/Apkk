package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.k;
import r2.AbstractC1198l;
import y7.f;
import y7.i;
import y7.o;

/* loaded from: classes.dex */
public final class zzgy implements zzgx {
    public static final zzgy zza = new zzgy();

    private zzgy() {
    }

    private static final List zzc(Object obj) {
        boolean z8 = obj instanceof byte[];
        o oVar = o.f17859a;
        int i9 = 0;
        if (z8) {
            byte[] bArr = (byte[]) obj;
            k.f(bArr, "<this>");
            int length = bArr.length;
            if (length == 0) {
                return oVar;
            }
            if (length == 1) {
                return AbstractC1198l.m(Byte.valueOf(bArr[0]));
            }
            ArrayList arrayList = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i9 < length2) {
                arrayList.add(Byte.valueOf(bArr[i9]));
                i9++;
            }
            return arrayList;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            k.f(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 == 0) {
                return oVar;
            }
            if (length3 == 1) {
                return AbstractC1198l.m(Short.valueOf(sArr[0]));
            }
            ArrayList arrayList2 = new ArrayList(sArr.length);
            int length4 = sArr.length;
            while (i9 < length4) {
                arrayList2.add(Short.valueOf(sArr[i9]));
                i9++;
            }
            return arrayList2;
        }
        if (obj instanceof int[]) {
            return f.I((int[]) obj);
        }
        if (obj instanceof long[]) {
            return f.J((long[]) obj);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            k.f(fArr, "<this>");
            int length5 = fArr.length;
            if (length5 == 0) {
                return oVar;
            }
            if (length5 == 1) {
                return AbstractC1198l.m(Float.valueOf(fArr[0]));
            }
            ArrayList arrayList3 = new ArrayList(fArr.length);
            int length6 = fArr.length;
            while (i9 < length6) {
                arrayList3.add(Float.valueOf(fArr[i9]));
                i9++;
            }
            return arrayList3;
        }
        if (!(obj instanceof double[])) {
            return null;
        }
        double[] dArr = (double[]) obj;
        k.f(dArr, "<this>");
        int length7 = dArr.length;
        if (length7 == 0) {
            return oVar;
        }
        if (length7 == 1) {
            return AbstractC1198l.m(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList4 = new ArrayList(dArr.length);
        int length8 = dArr.length;
        while (i9 < length8) {
            arrayList4.add(Double.valueOf(dArr[i9]));
            i9++;
        }
        return arrayList4;
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i9, zzgd zzgdVar, zzue... zzueVarArr) {
        if (zzueVarArr.length != 2) {
            throw new zzce(4, 3, null);
        }
        Object zza2 = zzgdVar.zzc().zza(zzueVarArr[0]);
        if (true != Objects.nonNull(zza2)) {
            zza2 = null;
        }
        if (zza2 == null) {
            throw new zzce(4, 5, null);
        }
        Object zza3 = zzgdVar.zzc().zza(zzueVarArr[1]);
        if (true != Objects.nonNull(zza3)) {
            zza3 = null;
        }
        if (zza3 == null) {
            throw new zzce(4, 5, null);
        }
        zzgdVar.zzc().zze(i9, zzb(zza2, zza3));
    }

    public final Object zzb(Object obj, Object obj2) {
        List zzc = zzc(obj);
        List zzc2 = zzc(obj2);
        if (obj instanceof Number) {
            if (obj2 instanceof Number) {
                return Double.valueOf(Math.pow(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            if (zzc2 != null) {
                ArrayList arrayList = new ArrayList(i.L(zzc2));
                Iterator it = zzc2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Double.valueOf(Math.pow(((Number) it.next()).doubleValue(), ((Number) obj).doubleValue())));
                }
                return arrayList.toArray(new Double[0]);
            }
        }
        if (zzc != null && (obj2 instanceof Number)) {
            ArrayList arrayList2 = new ArrayList(i.L(zzc));
            Iterator it2 = zzc.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(Math.pow(((Number) it2.next()).doubleValue(), ((Number) obj2).doubleValue())));
            }
            return arrayList2.toArray(new Double[0]);
        }
        if (zzc == null || zzc2 == null) {
            throw new zzce(4, 5, null);
        }
        zzgw.zza(this, zzc.size(), zzc2.size());
        int size = zzc.size();
        Double[] dArr = new Double[size];
        for (int i9 = 0; i9 < size; i9++) {
            dArr[i9] = Double.valueOf(Math.pow(((Number) zzc.get(i9)).doubleValue(), ((Number) zzc2.get(i9)).doubleValue()));
        }
        return dArr;
    }
}
