package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzct {
    static boolean zza(Set<?> set, Iterator<?> it) {
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= set.remove(it.next());
        }
        return true == z10;
    }

    static boolean zzb(Set<?> set, Collection<?> collection) {
        collection.getClass();
        if (collection instanceof zzco) {
            collection = ((zzco) collection).zza();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return zza(set, collection.iterator());
        }
        Iterator<?> it = set.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }
}
