package Y7;

import Ie.InterfaceC0682z;
import Ie.d0;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0013B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bBE\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010¨\u0006\u0014"}, d2 = {"LY7/B;", "", "LY7/E;", "sessionDetails", "LY7/T;", "backgroundTime", "", "", "LY7/v;", "processDataMap", "<init>", "(LY7/E;LY7/T;Ljava/util/Map;)V", "", "seen0", "LIe/d0;", "serializationConstructorMarker", "(ILY7/E;LY7/T;Ljava/util/Map;LIe/d0;)V", "Companion", "a", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class B {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final kotlin.l<Ee.b<Object>>[] f9909d = {null, null, kotlin.m.a(LazyThreadSafetyMode.PUBLICATION, new Je.l(2))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E f9910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f9911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Map<String, C1299v> f9912c;

    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/google/firebase/sessions/SessionData.$serializer", "LIe/z;", "LY7/B;", "<init>", "()V", "LGe/f;", "descriptor", "LGe/f;", "a", "()LGe/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a implements InterfaceC0682z<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f9913a;

        @NotNull
        private static final Ge.f descriptor;

        static {
            a aVar = new a();
            f9913a = aVar;
            Ie.W w10 = new Ie.W("com.google.firebase.sessions.SessionData", aVar, 3);
            w10.b("sessionDetails", false);
            w10.b("backgroundTime", true);
            w10.b("processDataMap", true);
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
            kotlin.l<Ee.b<Object>>[] lVarArr = B.f9909d;
            int i10 = He.c.f2909a;
            int i11 = 0;
            E e10 = null;
            T t10 = null;
            Map map = null;
            boolean z10 = true;
            while (z10) {
                int iL = cVarA.l(fVar);
                if (iL == -1) {
                    z10 = false;
                } else if (iL == 0) {
                    e10 = (E) cVarA.d(fVar, 0, E.a.f9920a, e10);
                    i11 |= 1;
                } else if (iL == 1) {
                    t10 = (T) cVarA.g(fVar, 1, T.a.f9976a, t10);
                    i11 |= 2;
                } else {
                    if (iL != 2) {
                        throw new Ee.i(iL);
                    }
                    map = (Map) cVarA.g(fVar, 2, lVarArr[2].getValue(), map);
                    i11 |= 4;
                }
            }
            cVarA.c(fVar);
            return new B(i11, e10, t10, map, (d0) null);
        }

        @Override // Ie.InterfaceC0682z
        @NotNull
        public final Ee.b<?>[] c() {
            return new Ee.b[]{E.a.f9920a, Fe.a.a(T.a.f9976a), Fe.a.a(B.f9909d[2].getValue())};
        }

        @Override // Ee.h
        public final void d(He.f encoder, Object obj) {
            B value = (B) obj;
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ge.f fVar = descriptor;
            He.d dVarA = encoder.a(fVar);
            Companion companion = B.INSTANCE;
            dVarA.v(fVar, 0, E.a.f9920a, value.f9910a);
            boolean zY = dVarA.y(fVar);
            T t10 = value.f9911b;
            if (zY || t10 != null) {
                dVarA.l(fVar, 1, T.a.f9976a, t10);
            }
            boolean zY2 = dVarA.y(fVar);
            Map<String, C1299v> map = value.f9912c;
            if (zY2 || map != null) {
                dVarA.l(fVar, 2, B.f9909d[2].getValue(), map);
            }
            dVarA.c(fVar);
        }
    }

    /* JADX INFO: renamed from: Y7.B$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LY7/B$b;", "", "<init>", "()V", "LEe/b;", "LY7/B;", "serializer", "()LEe/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Ee.b<B> serializer() {
            return a.f9913a;
        }
    }

    public /* synthetic */ B(int i10, E e10, T t10, Map map, d0 d0Var) {
        if (1 != (i10 & 1)) {
            Ie.U.a(i10, 1, a.f9913a.a());
            throw null;
        }
        this.f9910a = e10;
        if ((i10 & 2) == 0) {
            this.f9911b = null;
        } else {
            this.f9911b = t10;
        }
        if ((i10 & 4) == 0) {
            this.f9912c = null;
        } else {
            this.f9912c = map;
        }
    }

    public B(@NotNull E sessionDetails, @Nullable T t10, @Nullable Map<String, C1299v> map) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        this.f9910a = sessionDetails;
        this.f9911b = t10;
        this.f9912c = map;
    }

    public /* synthetic */ B(E e10, T t10, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, (i10 & 2) != 0 ? null : t10, (i10 & 4) != 0 ? null : map);
    }

    public static B a(B b10, E sessionDetails, T t10, Map map, int i10) {
        if ((i10 & 1) != 0) {
            sessionDetails = b10.f9910a;
        }
        if ((i10 & 2) != 0) {
            t10 = b10.f9911b;
        }
        if ((i10 & 4) != 0) {
            map = b10.f9912c;
        }
        b10.getClass();
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        return new B(sessionDetails, t10, map);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return Intrinsics.a(this.f9910a, b10.f9910a) && Intrinsics.a(this.f9911b, b10.f9911b) && Intrinsics.a(this.f9912c, b10.f9912c);
    }

    public final int hashCode() {
        int iHashCode = this.f9910a.hashCode() * 31;
        T t10 = this.f9911b;
        int iHashCode2 = (iHashCode + (t10 == null ? 0 : Long.hashCode(t10.f9973a))) * 31;
        Map<String, C1299v> map = this.f9912c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "SessionData(sessionDetails=" + this.f9910a + ", backgroundTime=" + this.f9911b + ", processDataMap=" + this.f9912c + ')';
    }
}
