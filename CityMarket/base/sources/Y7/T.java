package Y7;

import Ie.InterfaceC0682z;
import Ie.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B3\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\f¨\u0006\u0010"}, d2 = {"LY7/T;", "", "", "ms", "<init>", "(J)V", "", "seen0", "us", "seconds", "LIe/d0;", "serializationConstructorMarker", "(IJJJLIe/d0;)V", "Companion", "a", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class T {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9975c;

    /* JADX INFO: compiled from: TimeProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/google/firebase/sessions/Time.$serializer", "LIe/z;", "LY7/T;", "<init>", "()V", "LGe/f;", "descriptor", "LGe/f;", "a", "()LGe/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a implements InterfaceC0682z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f9976a;

        @NotNull
        private static final Ge.f descriptor;

        static {
            a aVar = new a();
            f9976a = aVar;
            Ie.W w10 = new Ie.W("com.google.firebase.sessions.Time", aVar, 3);
            w10.b("ms", false);
            w10.b("us", true);
            w10.b("seconds", true);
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
            long jQ = 0;
            long jQ2 = 0;
            long jQ3 = 0;
            boolean z10 = true;
            while (z10) {
                int iL = cVarA.l(fVar);
                if (iL == -1) {
                    z10 = false;
                } else if (iL == 0) {
                    jQ = cVarA.q(fVar, 0);
                    i11 |= 1;
                } else if (iL == 1) {
                    jQ2 = cVarA.q(fVar, 1);
                    i11 |= 2;
                } else {
                    if (iL != 2) {
                        throw new Ee.i(iL);
                    }
                    jQ3 = cVarA.q(fVar, 2);
                    i11 |= 4;
                }
            }
            cVarA.c(fVar);
            return new T(i11, jQ, jQ2, jQ3, null);
        }

        @Override // Ie.InterfaceC0682z
        @NotNull
        public final Ee.b<?>[] c() {
            Ie.L l9 = Ie.L.f3262a;
            return new Ee.b[]{l9, l9, l9};
        }

        @Override // Ee.h
        public final void d(He.f encoder, Object obj) {
            T value = (T) obj;
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ge.f fVar = descriptor;
            He.d dVarA = encoder.a(fVar);
            dVarA.s(fVar, 0, value.f9973a);
            boolean zY = dVarA.y(fVar);
            long j10 = value.f9973a;
            long j11 = value.f9974b;
            if (zY || j11 != ((long) 1000) * j10) {
                dVarA.s(fVar, 1, j11);
            }
            boolean zY2 = dVarA.y(fVar);
            long j12 = value.f9975c;
            if (zY2 || j12 != j10 / ((long) 1000)) {
                dVarA.s(fVar, 2, j12);
            }
            dVarA.c(fVar);
        }
    }

    /* JADX INFO: renamed from: Y7.T$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TimeProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LY7/T$b;", "", "<init>", "()V", "LEe/b;", "LY7/T;", "serializer", "()LEe/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Ee.b<T> serializer() {
            return a.f9976a;
        }
    }

    public /* synthetic */ T(int i10, long j10, long j11, long j12, d0 d0Var) {
        if (1 != (i10 & 1)) {
            Ie.U.a(i10, 1, a.f9976a.a());
            throw null;
        }
        this.f9973a = j10;
        this.f9974b = (i10 & 2) == 0 ? ((long) 1000) * j10 : j11;
        if ((i10 & 4) == 0) {
            this.f9975c = j10 / ((long) 1000);
        } else {
            this.f9975c = j12;
        }
    }

    public T(long j10) {
        this.f9973a = j10;
        long j11 = 1000;
        this.f9974b = j10 * j11;
        this.f9975c = j10 / j11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof T) && this.f9973a == ((T) obj).f9973a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9973a);
    }

    @NotNull
    public final String toString() {
        return "Time(ms=" + this.f9973a + ')';
    }
}
