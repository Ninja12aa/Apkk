package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzfy {
    private static final zzfy zzd = new zzfy(true);
    final zzid zza = new zzhy();
    boolean zzb;
    boolean zzc;

    private zzfy() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(zzjb zzjbVar, int i, Object obj) {
        int zzy = zzfo.zzy(i << 3);
        if (zzjbVar == zzjb.GROUP) {
            zzy += zzy;
        }
        return zzy + zzb(zzjbVar, obj);
    }

    static int zzb(zzjb zzjbVar, Object obj) {
        int zzb;
        int zzy;
        zzjb zzjbVar2 = zzjb.DOUBLE;
        zzjc zzjcVar = zzjc.INT;
        switch (zzjbVar) {
            case DOUBLE:
                ((Double) obj).doubleValue();
                int i = zzfo.zzb;
                return 8;
            case FLOAT:
                ((Float) obj).floatValue();
                int i2 = zzfo.zzb;
                return 4;
            case INT64:
                return zzfo.zzz(((Long) obj).longValue());
            case UINT64:
                return zzfo.zzz(((Long) obj).longValue());
            case INT32:
                return zzfo.zzz(((Integer) obj).intValue());
            case FIXED64:
                ((Long) obj).longValue();
                int i3 = zzfo.zzb;
                return 8;
            case FIXED32:
                ((Integer) obj).intValue();
                int i4 = zzfo.zzb;
                return 4;
            case BOOL:
                ((Boolean) obj).booleanValue();
                int i5 = zzfo.zzb;
                return 1;
            case STRING:
                if (obj instanceof zzfg) {
                    int i6 = zzfo.zzb;
                    zzb = ((zzfg) obj).zzd();
                    zzy = zzfo.zzy(zzb);
                    break;
                } else {
                    int i7 = zzfo.zzb;
                    int i8 = zzix.zza;
                    zzb = zziu.zzb((String) obj);
                    zzy = zzfo.zzy(zzb);
                    break;
                }
            case GROUP:
                return ((zzhm) obj).zzn();
            case MESSAGE:
                if (obj instanceof zzgq) {
                    return ((zzgq) obj).zzc();
                }
                return zzfo.zzx((zzhm) obj);
            case BYTES:
                if (obj instanceof zzfg) {
                    int i9 = zzfo.zzb;
                    zzb = ((zzfg) obj).zzd();
                    zzy = zzfo.zzy(zzb);
                    break;
                } else {
                    int i10 = zzfo.zzb;
                    zzb = ((byte[]) obj).length;
                    zzy = zzfo.zzy(zzb);
                    break;
                }
            case UINT32:
                return zzfo.zzy(((Integer) obj).intValue());
            case ENUM:
                if (obj instanceof zzgi) {
                    return zzfo.zzz(((zzgi) obj).zza());
                }
                return zzfo.zzz(((Integer) obj).intValue());
            case SFIXED32:
                ((Integer) obj).intValue();
                int i11 = zzfo.zzb;
                return 4;
            case SFIXED64:
                ((Long) obj).longValue();
                int i12 = zzfo.zzb;
                return 8;
            case SINT32:
                int intValue = ((Integer) obj).intValue();
                return zzfo.zzy((intValue >> 31) ^ (intValue + intValue));
            case SINT64:
                long longValue = ((Long) obj).longValue();
                return zzfo.zzz((longValue >> 63) ^ (longValue + longValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return zzy + zzb;
    }

    public static int zzc(zzfx zzfxVar, Object obj) {
        zzjb zzb = zzfxVar.zzb();
        int zza = zzfxVar.zza();
        if (zzfxVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            int i = 0;
            if (!zzfxVar.zzd()) {
                int i2 = 0;
                while (i < size) {
                    i2 += zza(zzb, zza, list.get(i));
                    i++;
                }
                return i2;
            }
            if (list.isEmpty()) {
                return 0;
            }
            int i3 = 0;
            while (i < size) {
                i3 += zzb(zzb, list.get(i));
                i++;
            }
            return zzfo.zzy(zza << 3) + i3 + zzfo.zzy(i3);
        }
        return zza(zzb, zza, obj);
    }

    public static zzfy zze() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzi(zzfo zzfoVar, zzjb zzjbVar, int i, Object obj) throws IOException {
        if (zzjbVar != zzjb.GROUP) {
            zzfoVar.zzs(i, zzjbVar.zza());
            zzjc zzjcVar = zzjc.INT;
            switch (zzjbVar) {
                case DOUBLE:
                    zzfoVar.zzk(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                    return;
                case FLOAT:
                    zzfoVar.zzi(Float.floatToRawIntBits(((Float) obj).floatValue()));
                    return;
                case INT64:
                    zzfoVar.zzw(((Long) obj).longValue());
                    return;
                case UINT64:
                    zzfoVar.zzw(((Long) obj).longValue());
                    return;
                case INT32:
                    zzfoVar.zzm(((Integer) obj).intValue());
                    return;
                case FIXED64:
                    zzfoVar.zzk(((Long) obj).longValue());
                    return;
                case FIXED32:
                    zzfoVar.zzi(((Integer) obj).intValue());
                    return;
                case BOOL:
                    zzfoVar.zzb(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                    return;
                case STRING:
                    if (obj instanceof zzfg) {
                        zzfoVar.zzg((zzfg) obj);
                        return;
                    } else {
                        zzfoVar.zzr((String) obj);
                        return;
                    }
                case GROUP:
                    ((zzhm) obj).zzD(zzfoVar);
                    return;
                case MESSAGE:
                    zzfoVar.zzn((zzhm) obj);
                    return;
                case BYTES:
                    if (obj instanceof zzfg) {
                        zzfoVar.zzg((zzfg) obj);
                        return;
                    } else {
                        byte[] bArr = (byte[]) obj;
                        zzfoVar.zze(bArr, 0, bArr.length);
                        return;
                    }
                case UINT32:
                    zzfoVar.zzu(((Integer) obj).intValue());
                    return;
                case ENUM:
                    if (obj instanceof zzgi) {
                        zzfoVar.zzm(((zzgi) obj).zza());
                        return;
                    } else {
                        zzfoVar.zzm(((Integer) obj).intValue());
                        return;
                    }
                case SFIXED32:
                    zzfoVar.zzi(((Integer) obj).intValue());
                    return;
                case SFIXED64:
                    zzfoVar.zzk(((Long) obj).longValue());
                    return;
                case SINT32:
                    int intValue = ((Integer) obj).intValue();
                    zzfoVar.zzu((intValue >> 31) ^ (intValue + intValue));
                    return;
                case SINT64:
                    long longValue = ((Long) obj).longValue();
                    zzfoVar.zzw((longValue >> 63) ^ (longValue + longValue));
                    return;
                default:
                    return;
            }
        }
        zzfoVar.zzs(i, 3);
        ((zzhm) obj).zzD(zzfoVar);
        zzfoVar.zzs(i, 4);
    }

    private static boolean zzk(Map.Entry entry) {
        zzfx zzfxVar = (zzfx) entry.getKey();
        if (zzfxVar.zzc() != zzjc.MESSAGE) {
            return true;
        }
        if (zzfxVar.zze()) {
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!zzl(list.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return zzl(entry.getValue());
    }

    private static boolean zzl(Object obj) {
        if (obj instanceof zzhn) {
            return ((zzhn) obj).zzo();
        }
        if (obj instanceof zzgq) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzm(Map.Entry entry) {
        zzfx zzfxVar = (zzfx) entry.getKey();
        Object value = entry.getValue();
        if (zzfxVar.zzc() != zzjc.MESSAGE || zzfxVar.zze() || zzfxVar.zzd()) {
            return zzc(zzfxVar, value);
        }
        if (value instanceof zzgq) {
            return ((zzgq) value).zza(((zzfx) entry.getKey()).zza());
        }
        int zza = ((zzfx) entry.getKey()).zza();
        int zzy = zzfo.zzy(8);
        return zzy + zzy + zzfo.zzy(16) + zzfo.zzy(zza) + zzfo.zzy(24) + zzfo.zzx((zzhm) value);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void zzn(zzfx zzfxVar, Object obj) {
        boolean z;
        zzfxVar.zzb();
        obj.getClass();
        zzjb zzjbVar = zzjb.DOUBLE;
        zzjc zzjcVar = zzjc.INT;
        switch (r0.zzb()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzfg) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzgi)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzhm) || (obj instanceof zzgq)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzfxVar.zza()), zzfxVar.zzb().zzb(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzfy zzfyVar = new zzfy();
        zzid zzidVar = this.zza;
        int zzc = zzidVar.zzc();
        for (int i = 0; i < zzc; i++) {
            Map.Entry zzg = zzidVar.zzg(i);
            zzfyVar.zzh((zzfx) ((zzhz) zzg).zza(), zzg.getValue());
        }
        for (Map.Entry entry : zzidVar.zzd()) {
            zzfyVar.zzh((zzfx) entry.getKey(), entry.getValue());
        }
        zzfyVar.zzc = this.zzc;
        return zzfyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfy) {
            return this.zza.equals(((zzfy) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzid zzidVar = this.zza;
        int zzc = zzidVar.zzc();
        int i = 0;
        for (int i2 = 0; i2 < zzc; i2++) {
            i += zzm(zzidVar.zzg(i2));
        }
        Iterator it = zzidVar.zzd().iterator();
        while (it.hasNext()) {
            i += zzm((Map.Entry) it.next());
        }
        return i;
    }

    public final Iterator zzf() {
        zzid zzidVar = this.zza;
        if (zzidVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzc) {
            return new zzgo(zzidVar.entrySet().iterator());
        }
        return zzidVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzb) {
            return;
        }
        zzid zzidVar = this.zza;
        int zzc = zzidVar.zzc();
        for (int i = 0; i < zzc; i++) {
            Object value = zzidVar.zzg(i).getValue();
            if (value instanceof zzgg) {
                ((zzgg) value).zzz();
            }
        }
        Iterator it = zzidVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzgg) {
                ((zzgg) value2).zzz();
            }
        }
        zzidVar.zza();
        this.zzb = true;
    }

    public final void zzh(zzfx zzfxVar, Object obj) {
        if (zzfxVar.zze()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzn(zzfxVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        } else {
            zzn(zzfxVar, obj);
        }
        if (obj instanceof zzgq) {
            this.zzc = true;
        }
        this.zza.put(zzfxVar, obj);
    }

    public final boolean zzj() {
        zzid zzidVar = this.zza;
        int zzc = zzidVar.zzc();
        for (int i = 0; i < zzc; i++) {
            if (!zzk(zzidVar.zzg(i))) {
                return false;
            }
        }
        Iterator it = zzidVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzk((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzfy(boolean z) {
        zzg();
        zzg();
    }
}
