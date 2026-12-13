package com.google.crypto.tink.internal;

import java.io.IOException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
final class JsonParser$JsonElementTypeAdapter extends com.google.gson.l {
    private JsonParser$JsonElementTypeAdapter() {
    }

    public static com.google.gson.e d(U5.b bVar, int i9) {
        int d4 = B.j.d(i9);
        if (d4 == 5) {
            String v9 = bVar.v();
            if (b.a(v9)) {
                return new com.google.gson.j(v9);
            }
            throw new IOException("illegal characters in string");
        }
        if (d4 == 6) {
            return new com.google.gson.j(new a(bVar.v()));
        }
        if (d4 == 7) {
            return new com.google.gson.j(Boolean.valueOf(bVar.n()));
        }
        if (d4 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(U4.e.r(i9)));
        }
        bVar.t();
        return com.google.gson.g.f11106a;
    }

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        com.google.gson.e bVar2;
        String str;
        com.google.gson.e bVar3;
        int x8 = bVar.x();
        int d4 = B.j.d(x8);
        if (d4 == 0) {
            bVar.a();
            bVar2 = new com.google.gson.b();
        } else if (d4 != 2) {
            bVar2 = null;
        } else {
            bVar.b();
            bVar2 = new com.google.gson.h();
        }
        if (bVar2 == null) {
            return d(bVar, x8);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (bVar.k()) {
                if (bVar2 instanceof com.google.gson.h) {
                    str = bVar.r();
                    if (!b.a(str)) {
                        throw new IOException("illegal characters in string");
                    }
                } else {
                    str = null;
                }
                int x9 = bVar.x();
                int d7 = B.j.d(x9);
                if (d7 == 0) {
                    bVar.a();
                    bVar3 = new com.google.gson.b();
                } else if (d7 != 2) {
                    bVar3 = null;
                } else {
                    bVar.b();
                    bVar3 = new com.google.gson.h();
                }
                boolean z8 = bVar3 != null;
                if (bVar3 == null) {
                    bVar3 = d(bVar, x9);
                }
                if (bVar2 instanceof com.google.gson.b) {
                    ((com.google.gson.b) bVar2).f11105a.add(bVar3);
                } else {
                    com.google.gson.h hVar = (com.google.gson.h) bVar2;
                    if (hVar.f11107a.containsKey(str)) {
                        throw new IOException(U4.e.h("duplicate key: ", str));
                    }
                    hVar.w(str, bVar3);
                }
                if (z8) {
                    arrayDeque.addLast(bVar2);
                    if (arrayDeque.size() > 100) {
                        throw new IOException("too many recursions");
                    }
                    bVar2 = bVar3;
                } else {
                    continue;
                }
            } else {
                if (bVar2 instanceof com.google.gson.b) {
                    bVar.e();
                } else {
                    bVar.f();
                }
                if (arrayDeque.isEmpty()) {
                    return bVar2;
                }
                bVar2 = (com.google.gson.e) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        throw new UnsupportedOperationException("write is not supported");
    }

    public /* synthetic */ JsonParser$JsonElementTypeAdapter(int i9) {
        this();
    }
}
