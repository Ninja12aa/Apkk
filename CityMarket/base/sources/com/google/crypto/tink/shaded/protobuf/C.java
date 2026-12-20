package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2416i f21165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2424q f21166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Q f21167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile AbstractC2416i f21168d;

    public C() {
    }

    public C(C2424q c2424q, AbstractC2416i abstractC2416i) {
        if (c2424q == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (abstractC2416i == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.f21166b = c2424q;
        this.f21165a = abstractC2416i;
    }

    public final Q a(Q q10) {
        if (this.f21167c == null) {
            synchronized (this) {
                if (this.f21167c == null) {
                    try {
                        if (this.f21165a != null) {
                            this.f21167c = q10.i().a(this.f21166b, this.f21165a);
                            this.f21168d = this.f21165a;
                        } else {
                            this.f21167c = q10;
                            this.f21168d = AbstractC2416i.f21305b;
                        }
                    } catch (A unused) {
                        this.f21167c = q10;
                        this.f21168d = AbstractC2416i.f21305b;
                    }
                }
            }
        }
        return this.f21167c;
    }

    public final AbstractC2416i b() {
        if (this.f21168d != null) {
            return this.f21168d;
        }
        AbstractC2416i abstractC2416i = this.f21165a;
        if (abstractC2416i != null) {
            return abstractC2416i;
        }
        synchronized (this) {
            try {
                if (this.f21168d != null) {
                    return this.f21168d;
                }
                if (this.f21167c == null) {
                    this.f21168d = AbstractC2416i.f21305b;
                } else {
                    this.f21168d = this.f21167c.h();
                }
                return this.f21168d;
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
        Q q10 = this.f21167c;
        Q q11 = c10.f21167c;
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
