package com.google.android.gms.internal.places;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzdj implements Iterator {
    private int pos;
    private Iterator zzlz;
    private final /* synthetic */ zzdb zzma;
    private boolean zzmd;

    private zzdj(zzdb zzdbVar) {
        this.zzma = zzdbVar;
        this.pos = -1;
    }

    private final Iterator zzde() {
        Map map;
        if (this.zzlz == null) {
            map = this.zzma.zzlr;
            this.zzlz = map.entrySet().iterator();
        }
        return this.zzlz;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i10 = this.pos + 1;
        list = this.zzma.zzlq;
        if (i10 >= list.size()) {
            map = this.zzma.zzlr;
            if (map.isEmpty() || !zzde().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        Object next;
        List list2;
        this.zzmd = true;
        int i10 = this.pos + 1;
        this.pos = i10;
        list = this.zzma.zzlq;
        if (i10 < list.size()) {
            list2 = this.zzma.zzlq;
            next = list2.get(this.pos);
        } else {
            next = zzde().next();
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (!this.zzmd) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzmd = false;
        this.zzma.zzcx();
        int i10 = this.pos;
        list = this.zzma.zzlq;
        if (i10 >= list.size()) {
            zzde().remove();
            return;
        }
        zzdb zzdbVar = this.zzma;
        int i11 = this.pos;
        this.pos = i11 - 1;
        zzdbVar.zzan(i11);
    }

    /* synthetic */ zzdj(zzdb zzdbVar, zzde zzdeVar) {
        this(zzdbVar);
    }
}
