package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzgc<MessageType extends zzgc<MessageType, BuilderType>, BuilderType extends zzgb<MessageType, BuilderType>> implements zziw {
    protected int zzb = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void zzbs(Iterable<T> iterable, List<? super T> list) {
        zzhz.zza(iterable);
        if (iterable instanceof zzig) {
            List<?> zzh = ((zzig) iterable).zzh();
            zzig zzigVar = (zzig) list;
            int size = list.size();
            for (Object obj : zzh) {
                if (obj == null) {
                    int size2 = zzigVar.size();
                    StringBuilder sb2 = new StringBuilder(37);
                    sb2.append("Element at index ");
                    sb2.append(size2 - size);
                    sb2.append(" is null.");
                    String sb3 = sb2.toString();
                    int size3 = zzigVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(sb3);
                        }
                        zzigVar.remove(size3);
                    }
                } else if (obj instanceof zzgr) {
                    zzigVar.zzf((zzgr) obj);
                } else {
                    zzigVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzjd) {
            list.addAll(iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + iterable.size());
        }
        int size4 = list.size();
        for (T t10 : iterable) {
            if (t10 == null) {
                int size5 = list.size();
                StringBuilder sb4 = new StringBuilder(37);
                sb4.append("Element at index ");
                sb4.append(size5 - size4);
                sb4.append(" is null.");
                String sb5 = sb4.toString();
                int size6 = list.size();
                while (true) {
                    size6--;
                    if (size6 < size4) {
                        throw new NullPointerException(sb5);
                    }
                    list.remove(size6);
                }
            } else {
                list.add(t10);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final zzgr zzbo() {
        try {
            int zzbw = zzbw();
            zzgr zzgrVar = zzgr.zzb;
            byte[] bArr = new byte[zzbw];
            zzgy zzt = zzgy.zzt(bArr);
            zzbv(zzt);
            zzt.zzC();
            return new zzgp(bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    public final byte[] zzbp() {
        try {
            byte[] bArr = new byte[zzbw()];
            zzgy zzt = zzgy.zzt(bArr);
            zzbv(zzt);
            zzt.zzC();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    int zzbq() {
        throw null;
    }

    void zzbr(int i10) {
        throw null;
    }
}
