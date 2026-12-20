package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzacb;
import com.google.android.libraries.places.internal.zzacc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class zzacc<MessageType extends zzacc<MessageType, BuilderType>, BuilderType extends zzacb<MessageType, BuilderType>> implements zzaer {
    protected int zza = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected static void zzt(Iterable iterable, List list) {
        zzads.zze(iterable);
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + iterable.size());
        }
        int size = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                int size2 = list.size();
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Element at index ");
                sb2.append(size2 - size);
                sb2.append(" is null.");
                String sb3 = sb2.toString();
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(sb3);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(obj);
            }
        }
    }

    int zzr() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzaer
    public final zzacp zzs() {
        try {
            int zzv = zzv();
            zzacp zzacpVar = zzacp.zzb;
            byte[] bArr = new byte[zzv];
            zzacx zzC = zzacx.zzC(bArr);
            zzH(zzC);
            zzC.zzD();
            return new zzacm(bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    void zzu(int i10) {
        throw null;
    }
}
