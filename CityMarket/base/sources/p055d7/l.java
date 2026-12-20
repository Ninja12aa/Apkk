package p055d7;

import V6.m;
import com.google.crypto.tink.c;
import com.google.crypto.tink.d;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyProtoParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f26539a;

    public l(d dVar) {
        this.f26539a = dVar;
    }

    @Override // V6.m
    public final boolean a() {
        return !this.f26539a.f21140c.equals(c.b.f21132e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        d dVar = ((l) obj).f26539a;
        d dVar2 = this.f26539a;
        return dVar2.f21140c.equals(dVar.f21140c) && dVar2.f21139b.equals(dVar.f21139b) && dVar2.f21138a.equals(dVar.f21138a);
    }

    public final int hashCode() {
        d dVar = this.f26539a;
        return Objects.hash(dVar.f21139b, dVar.f21138a, dVar.f21140c);
    }

    public final String toString() {
        d dVar = this.f26539a;
        return "(typeUrl=" + dVar.f21139b + ", outputPrefixType=" + dVar.f21140c + ")";
    }
}
