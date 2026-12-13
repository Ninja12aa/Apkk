package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class b0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8932a;

    /* renamed from: b, reason: collision with root package name */
    public int f8933b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8934c;

    /* renamed from: d, reason: collision with root package name */
    public Iterator f8935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f8936e;

    public /* synthetic */ b0(AbstractMap abstractMap, int i9) {
        this.f8932a = i9;
        this.f8936e = abstractMap;
    }

    public final Iterator a() {
        switch (this.f8932a) {
            case 0:
                if (this.f8935d == null) {
                    this.f8935d = ((Z) this.f8936e).f8924b.entrySet().iterator();
                }
                break;
            default:
                if (this.f8935d == null) {
                    this.f8935d = ((com.google.protobuf.g0) this.f8936e).f11354c.entrySet().iterator();
                }
                break;
        }
        return this.f8935d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8932a) {
            case 0:
                int i9 = this.f8933b + 1;
                Z z8 = (Z) this.f8936e;
                if (i9 >= z8.f8923a.size()) {
                    if (z8.f8924b.isEmpty() || !a().hasNext()) {
                    }
                }
                break;
            default:
                int i10 = this.f8933b + 1;
                com.google.protobuf.g0 g0Var = (com.google.protobuf.g0) this.f8936e;
                if (i10 >= g0Var.f11353b.size()) {
                    if (g0Var.f11354c.isEmpty() || !a().hasNext()) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8932a) {
            case 0:
                this.f8934c = true;
                int i9 = this.f8933b + 1;
                this.f8933b = i9;
                Z z8 = (Z) this.f8936e;
                if (i9 >= z8.f8923a.size()) {
                    break;
                } else {
                    break;
                }
            default:
                this.f8934c = true;
                int i10 = this.f8933b + 1;
                this.f8933b = i10;
                com.google.protobuf.g0 g0Var = (com.google.protobuf.g0) this.f8936e;
                if (i10 >= g0Var.f11353b.size()) {
                    break;
                } else {
                    break;
                }
        }
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractMap abstractMap = this.f8936e;
        switch (this.f8932a) {
            case 0:
                if (!this.f8934c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f8934c = false;
                int i9 = Z.f8922f;
                Z z8 = (Z) abstractMap;
                z8.b();
                if (this.f8933b >= z8.f8923a.size()) {
                    a().remove();
                    return;
                }
                int i10 = this.f8933b;
                this.f8933b = i10 - 1;
                z8.h(i10);
                return;
            default:
                if (!this.f8934c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f8934c = false;
                int i11 = com.google.protobuf.g0.f11351t;
                com.google.protobuf.g0 g0Var = (com.google.protobuf.g0) abstractMap;
                g0Var.b();
                if (this.f8933b >= g0Var.f11353b.size()) {
                    a().remove();
                    return;
                }
                int i12 = this.f8933b;
                this.f8933b = i12 - 1;
                g0Var.g(i12);
                return;
        }
    }
}
