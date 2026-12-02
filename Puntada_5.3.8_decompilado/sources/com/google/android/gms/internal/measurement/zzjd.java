package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzjd {
    private static final zzjd zzb = new zzjd(true);
    final zzlm zza;
    private boolean zzc;
    private boolean zzd;

    static int zza(zzmn zzmnVar, int i, Object obj) {
        int zzi = zzit.zzi(i);
        if (zzmnVar == zzmn.zzj) {
            zzjm.zza((zzkt) obj);
            zzi <<= 1;
        }
        return zzi + zza(zzmnVar, obj);
    }

    private static int zza(zzmn zzmnVar, Object obj) {
        switch (zzjc.zzb[zzmnVar.ordinal()]) {
            case 1:
                return zzit.zza(((Double) obj).doubleValue());
            case 2:
                return zzit.zza(((Float) obj).floatValue());
            case 3:
                return zzit.zzd(((Long) obj).longValue());
            case 4:
                return zzit.zzg(((Long) obj).longValue());
            case 5:
                return zzit.zzf(((Integer) obj).intValue());
            case 6:
                return zzit.zzc(((Long) obj).longValue());
            case 7:
                return zzit.zze(((Integer) obj).intValue());
            case 8:
                return zzit.zza(((Boolean) obj).booleanValue());
            case 9:
                return zzit.zzb((zzkt) obj);
            case 10:
                return zzit.zzc((zzkt) obj);
            case 11:
                if (obj instanceof zzia) {
                    return zzit.zzb((zzia) obj);
                }
                return zzit.zzb((String) obj);
            case 12:
                if (obj instanceof zzia) {
                    return zzit.zzb((zzia) obj);
                }
                return zzit.zza((byte[]) obj);
            case 13:
                return zzit.zzj(((Integer) obj).intValue());
            case 14:
                return zzit.zzg(((Integer) obj).intValue());
            case 15:
                return zzit.zze(((Long) obj).longValue());
            case 16:
                return zzit.zzh(((Integer) obj).intValue());
            case 17:
                return zzit.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzjp) {
                    return zzit.zzd(((zzjp) obj).zza());
                }
                return zzit.zzd(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzjf zzjfVar, Object obj) {
        zzmn zzb2 = zzjfVar.zzb();
        int zza = zzjfVar.zza();
        if (zzjfVar.zze()) {
            List list = (List) obj;
            int i = 0;
            if (zzjfVar.zzd()) {
                if (list.isEmpty()) {
                    return 0;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i += zza(zzb2, it.next());
                }
                return zzit.zzi(zza) + i + zzit.zzj(i);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                i += zza(zzb2, zza, it2.next());
            }
            return i;
        }
        return zza(zzb2, zza, obj);
    }

    public final int zza() {
        int i = 0;
        for (int i2 = 0; i2 < this.zza.zza(); i2++) {
            i += zza(this.zza.zza(i2));
        }
        Iterator it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            i += zza((Map.Entry) it.next());
        }
        return i;
    }

    private static int zza(Map.Entry entry) {
        Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final /* synthetic */ Object clone() {
        zzjd zzjdVar = new zzjd();
        for (int i = 0; i < this.zza.zza(); i++) {
            Map.Entry zza = this.zza.zza(i);
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zza.getKey());
            zzjdVar.zzb(null, zza.getValue());
        }
        for (Map.Entry entry : this.zza.zzb()) {
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
            zzjdVar.zzb(null, entry.getValue());
        }
        zzjdVar.zzd = this.zzd;
        return zzjdVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Iterator zzc() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzd) {
            return new zzjy(this.zza.zzc().iterator());
        }
        return this.zza.zzc().iterator();
    }

    public final Iterator zzd() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzd) {
            return new zzjy(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    private zzjd() {
        this.zza = new zzlp();
    }

    private zzjd(zzlm zzlmVar) {
        this.zza = zzlmVar;
        zze();
    }

    private zzjd(boolean z) {
        this(new zzlp());
        zze();
    }

    public final void zze() {
        if (this.zzc) {
            return;
        }
        for (int i = 0; i < this.zza.zza(); i++) {
            Map.Entry zza = this.zza.zza(i);
            if (zza.getValue() instanceof zzjk) {
                ((zzjk) zza.getValue()).zzck();
            }
        }
        this.zza.zzd();
        this.zzc = true;
    }

    public final void zza(zzjd zzjdVar) {
        for (int i = 0; i < zzjdVar.zza.zza(); i++) {
            zzb(zzjdVar.zza.zza(i));
        }
        Iterator it = zzjdVar.zza.zzb().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private final void zzb(Map.Entry entry) {
        Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
        entry.getValue();
        throw null;
    }

    private final void zzb(zzjf zzjfVar, Object obj) {
        if (zzjfVar.zze()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                zzc(zzjfVar, obj2);
            }
            obj = arrayList;
        } else {
            zzc(zzjfVar, obj);
        }
        this.zza.put(zzjfVar, obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.measurement.zzkt) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.measurement.zzjp) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if ((r6 instanceof byte[]) == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zzc(zzjf zzjfVar, Object obj) {
        boolean z;
        zzmn zzb2 = zzjfVar.zzb();
        zzjm.zza(obj);
        switch (zzjc.zza[zzb2.zzb().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzia)) {
                    break;
                }
                z = true;
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                    break;
                }
                z = true;
                break;
            case 9:
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjfVar.zza()), zzjfVar.zzb().zzb(), obj.getClass().getName()));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzjd) {
            return this.zza.equals(((zzjd) obj).zza);
        }
        return false;
    }

    public final boolean zzg() {
        for (int i = 0; i < this.zza.zza(); i++) {
            if (!zzc(this.zza.zza(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            if (!zzc((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzc(Map.Entry entry) {
        Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
        throw null;
    }
}
