package com.google.gson.internal.bind;

import com.google.gson.l;
import java.util.Date;

/* loaded from: classes.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends l {
    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() == 9) {
            bVar.t();
            return null;
        }
        bVar.v();
        throw null;
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        if (((Date) obj) != null) {
            throw null;
        }
        cVar.i();
    }

    public final String toString() {
        throw null;
    }
}
