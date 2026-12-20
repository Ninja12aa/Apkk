package n9;

import java.io.Serializable;

/* loaded from: classes3.dex */
final class p implements h, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private z9.a f31757a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f31758b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f31759c;

    public p(z9.a aVar, Object obj) {
        aa.k.f(aVar, "initializer");
        this.f31757a = aVar;
        this.f31758b = s.f31760a;
        this.f31759c = obj == null ? this : obj;
    }

    public boolean a() {
        return this.f31758b != s.f31760a;
    }

    @Override // n9.h
    public Object getValue() {
        Object obj;
        Object obj2 = this.f31758b;
        s sVar = s.f31760a;
        if (obj2 != sVar) {
            return obj2;
        }
        synchronized (this.f31759c) {
            obj = this.f31758b;
            if (obj == sVar) {
                z9.a aVar = this.f31757a;
                aa.k.c(aVar);
                obj = aVar.b();
                this.f31758b = obj;
                this.f31757a = null;
            }
        }
        return obj;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ p(z9.a aVar, Object obj, int i10, aa.g gVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
