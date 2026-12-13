package com.google.gson.internal.bind;

import B.j;
import com.google.gson.l;
import com.google.gson.m;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends l {

    /* renamed from: b, reason: collision with root package name */
    public static final m f11137b = new AnonymousClass1();

    /* renamed from: a, reason: collision with root package name */
    public final com.google.gson.a f11138a;

    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements m {
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            if (aVar2.f() == Object.class) {
                return new ObjectTypeAdapter(aVar);
            }
            return null;
        }
    }

    public ObjectTypeAdapter(com.google.gson.a aVar) {
        this.f11138a = aVar;
    }

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        Object arrayList;
        Serializable arrayList2;
        int x8 = bVar.x();
        int d4 = j.d(x8);
        if (d4 == 0) {
            bVar.a();
            arrayList = new ArrayList();
        } else if (d4 != 2) {
            arrayList = null;
        } else {
            bVar.b();
            arrayList = new com.google.gson.internal.j(true);
        }
        if (arrayList == null) {
            return d(bVar, x8);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (bVar.k()) {
                String r9 = arrayList instanceof Map ? bVar.r() : null;
                int x9 = bVar.x();
                int d7 = j.d(x9);
                if (d7 == 0) {
                    bVar.a();
                    arrayList2 = new ArrayList();
                } else if (d7 != 2) {
                    arrayList2 = null;
                } else {
                    bVar.b();
                    arrayList2 = new com.google.gson.internal.j(true);
                }
                boolean z8 = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = d(bVar, x9);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(r9, arrayList2);
                }
                if (z8) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    bVar.e();
                } else {
                    bVar.f();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        if (obj == null) {
            cVar.i();
            return;
        }
        Class<?> cls = obj.getClass();
        com.google.gson.a aVar = this.f11138a;
        aVar.getClass();
        l c3 = aVar.c(T5.a.b(cls));
        if (!(c3 instanceof ObjectTypeAdapter)) {
            c3.c(cVar, obj);
        } else {
            cVar.c();
            cVar.f();
        }
    }

    public final Serializable d(U5.b bVar, int i9) {
        int d4 = j.d(i9);
        if (d4 == 5) {
            return bVar.v();
        }
        if (d4 == 6) {
            return Double.valueOf(bVar.o());
        }
        if (d4 == 7) {
            return Boolean.valueOf(bVar.n());
        }
        if (d4 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(U4.e.r(i9)));
        }
        bVar.t();
        return null;
    }
}
