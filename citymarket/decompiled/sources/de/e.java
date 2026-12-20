package de;

import ee.q;
import ee.u;
import java.util.Map;

/* loaded from: classes3.dex */
public class e implements d {

    /* renamed from: a, reason: collision with root package name */
    private final b f26498a;

    /* renamed from: b, reason: collision with root package name */
    private final String f26499b;

    /* renamed from: c, reason: collision with root package name */
    private final String f26500c;

    public e() {
        this("class", "length");
    }

    private g b(Class cls, u uVar) {
        q a10 = uVar.a(this.f26499b);
        return new a(cls, a10 != null ? Integer.parseInt(a10.getValue()) : 0);
    }

    private Class c(f fVar, u uVar) {
        q a10 = uVar.a(this.f26500c);
        Class<?> type = fVar.getType();
        if (type.isArray()) {
            type = type.getComponentType();
        }
        if (a10 == null) {
            return type;
        }
        return this.f26498a.c(a10.getValue());
    }

    @Override // de.d
    public g a(f fVar, u uVar, Map map) {
        Class c10 = c(fVar, uVar);
        Class type = fVar.getType();
        if (type.isArray()) {
            return b(c10, uVar);
        }
        if (type != c10) {
            return new c(c10);
        }
        return null;
    }

    public e(String str, String str2) {
        this.f26498a = new b();
        this.f26499b = str2;
        this.f26500c = str;
    }
}
