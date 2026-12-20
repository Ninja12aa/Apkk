package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC1447i f14608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1455q f14609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Q f14610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile AbstractC1447i f14611d;

    public C() {
    }

    public C(C1455q c1455q, AbstractC1447i abstractC1447i) {
        if (c1455q == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (abstractC1447i == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.f14609b = c1455q;
        this.f14608a = abstractC1447i;
    }

    public final Q a(Q q10) {
        if (this.f14610c == null) {
            synchronized (this) {
                if (this.f14610c == null) {
                    try {
                        if (this.f14608a != null) {
                            this.f14610c = q10.i().a(this.f14609b, this.f14608a);
                            this.f14611d = this.f14608a;
                        } else {
                            this.f14610c = q10;
                            this.f14611d = AbstractC1447i.f14717b;
                        }
                    } catch (A unused) {
                        this.f14610c = q10;
                        this.f14611d = AbstractC1447i.f14717b;
                    }
                }
            }
        }
        return this.f14610c;
    }

    public final AbstractC1447i b() {
        if (this.f14611d != null) {
            return this.f14611d;
        }
        AbstractC1447i abstractC1447i = this.f14608a;
        if (abstractC1447i != null) {
            return abstractC1447i;
        }
        synchronized (this) {
            try {
                if (this.f14611d != null) {
                    return this.f14611d;
                }
                if (this.f14610c == null) {
                    this.f14611d = AbstractC1447i.f14717b;
                } else {
                    this.f14611d = this.f14610c.h();
                }
                return this.f14611d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        Q q10 = this.f14610c;
        Q q11 = c10.f14610c;
        if (q10 == null && q11 == null) {
            return b().equals(c10.b());
        }
        if (q10 == null || q11 == null) {
            return q10 != null ? q10.equals(c10.a(q10.g())) : a(q11.g()).equals(q11);
        }
        return q10.equals(q11);
    }

    public int hashCode() {
        return 1;
    }
}
