package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzax;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzav<FieldDescriptorType extends zzax<FieldDescriptorType>> {
    private static final zzav zzfm = new zzav(true);
    private boolean zzfk;
    private boolean zzfl = false;
    final zzdb<FieldDescriptorType, Object> zzfj = zzdb.zzal(16);

    private zzav() {
    }

    public static <T extends zzax<T>> zzav<T> zzau() {
        return zzfm;
    }

    static int zzb(zzef zzefVar, int i10, Object obj) {
        int zzr = zzaj.zzr(i10);
        if (zzefVar == zzef.zzns) {
            zzbd.zzg((zzck) obj);
            zzr <<= 1;
        }
        return zzr + zzc(zzefVar, obj);
    }

    public static int zzc(zzax<?> zzaxVar, Object obj) {
        zzef zzax = zzaxVar.zzax();
        int zzaw = zzaxVar.zzaw();
        if (!zzaxVar.zzaz()) {
            return zzb(zzax, zzaw, obj);
        }
        int i10 = 0;
        List list = (List) obj;
        if (zzaxVar.zzba()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i10 += zzc(zzax, it.next());
            }
            return zzaj.zzr(zzaw) + i10 + zzaj.zzz(i10);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            i10 += zzb(zzax, zzaw, it2.next());
        }
        return i10;
    }

    private final void zzd(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzbl) {
            value = zzbl.zzbv();
        }
        if (key.zzaz()) {
            Object zzb = zzb((zzav<FieldDescriptorType>) key);
            if (zzb == null) {
                zzb = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) zzb).add(zze(it.next()));
            }
            this.zzfj.zzb((zzdb<FieldDescriptorType, Object>) key, (FieldDescriptorType) zzb);
            return;
        }
        if (key.zzay() != zzem.MESSAGE) {
            this.zzfj.zzb((zzdb<FieldDescriptorType, Object>) key, (FieldDescriptorType) zze(value));
            return;
        }
        Object zzb2 = zzb((zzav<FieldDescriptorType>) key);
        if (zzb2 == null) {
            this.zzfj.zzb((zzdb<FieldDescriptorType, Object>) key, (FieldDescriptorType) zze(value));
        } else {
            this.zzfj.zzb((zzdb<FieldDescriptorType, Object>) key, (FieldDescriptorType) (zzb2 instanceof zzcp ? key.zzb((zzcp) zzb2, (zzcp) value) : key.zzb(((zzck) zzb2).zzbk(), (zzck) value).zzbf()));
        }
    }

    private static int zze(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzay() != zzem.MESSAGE || key.zzaz() || key.zzba()) {
            return zzc((zzax<?>) key, value);
        }
        boolean z10 = value instanceof zzbl;
        int zzaw = entry.getKey().zzaw();
        return z10 ? zzaj.zzc(zzaw, (zzbl) value) : zzaj.zzc(zzaw, (zzck) value);
    }

    public final /* synthetic */ Object clone() {
        zzav zzavVar = new zzav();
        for (int i10 = 0; i10 < this.zzfj.zzcu(); i10++) {
            Map.Entry<FieldDescriptorType, Object> zzam = this.zzfj.zzam(i10);
            zzavVar.zzb((zzav) zzam.getKey(), zzam.getValue());
        }
        for (Map.Entry<FieldDescriptorType, Object> entry : this.zzfj.zzcv()) {
            zzavVar.zzb((zzav) entry.getKey(), entry.getValue());
        }
        zzavVar.zzfl = this.zzfl;
        return zzavVar;
    }

    final Iterator<Map.Entry<FieldDescriptorType, Object>> descendingIterator() {
        return this.zzfl ? new zzbq(this.zzfj.zzcw().iterator()) : this.zzfj.zzcw().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzav) {
            return this.zzfj.equals(((zzav) obj).zzfj);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzfj.hashCode();
    }

    public final boolean isImmutable() {
        return this.zzfk;
    }

    public final boolean isInitialized() {
        for (int i10 = 0; i10 < this.zzfj.zzcu(); i10++) {
            if (!zzc(this.zzfj.zzam(i10))) {
                return false;
            }
        }
        Iterator<Map.Entry<FieldDescriptorType, Object>> it = this.zzfj.zzcv().iterator();
        while (it.hasNext()) {
            if (!zzc(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zzfl ? new zzbq(this.zzfj.entrySet().iterator()) : this.zzfj.entrySet().iterator();
    }

    public final void zzab() {
        if (this.zzfk) {
            return;
        }
        this.zzfj.zzab();
        this.zzfk = true;
    }

    public final int zzav() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.zzfj.zzcu(); i11++) {
            i10 += zze((Map.Entry) this.zzfj.zzam(i11));
        }
        Iterator<Map.Entry<FieldDescriptorType, Object>> it = this.zzfj.zzcv().iterator();
        while (it.hasNext()) {
            i10 += zze((Map.Entry) it.next());
        }
        return i10;
    }

    private zzav(boolean z10) {
        zzab();
    }

    private final Object zzb(FieldDescriptorType fielddescriptortype) {
        Object obj = this.zzfj.get(fielddescriptortype);
        return obj instanceof zzbl ? zzbl.zzbv() : obj;
    }

    private static int zzc(zzef zzefVar, Object obj) {
        switch (zzau.zzfi[zzefVar.ordinal()]) {
            case 1:
                return zzaj.zzc(((Double) obj).doubleValue());
            case 2:
                return zzaj.zze(((Float) obj).floatValue());
            case 3:
                return zzaj.zzf(((Long) obj).longValue());
            case 4:
                return zzaj.zzg(((Long) obj).longValue());
            case 5:
                return zzaj.zzs(((Integer) obj).intValue());
            case 6:
                return zzaj.zzi(((Long) obj).longValue());
            case 7:
                return zzaj.zzv(((Integer) obj).intValue());
            case 8:
                return zzaj.zzd(((Boolean) obj).booleanValue());
            case 9:
                return zzaj.zze((zzck) obj);
            case 10:
                return obj instanceof zzbl ? zzaj.zzb((zzbl) obj) : zzaj.zzd((zzck) obj);
            case 11:
                return obj instanceof zzw ? zzaj.zzc((zzw) obj) : zzaj.zzk((String) obj);
            case 12:
                return obj instanceof zzw ? zzaj.zzc((zzw) obj) : zzaj.zzd((byte[]) obj);
            case 13:
                return zzaj.zzt(((Integer) obj).intValue());
            case 14:
                return zzaj.zzw(((Integer) obj).intValue());
            case 15:
                return zzaj.zzj(((Long) obj).longValue());
            case 16:
                return zzaj.zzu(((Integer) obj).intValue());
            case 17:
                return zzaj.zzh(((Long) obj).longValue());
            case 18:
                return obj instanceof zzbg ? zzaj.zzx(((zzbg) obj).zzaw()) : zzaj.zzx(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static Object zze(Object obj) {
        if (obj instanceof zzcp) {
            return ((zzcp) obj).zzcm();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static void zzb(zzaj zzajVar, zzef zzefVar, int i10, Object obj) {
        if (zzefVar == zzef.zzns) {
            zzck zzckVar = (zzck) obj;
            zzbd.zzg(zzckVar);
            zzajVar.zzc(i10, 3);
            zzckVar.zzc(zzajVar);
            zzajVar.zzc(i10, 4);
        }
        zzajVar.zzc(i10, zzefVar.zzds());
        switch (zzau.zzfi[zzefVar.ordinal()]) {
            case 1:
                zzajVar.zzb(((Double) obj).doubleValue());
                break;
            case 2:
                zzajVar.zzd(((Float) obj).floatValue());
                break;
            case 3:
                zzajVar.zzc(((Long) obj).longValue());
                break;
            case 4:
                zzajVar.zzc(((Long) obj).longValue());
                break;
            case 5:
                zzajVar.zzn(((Integer) obj).intValue());
                break;
            case 6:
                zzajVar.zze(((Long) obj).longValue());
                break;
            case 7:
                zzajVar.zzq(((Integer) obj).intValue());
                break;
            case 8:
                zzajVar.zzc(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzck) obj).zzc(zzajVar);
                break;
            case 10:
                zzajVar.zzc((zzck) obj);
                break;
            case 11:
                if (!(obj instanceof zzw)) {
                    zzajVar.zzj((String) obj);
                    break;
                } else {
                    zzajVar.zzb((zzw) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof zzw)) {
                    byte[] bArr = (byte[]) obj;
                    zzajVar.zze(bArr, 0, bArr.length);
                    break;
                } else {
                    zzajVar.zzb((zzw) obj);
                    break;
                }
            case 13:
                zzajVar.zzo(((Integer) obj).intValue());
                break;
            case 14:
                zzajVar.zzq(((Integer) obj).intValue());
                break;
            case 15:
                zzajVar.zze(((Long) obj).longValue());
                break;
            case 16:
                zzajVar.zzp(((Integer) obj).intValue());
                break;
            case 17:
                zzajVar.zzd(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof zzbg)) {
                    zzajVar.zzn(((Integer) obj).intValue());
                    break;
                } else {
                    zzajVar.zzn(((zzbg) obj).zzaw());
                    break;
                }
        }
    }

    private static boolean zzc(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.zzay() == zzem.MESSAGE) {
            boolean zzaz = key.zzaz();
            Object value = entry.getValue();
            if (zzaz) {
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    if (!((zzck) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                if (!(value instanceof zzck)) {
                    if (value instanceof zzbl) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzck) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void zzb(zzav<FieldDescriptorType> zzavVar) {
        for (int i10 = 0; i10 < zzavVar.zzfj.zzcu(); i10++) {
            zzd(zzavVar.zzfj.zzam(i10));
        }
        Iterator<Map.Entry<FieldDescriptorType, Object>> it = zzavVar.zzfj.zzcv().iterator();
        while (it.hasNext()) {
            zzd(it.next());
        }
    }

    private final void zzb(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzaz()) {
            zzb(fielddescriptortype.zzax(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                zzb(fielddescriptortype.zzax(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzbl) {
            this.zzfl = true;
        }
        this.zzfj.zzb((zzdb<FieldDescriptorType, Object>) fielddescriptortype, (FieldDescriptorType) obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zzb(zzef zzefVar, Object obj) {
        boolean z10;
        zzbd.checkNotNull(obj);
        switch (zzau.zzfh[zzefVar.zzdr().ordinal()]) {
            case 1:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 2:
                z10 = obj instanceof Long;
                if (z10) {
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 3:
                z10 = obj instanceof Float;
                if (z10) {
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 4:
                z10 = obj instanceof Double;
                if (z10) {
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 5:
                z10 = obj instanceof Boolean;
                if (z10) {
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 6:
                z10 = obj instanceof String;
                if (z10) {
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 7:
                if ((obj instanceof zzw) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 8:
                if ((obj instanceof Integer) || (obj instanceof zzbg)) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 9:
                if ((obj instanceof zzck) || (obj instanceof zzbl)) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            default:
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }
}
