package Y7;

import Ie.InterfaceC0682z;
import Ie.d0;
import Ie.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionDetails.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0010\u0011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000e¨\u0006\u0012"}, d2 = {"LY7/E;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "sessionStartTimestampUs", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "seen0", "LIe/d0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;IJLIe/d0;)V", "Companion", "a", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class E {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f9917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9919d;

    /* JADX INFO: compiled from: SessionDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/google/firebase/sessions/SessionDetails.$serializer", "LIe/z;", "LY7/E;", "<init>", "()V", "LGe/f;", "descriptor", "LGe/f;", "a", "()LGe/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a implements InterfaceC0682z<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f9920a;

        @NotNull
        private static final Ge.f descriptor;

        static {
            a aVar = new a();
            f9920a = aVar;
            Ie.W w10 = new Ie.W("com.google.firebase.sessions.SessionDetails", aVar, 4);
            w10.b("sessionId", false);
            w10.b("firstSessionId", false);
            w10.b("sessionIndex", false);
            w10.b("sessionStartTimestampUs", false);
            descriptor = w10;
        }

        private a() {
        }

        @Override // Ee.h, Ee.a
        @NotNull
        public final Ge.f a() {
            return descriptor;
        }

        @Override // Ee.a
        public final Object b(He.e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ge.f fVar = descriptor;
            He.c cVarA = decoder.a(fVar);
            int i10 = He.c.f2909a;
            int i11 = 0;
            int iZ = 0;
            String strX = null;
            String strX2 = null;
            long jQ = 0;
            boolean z10 = true;
            while (z10) {
                int iL = cVarA.l(fVar);
                if (iL == -1) {
                    z10 = false;
                } else if (iL == 0) {
                    strX = cVarA.x(fVar, 0);
                    i11 |= 1;
                } else if (iL == 1) {
                    strX2 = cVarA.x(fVar, 1);
                    i11 |= 2;
                } else if (iL == 2) {
                    iZ = cVarA.z(fVar, 2);
                    i11 |= 4;
                } else {
                    if (iL != 3) {
                        throw new Ee.i(iL);
                    }
                    jQ = cVarA.q(fVar, 3);
                    i11 |= 8;
                }
            }
            cVarA.c(fVar);
            return new E(i11, strX, strX2, iZ, jQ, null);
        }

        @Override // Ie.InterfaceC0682z
        @NotNull
        public final Ee.b<?>[] c() {
            h0 h0Var = h0.f3313a;
            return new Ee.b[]{h0Var, h0Var, Ie.F.f3254a, Ie.L.f3262a};
        }

        @Override // Ee.h
        public final void d(He.f encoder, Object obj) {
            E value = (E) obj;
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ge.f fVar = descriptor;
            He.d dVarA = encoder.a(fVar);
            dVarA.f(fVar, 0, value.f9916a);
            dVarA.f(fVar, 1, value.f9917b);
            dVarA.r(2, value.f9918c, fVar);
            dVarA.s(fVar, 3, value.f9919d);
            dVarA.c(fVar);
        }
    }

    /* JADX INFO: renamed from: Y7.E$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionDetails.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LY7/E$b;", "", "<init>", "()V", "LEe/b;", "LY7/E;", "serializer", "()LEe/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Ee.b<E> serializer() {
            return a.f9920a;
        }
    }

    public /* synthetic */ E(int i10, String str, String str2, int i11, long j10, d0 d0Var) {
        if (15 != (i10 & 15)) {
            Ie.U.a(i10, 15, a.f9920a.a());
            throw null;
        }
        this.f9916a = str;
        this.f9917b = str2;
        this.f9918c = i11;
        this.f9919d = j10;
    }

    public E(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.f9916a = sessionId;
        this.f9917b = firstSessionId;
        this.f9918c = i10;
        this.f9919d = j10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return Intrinsics.a(this.f9916a, e10.f9916a) && Intrinsics.a(this.f9917b, e10.f9917b) && this.f9918c == e10.f9918c && this.f9919d == e10.f9919d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9919d) + p183l7.h.e(this.f9918c, p183l7.i.a(this.f9916a.hashCode() * 31, 31, this.f9917b), 31);
    }

    @NotNull
    public final String toString() {
        return "SessionDetails(sessionId=" + this.f9916a + ", firstSessionId=" + this.f9917b + ", sessionIndex=" + this.f9918c + ", sessionStartTimestampUs=" + this.f9919d + ')';
    }
}
