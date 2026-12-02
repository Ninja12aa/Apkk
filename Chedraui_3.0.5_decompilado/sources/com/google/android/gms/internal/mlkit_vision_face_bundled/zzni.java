package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zznh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzni<T extends zznh<T>> {
    private static final zzni zzb = new zzni(true);
    final zzpr<T, Object> zza = new zzpk(16);
    private boolean zzc;

    private zzni() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0039. Please report as an issue. */
    public static int zza(zznh<?> zznhVar, Object obj) {
        zzql zzb2 = zznhVar.zzb();
        zznhVar.zza();
        zznhVar.zze();
        zznhVar.zzd();
        int i = 0;
        for (Object obj2 : (List) obj) {
            int zzC = zzmy.zzC(202056002);
            if (zzb2 == zzql.GROUP) {
                zzny.zzi((zzov) obj2);
                zzC += zzC;
            }
            zzqm zzqmVar = zzqm.INT;
            int i2 = 4;
            switch (zzb2) {
                case DOUBLE:
                    ((Double) obj2).doubleValue();
                    i2 = 8;
                    i += zzC + i2;
                case FLOAT:
                    ((Float) obj2).floatValue();
                    i += zzC + i2;
                case INT64:
                    i2 = zzmy.zzE(((Long) obj2).longValue());
                    i += zzC + i2;
                case UINT64:
                    i2 = zzmy.zzE(((Long) obj2).longValue());
                    i += zzC + i2;
                case INT32:
                    i2 = zzmy.zzx(((Integer) obj2).intValue());
                    i += zzC + i2;
                case FIXED64:
                    ((Long) obj2).longValue();
                    i2 = 8;
                    i += zzC + i2;
                case FIXED32:
                    ((Integer) obj2).intValue();
                    i += zzC + i2;
                case BOOL:
                    ((Boolean) obj2).booleanValue();
                    i2 = 1;
                    i += zzC + i2;
                case STRING:
                    if (obj2 instanceof zzmr) {
                        i2 = zzmy.zzu((zzmr) obj2);
                    } else {
                        i2 = zzmy.zzB((String) obj2);
                    }
                    i += zzC + i2;
                case GROUP:
                    i2 = zzmy.zzw((zzov) obj2);
                    i += zzC + i2;
                case MESSAGE:
                    if (obj2 instanceof zzoc) {
                        i2 = zzmy.zzy((zzoc) obj2);
                    } else {
                        i2 = zzmy.zzz((zzov) obj2);
                    }
                    i += zzC + i2;
                case BYTES:
                    if (obj2 instanceof zzmr) {
                        i2 = zzmy.zzu((zzmr) obj2);
                    } else {
                        i2 = zzmy.zzt((byte[]) obj2);
                    }
                    i += zzC + i2;
                case UINT32:
                    i2 = zzmy.zzD(((Integer) obj2).intValue());
                    i += zzC + i2;
                case ENUM:
                    if (obj2 instanceof zznu) {
                        i2 = zzmy.zzx(((zznu) obj2).zza());
                    } else {
                        i2 = zzmy.zzx(((Integer) obj2).intValue());
                    }
                    i += zzC + i2;
                case SFIXED32:
                    ((Integer) obj2).intValue();
                    i += zzC + i2;
                case SFIXED64:
                    ((Long) obj2).longValue();
                    i2 = 8;
                    i += zzC + i2;
                case SINT32:
                    int intValue = ((Integer) obj2).intValue();
                    i2 = zzmy.zzD((intValue >> 31) ^ (intValue + intValue));
                    i += zzC + i2;
                case SINT64:
                    long longValue = ((Long) obj2).longValue();
                    i2 = zzmy.zzE((longValue >> 63) ^ (longValue + longValue));
                    i += zzC + i2;
                default:
                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
        return i;
    }

    public static <T extends zznh<T>> zzni<T> zzd() {
        return zzb;
    }

    private final void zzm(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (!(value instanceof zzoc)) {
            key.zze();
            Object zze = zze(key);
            if (zze == null) {
                zze = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) zze;
                if (obj instanceof zzpa) {
                    obj = ((zzpa) obj).zzc();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    Object obj2 = new byte[length];
                    System.arraycopy(bArr, 0, obj2, 0, length);
                    obj = obj2;
                }
                list.add(obj);
            }
            this.zza.put(key, zze);
            return;
        }
        throw null;
    }

    private static <T extends zznh<T>> boolean zzn(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() != zzqm.MESSAGE) {
            return true;
        }
        key.zze();
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((zzov) it.next()).zzu()) {
                return false;
            }
        }
        return true;
    }

    private static final int zzo(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzqm.MESSAGE) {
            key.zze();
        }
        return zza(key, value);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void zzp(T t, Object obj) {
        boolean z;
        t.zzb();
        zzny.zze(obj);
        zzql zzqlVar = zzql.DOUBLE;
        zzqm zzqmVar = zzqm.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzmr) || (obj instanceof byte[])) {
                    return;
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zznu)) {
                    return;
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzov) || (obj instanceof zzoc)) {
                    return;
                }
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
            default:
                t.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 202056002, t.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzni) {
            return this.zza.equals(((zzni) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int i = 0;
        for (int i2 = 0; i2 < this.zza.zzb(); i2++) {
            i += zzo(this.zza.zzg(i2));
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            i += zzo(it.next());
        }
        return i;
    }

    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzni<T> clone() {
        zzni<T> zzniVar = new zzni<>();
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry<T, Object> zzg = this.zza.zzg(i);
            zzniVar.zzj(zzg.getKey(), zzg.getValue());
        }
        for (Map.Entry<T, Object> entry : this.zza.zzc()) {
            zzniVar.zzj(entry.getKey(), entry.getValue());
        }
        return zzniVar;
    }

    public final Object zze(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzoc)) {
            return obj;
        }
        throw null;
    }

    public final Iterator<Map.Entry<T, Object>> zzf() {
        return this.zza.entrySet().iterator();
    }

    public final void zzg(T t, Object obj) {
        List list;
        zzp(t, obj);
        Object zze = zze(t);
        if (zze == null) {
            list = new ArrayList();
            this.zza.put(t, list);
        } else {
            list = (List) zze;
        }
        list.add(obj);
    }

    public final void zzh() {
        if (this.zzc) {
            return;
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzi(zzni<T> zzniVar) {
        for (int i = 0; i < zzniVar.zza.zzb(); i++) {
            zzm(zzniVar.zza.zzg(i));
        }
        Iterator<Map.Entry<T, Object>> it = zzniVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzm(it.next());
        }
    }

    public final void zzj(T t, Object obj) {
        t.zze();
        if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((List) obj);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zzp(t, arrayList.get(i));
        }
        this.zza.put(t, arrayList);
    }

    public final boolean zzk() {
        return this.zzc;
    }

    public final boolean zzl() {
        for (int i = 0; i < this.zza.zzb(); i++) {
            if (!zzn(this.zza.zzg(i))) {
                return false;
            }
        }
        Iterator<Map.Entry<T, Object>> it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzn(it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzni(boolean z) {
        zzh();
        zzh();
    }
}
