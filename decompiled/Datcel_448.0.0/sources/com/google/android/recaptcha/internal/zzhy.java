package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
import y7.f;
import y7.g;
import y7.o;

/* loaded from: classes.dex */
public final class zzhy {
    private List zza = o.f17859a;

    public final long zza(long[] jArr) {
        Iterator it = g.W(this.zza, f.J(jArr)).iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Long.valueOf(((Number) next).longValue() ^ ((Number) it.next()).longValue());
        }
        return ((Number) next).longValue();
    }

    public final void zzb(long[] jArr) {
        this.zza = f.J(jArr);
    }
}
