package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzeq;
import com.google.android.gms.internal.play_billing.zzer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public abstract class zzer<MessageType extends zzer<MessageType, BuilderType>, BuilderType extends zzeq<MessageType, BuilderType>> implements zzhm {
    protected transient int zza = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public static void zzk(Iterable iterable, List list) {
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof zzhu) {
            ((zzhu) list).zzf(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            Object obj = list2.get(i);
            if (obj != null) {
                list.add(obj);
            } else {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        break;
                    } else {
                        list.remove(size4);
                    }
                }
                throw new NullPointerException(str);
            }
        }
    }

    public final byte[] zzQ() {
        try {
            int zzn = zzn();
            byte[] bArr = new byte[zzn];
            int i = zzfo.zzb;
            zzfl zzflVar = new zzfl(bArr, 0, zzn);
            zzD(zzflVar);
            zzflVar.zzA();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int zzi(zzhw zzhwVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhm
    public final zzfg zzj() {
        try {
            int zzn = zzn();
            zzfg zzfgVar = zzfg.zza;
            byte[] bArr = new byte[zzn];
            int i = zzfo.zzb;
            zzfl zzflVar = new zzfl(bArr, 0, zzn);
            zzD(zzflVar);
            return zzfc.zza(zzflVar, bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }
}
