package Ib;

import androidx.datastore.preferences.protobuf.C1443e;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0001\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"LIb/d;", "", "LPb/b;", "identityModelStore", "LIb/m;", "userSwitcher", "LE9/c;", "operationRepo", "Lt9/a;", "configModel", "LQb/c;", "jwtTokenStore", "lock", "LYb/e;", "subscriptionModelStore", "<init>", "(LPb/b;LIb/m;LE9/c;Lt9/a;LQb/c;Ljava/lang/Object;LYb/e;)V", "a", "b", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Pb.b f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final E9.c f3150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p311t9.a f3151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Qb.c f3152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f3153f;

    /* JADX INFO: compiled from: LoginHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIb/d$a;", "", "", "appId", "newIdentityOneSignalId", "externalId", "existingOneSignalId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f3154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f3155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f3156c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f3157d;

        public a(@NotNull String appId, @NotNull String newIdentityOneSignalId, @NotNull String externalId, @Nullable String str) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(newIdentityOneSignalId, "newIdentityOneSignalId");
            Intrinsics.checkNotNullParameter(externalId, "externalId");
            this.f3154a = appId;
            this.f3155b = newIdentityOneSignalId;
            this.f3156c = externalId;
            this.f3157d = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f3154a, aVar.f3154a) && Intrinsics.a(this.f3155b, aVar.f3155b) && Intrinsics.a(this.f3156c, aVar.f3156c) && Intrinsics.a(this.f3157d, aVar.f3157d);
        }

        public final int hashCode() {
            int iA = p183l7.i.a(p183l7.i.a(this.f3154a.hashCode() * 31, 31, this.f3155b), 31, this.f3156c);
            String str = this.f3157d;
            return iA + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LoginEnqueueContext(appId=");
            sb2.append(this.f3154a);
            sb2.append(", newIdentityOneSignalId=");
            sb2.append(this.f3155b);
            sb2.append(", externalId=");
            sb2.append(this.f3156c);
            sb2.append(", existingOneSignalId=");
            return p183l7.h.h(sb2, this.f3157d, ')');
        }
    }

    /* JADX INFO: compiled from: LoginHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIb/d$b;", "", "LIb/d$a;", "context", "", "onesignalId", "<init>", "(LIb/d$a;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final a f3158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f3159b;

        public b(@Nullable a aVar, @NotNull String onesignalId) {
            Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
            this.f3158a = aVar;
            this.f3159b = onesignalId;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f3158a, bVar.f3158a) && Intrinsics.a(this.f3159b, bVar.f3159b);
        }

        public final int hashCode() {
            a aVar = this.f3158a;
            return this.f3159b.hashCode() + ((aVar == null ? 0 : aVar.hashCode()) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LoginSwitchResult(context=");
            sb2.append(this.f3158a);
            sb2.append(", onesignalId=");
            return p183l7.h.h(sb2, this.f3159b, ')');
        }
    }

    public d(@NotNull Pb.b identityModelStore, @NotNull m userSwitcher, @NotNull E9.c operationRepo, @NotNull p311t9.a configModel, @NotNull Qb.c jwtTokenStore, @NotNull Object lock, @NotNull Yb.e subscriptionModelStore) {
        Intrinsics.checkNotNullParameter(identityModelStore, "identityModelStore");
        Intrinsics.checkNotNullParameter(userSwitcher, "userSwitcher");
        Intrinsics.checkNotNullParameter(operationRepo, "operationRepo");
        Intrinsics.checkNotNullParameter(configModel, "configModel");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(subscriptionModelStore, "subscriptionModelStore");
        this.f3148a = identityModelStore;
        this.f3149b = userSwitcher;
        this.f3150c = operationRepo;
        this.f3151d = configModel;
        this.f3152e = jwtTokenStore;
        this.f3153f = lock;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull a aVar, @Nullable p025b9.h hVar, @NotNull p077ed.c cVar) {
        e eVar;
        String str;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f3163d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f3163d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objA = eVar.f3161b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f3163d;
        if (i11 == 0) {
            q.b(objA);
            Sb.f fVar = new Sb.f(aVar.f3154a, aVar.f3155b, aVar.f3156c, aVar.f3157d, hVar);
            eVar.f3160a = aVar;
            eVar.f3163d = 1;
            objA = this.f3150c.a(fVar, false, eVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = eVar.f3160a;
            q.b(objA);
        }
        E9.g gVar = (E9.g) objA;
        if (!gVar.f1684a) {
            Integer num = gVar.f1685b;
            if (num != null) {
                str = "HTTP " + num.intValue() + ' ' + gVar.f1686c;
                if (str == null) {
                    str = "wait timed out";
                }
            } else {
                str = "wait timed out";
            }
            StringBuilder sbQ = C1443e.q("Could not login user: ", str, ". Local identity is already ");
            sbQ.append(aVar.f3156c);
            sbQ.append('.');
            S9.a.i(sbQ.toString(), null);
        }
        return gVar;
    }
}
