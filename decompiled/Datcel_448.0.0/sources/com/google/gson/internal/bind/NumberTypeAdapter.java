package com.google.gson.internal.bind;

import B.j;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;

/* loaded from: classes.dex */
public final class NumberTypeAdapter extends l {

    /* renamed from: a, reason: collision with root package name */
    public static final m f11135a = new m() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            if (aVar2.f() == Number.class) {
                return NumberTypeAdapter.this;
            }
            return null;
        }
    };

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        int x8 = bVar.x();
        int d4 = j.d(x8);
        if (d4 == 5 || d4 == 6) {
            return new com.google.gson.internal.f(bVar.v());
        }
        if (d4 == 8) {
            bVar.t();
            return null;
        }
        throw new k("Expecting number, got: " + U4.e.r(x8) + "; at path " + bVar.h());
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        cVar.o((Number) obj);
    }
}
