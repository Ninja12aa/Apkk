package com.medallia.digital.mobilesdk;

import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2529g0 extends D0<CustomParameter> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, CustomParameter> f24751f;

    public C2529g0(M m10) {
        super(m10);
        this.f24751f = new HashMap<>();
    }

    public void a(CustomParameter customParameter) {
        this.f24751f.put(customParameter.b(), customParameter);
    }

    @Override // com.medallia.digital.mobilesdk.L
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(CustomParameter customParameter) {
        super.a(customParameter);
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > set custom params: ", customParameter.toString()));
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24335E;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public ValueType g() {
        if (f().c() == null) {
            return ValueType.TypeString;
        }
        if (f().c() instanceof Integer) {
            return ValueType.TypeInteger;
        }
        if (f().c() instanceof Double) {
            return ValueType.TypeDouble;
        }
        if (f().c() instanceof Long) {
            return ValueType.TypeLong;
        }
        if (f().c() instanceof Boolean) {
            return ValueType.TypeBoolean;
        }
        return f().c() instanceof Float ? ValueType.TypeDouble : ValueType.TypeString;
    }

    public void j() {
        this.f24751f.clear();
    }

    public HashMap<String, CustomParameter> k() {
        return this.f24751f;
    }
}
