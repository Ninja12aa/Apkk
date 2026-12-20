package Y7;

import Ie.InterfaceC0682z;
import Ie.d0;
import Ie.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000b¨\u0006\u000f"}, d2 = {"LY7/v;", "", "", "pid", "", "uuid", "<init>", "(ILjava/lang/String;)V", "seen0", "LIe/d0;", "serializationConstructorMarker", "(IILjava/lang/String;LIe/d0;)V", "Companion", "a", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1299v {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f10083b;

    /* JADX INFO: renamed from: Y7.v$a */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/google/firebase/sessions/ProcessData.$serializer", "LIe/z;", "LY7/v;", "<init>", "()V", "LGe/f;", "descriptor", "LGe/f;", "a", "()LGe/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a implements InterfaceC0682z<C1299v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f10084a;

        @NotNull
        private static final Ge.f descriptor;

        static {
            a aVar = new a();
            f10084a = aVar;
            Ie.W w10 = new Ie.W("com.google.firebase.sessions.ProcessData", aVar, 2);
            w10.b("pid", false);
            w10.b("uuid", false);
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
            d0 d0Var = null;
            boolean z10 = true;
            int i11 = 0;
            int iZ = 0;
            String strX = null;
            while (z10) {
                int iL = cVarA.l(fVar);
                if (iL == -1) {
                    z10 = false;
                } else if (iL == 0) {
                    iZ = cVarA.z(fVar, 0);
                    i11 |= 1;
                } else {
                    if (iL != 1) {
                        throw new Ee.i(iL);
                    }
                    strX = cVarA.x(fVar, 1);
                    i11 |= 2;
                }
            }
            cVarA.c(fVar);
            return new C1299v(i11, iZ, strX, d0Var);
        }

        @Override // Ie.InterfaceC0682z
        @NotNull
        public final Ee.b<?>[] c() {
            return new Ee.b[]{Ie.F.f3254a, h0.f3313a};
        }

        @Override // Ee.h
        public final void d(He.f encoder, Object obj) {
            C1299v value = (C1299v) obj;
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ge.f fVar = descriptor;
            He.d dVarA = encoder.a(fVar);
            dVarA.r(0, value.f10082a, fVar);
            dVarA.f(fVar, 1, value.f10083b);
            dVarA.c(fVar);
        }
    }

    /* JADX INFO: renamed from: Y7.v$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LY7/v$b;", "", "<init>", "()V", "LEe/b;", "LY7/v;", "serializer", "()LEe/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Ee.b<C1299v> serializer() {
            return a.f10084a;
        }
    }

    public /* synthetic */ C1299v(int i10, int i11, String str, d0 d0Var) {
        if (3 != (i10 & 3)) {
            Ie.U.a(i10, 3, a.f10084a.a());
            throw null;
        }
        this.f10082a = i11;
        this.f10083b = str;
    }

    public C1299v(int i10, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.f10082a = i10;
        this.f10083b = uuid;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299v)) {
            return false;
        }
        C1299v c1299v = (C1299v) obj;
        return this.f10082a == c1299v.f10082a && Intrinsics.a(this.f10083b, c1299v.f10083b);
    }

    public final int hashCode() {
        return this.f10083b.hashCode() + (Integer.hashCode(this.f10082a) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessData(pid=");
        sb2.append(this.f10082a);
        sb2.append(", uuid=");
        return p183l7.h.h(sb2, this.f10083b, ')');
    }
}
