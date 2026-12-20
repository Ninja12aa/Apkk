package p055d7;

import V6.e;
import V6.m;
import V6.p;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.crypto.tink.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyProtoKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class k extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f26536a;

    /* JADX INFO: compiled from: LegacyProtoKey.java */
    public static class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b f26538b;

        private a(String str, c.b bVar) {
            this.f26537a = str;
            this.f26538b = bVar;
        }

        public /* synthetic */ a(String str, c.b bVar, int i10) {
            this(str, bVar);
        }

        @Override // V6.m
        public final boolean a() {
            return this.f26538b != c.b.f21132e;
        }

        public final String toString() {
            return C1443e.o(new StringBuilder("(typeUrl="), this.f26537a, ", outputPrefixType=", this.f26538b.f21135a, ")");
        }
    }

    public k(c cVar, p pVar) {
        d(cVar, pVar);
        this.f26536a = cVar;
    }

    public static void d(c cVar, p pVar) {
        if (!cVar.f21120c.equals(c.a.f21124c)) {
            if (!cVar.f21120c.equals(c.a.f21125d)) {
                return;
            }
        }
        p.a(pVar);
    }

    @Override // V6.e
    public final Integer a() {
        return this.f26536a.f21122e;
    }

    @Override // V6.e
    public final m b() {
        c cVar = this.f26536a;
        return new a(cVar.f21118a, cVar.f21121d, 0);
    }

    public final p166k7.a c() throws GeneralSecurityException {
        c cVar = this.f26536a;
        if (cVar.f21121d.equals(c.b.f21132e)) {
            return p166k7.a.b(new byte[0]);
        }
        c.b bVar = c.b.f21130c;
        c.b bVar2 = cVar.f21121d;
        boolean zEquals = bVar2.equals(bVar);
        Integer num = cVar.f21122e;
        if (zEquals) {
            return v.b(num.intValue());
        }
        if (bVar2.equals(c.b.f21131d) || bVar2.equals(c.b.f21133f)) {
            return v.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }
}
