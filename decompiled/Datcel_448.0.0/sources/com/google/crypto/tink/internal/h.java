package com.google.crypto.tink.internal;

import N4.X;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public final Class f10758a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f10759b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f10760c;

    public h(Class cls, D4.g... gVarArr) {
        this.f10758a = cls;
        HashMap hashMap = new HashMap();
        for (D4.g gVar : gVarArr) {
            boolean containsKey = hashMap.containsKey(gVar.f1445a);
            Class cls2 = gVar.f1445a;
            if (containsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
            }
            hashMap.put(cls2, gVar);
        }
        if (gVarArr.length > 0) {
            this.f10760c = gVarArr[0].f1445a;
        } else {
            this.f10760c = Void.class;
        }
        this.f10759b = Collections.unmodifiableMap(hashMap);
    }

    public int a() {
        return 1;
    }

    public abstract String b();

    public final Object c(AbstractC0585a abstractC0585a, Class cls) {
        D4.g gVar = (D4.g) this.f10759b.get(cls);
        if (gVar != null) {
            return gVar.a(abstractC0585a);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract g d();

    public abstract X e();

    public abstract AbstractC0585a f(AbstractC0593i abstractC0593i);

    public abstract void g(AbstractC0585a abstractC0585a);
}
