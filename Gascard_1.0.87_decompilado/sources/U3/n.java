package U3;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements Map.Entry {

    /* renamed from: H, reason: collision with root package name */
    public n f4462H;

    /* renamed from: L, reason: collision with root package name */
    public n f4463L;

    /* renamed from: M, reason: collision with root package name */
    public n f4464M;

    /* renamed from: Q, reason: collision with root package name */
    public n f4465Q;

    /* renamed from: X, reason: collision with root package name */
    public n f4466X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f4467Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f4468Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f4469a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f4470b0;

    public n(boolean z3) {
        this.f4467Y = null;
        this.f4468Z = z3;
        this.f4466X = this;
        this.f4465Q = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f4467Y;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f4469a0;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4467Y;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4469a0;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f4467Y;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.f4469a0;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i6 ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f4468Z) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f4469a0;
        this.f4469a0 = obj;
        return obj2;
    }

    public final String toString() {
        return this.f4467Y + "=" + this.f4469a0;
    }

    public n(boolean z3, n nVar, Object obj, n nVar2, n nVar3) {
        this.f4462H = nVar;
        this.f4467Y = obj;
        this.f4468Z = z3;
        this.f4470b0 = 1;
        this.f4465Q = nVar2;
        this.f4466X = nVar3;
        nVar3.f4465Q = this;
        nVar2.f4466X = this;
    }
}
