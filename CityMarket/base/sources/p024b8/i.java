package p024b8;

import Ee.b;
import Ge.f;
import He.c;
import He.d;
import He.e;
import Ie.C0665h;
import Ie.C0676t;
import Ie.F;
import Ie.InterfaceC0682z;
import Ie.L;
import Ie.U;
import Ie.W;
import Ie.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionConfigs.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0013B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010¨\u0006\u0014"}, d2 = {"Lb8/i;", "", "", "sessionsEnabled", "", "sessionSamplingRate", "", "sessionTimeoutSeconds", "cacheDurationSeconds", "", "cacheUpdatedTimeSeconds", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "seen0", "LIe/d0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;LIe/d0;)V", "Companion", "a", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class i {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Boolean f16332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Double f16333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f16334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f16335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Long f16336e;

    /* JADX INFO: compiled from: SessionConfigs.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/google/firebase/sessions/settings/SessionConfigs.$serializer", "LIe/z;", "Lb8/i;", "<init>", "()V", "LGe/f;", "descriptor", "LGe/f;", "a", "()LGe/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a implements InterfaceC0682z<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f16337a;

        @NotNull
        private static final f descriptor;

        static {
            a aVar = new a();
            f16337a = aVar;
            W w10 = new W("com.google.firebase.sessions.settings.SessionConfigs", aVar, 5);
            w10.b("sessionsEnabled", false);
            w10.b("sessionSamplingRate", false);
            w10.b("sessionTimeoutSeconds", false);
            w10.b("cacheDurationSeconds", false);
            w10.b("cacheUpdatedTimeSeconds", false);
            descriptor = w10;
        }

        private a() {
        }

        @Override // Ee.h, Ee.a
        @NotNull
        public final f a() {
            return descriptor;
        }

        @Override // Ee.a
        public final Object b(e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            f fVar = descriptor;
            c cVarA = decoder.a(fVar);
            int i10 = c.f2909a;
            int i11 = 0;
            Boolean bool = null;
            Double d10 = null;
            Integer num = null;
            Integer num2 = null;
            Long l9 = null;
            boolean z10 = true;
            while (z10) {
                int iL = cVarA.l(fVar);
                if (iL == -1) {
                    z10 = false;
                } else if (iL == 0) {
                    bool = (Boolean) cVarA.g(fVar, 0, C0665h.f3311a, bool);
                    i11 |= 1;
                } else if (iL == 1) {
                    d10 = (Double) cVarA.g(fVar, 1, C0676t.f3348a, d10);
                    i11 |= 2;
                } else if (iL == 2) {
                    num = (Integer) cVarA.g(fVar, 2, F.f3254a, num);
                    i11 |= 4;
                } else if (iL == 3) {
                    num2 = (Integer) cVarA.g(fVar, 3, F.f3254a, num2);
                    i11 |= 8;
                } else {
                    if (iL != 4) {
                        throw new Ee.i(iL);
                    }
                    l9 = (Long) cVarA.g(fVar, 4, L.f3262a, l9);
                    i11 |= 16;
                }
            }
            cVarA.c(fVar);
            return new i(i11, bool, d10, num, num2, l9, null);
        }

        @Override // Ie.InterfaceC0682z
        @NotNull
        public final b<?>[] c() {
            b<?> bVarA = Fe.a.a(C0665h.f3311a);
            b<?> bVarA2 = Fe.a.a(C0676t.f3348a);
            F f10 = F.f3254a;
            return new b[]{bVarA, bVarA2, Fe.a.a(f10), Fe.a.a(f10), Fe.a.a(L.f3262a)};
        }

        @Override // Ee.h
        public final void d(He.f encoder, Object obj) {
            i value = (i) obj;
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            f fVar = descriptor;
            d dVarA = encoder.a(fVar);
            Companion companion = i.INSTANCE;
            dVarA.l(fVar, 0, C0665h.f3311a, value.f16332a);
            dVarA.l(fVar, 1, C0676t.f3348a, value.f16333b);
            F f10 = F.f3254a;
            dVarA.l(fVar, 2, f10, value.f16334c);
            dVarA.l(fVar, 3, f10, value.f16335d);
            dVarA.l(fVar, 4, L.f3262a, value.f16336e);
            dVarA.c(fVar);
        }
    }

    /* JADX INFO: renamed from: b8.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionConfigs.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lb8/i$b;", "", "<init>", "()V", "LEe/b;", "Lb8/i;", "serializer", "()LEe/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b<i> serializer() {
            return a.f16337a;
        }
    }

    public /* synthetic */ i(int i10, Boolean bool, Double d10, Integer num, Integer num2, Long l9, d0 d0Var) {
        if (31 != (i10 & 31)) {
            U.a(i10, 31, a.f16337a.a());
            throw null;
        }
        this.f16332a = bool;
        this.f16333b = d10;
        this.f16334c = num;
        this.f16335d = num2;
        this.f16336e = l9;
    }

    public i(@Nullable Boolean bool, @Nullable Double d10, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l9) {
        this.f16332a = bool;
        this.f16333b = d10;
        this.f16334c = num;
        this.f16335d = num2;
        this.f16336e = l9;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f16332a, iVar.f16332a) && Intrinsics.a(this.f16333b, iVar.f16333b) && Intrinsics.a(this.f16334c, iVar.f16334c) && Intrinsics.a(this.f16335d, iVar.f16335d) && Intrinsics.a(this.f16336e, iVar.f16336e);
    }

    public final int hashCode() {
        Boolean bool = this.f16332a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.f16333b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.f16334c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f16335d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l9 = this.f16336e;
        return iHashCode4 + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f16332a + ", sessionSamplingRate=" + this.f16333b + ", sessionTimeoutSeconds=" + this.f16334c + ", cacheDurationSeconds=" + this.f16335d + ", cacheUpdatedTimeSeconds=" + this.f16336e + ')';
    }
}
