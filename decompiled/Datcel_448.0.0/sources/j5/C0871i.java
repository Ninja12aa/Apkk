package j5;

import g5.C0764g;

/* renamed from: j5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0871i {

    /* renamed from: a, reason: collision with root package name */
    public g5.o f13397a;

    /* renamed from: b, reason: collision with root package name */
    public C0764g f13398b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0871i.class != obj.getClass()) {
            return false;
        }
        C0871i c0871i = (C0871i) obj;
        if (this.f13397a.equals(c0871i.f13397a)) {
            return this.f13398b.equals(c0871i.f13398b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13398b.hashCode() + (this.f13397a.hashCode() * 31);
    }
}
