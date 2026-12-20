package Y7;

import android.util.Log;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InstallationId.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LY7/u;", "", "", "fid", "authToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1298u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f10079c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f10080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f10081b;

    /* JADX INFO: renamed from: Y7.u$a */
    /* JADX INFO: compiled from: InstallationId.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LY7/u$a;", "", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x008a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [O7.e] */
        /* JADX WARN: Type inference failed for: r9v0, types: [O7.e, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v20 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7 */
        @Nullable
        public final Object a(@NotNull O7.e eVar, @NotNull p077ed.c cVar) {
            C1297t c1297t;
            ?? r10;
            String str;
            ?? r11;
            String str2;
            if (cVar instanceof C1297t) {
                c1297t = (C1297t) cVar;
                int i10 = c1297t.f10078d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1297t.f10078d = i10 - Integer.MIN_VALUE;
                } else {
                    c1297t = new C1297t(this, cVar);
                }
            } else {
                c1297t = new C1297t(this, cVar);
            }
            Object objA = c1297t.f10076b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c1297t.f10078d;
            String str3 = "";
            try {
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            O7.e eVar2 = (O7.e) c1297t.f10075a;
                            kotlin.q.b(objA);
                            eVar = eVar2;
                        } else {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            String str4 = (String) c1297t.f10075a;
                            kotlin.q.b(objA);
                            eVar = str4;
                        }
                        str2 = (String) objA;
                        r11 = eVar;
                        if (str2 != null) {
                            str3 = str2;
                            r11 = eVar;
                        }
                        return new C1298u(str3, r11, null);
                    }
                    kotlin.q.b(objA);
                    W5.K kA = eVar.a();
                    Intrinsics.checkNotNullExpressionValue(kA, "getToken(...)");
                    c1297t.f10075a = eVar;
                    c1297t.f10078d = 1;
                    objA = De.c.a(kA, c1297t);
                    eVar = eVar;
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    String strA = ((O7.h) objA).a();
                    Intrinsics.c(strA);
                    r10 = eVar;
                    str = strA;
                } catch (Exception e10) {
                    Log.w("FirebaseSessions", "Error getting authentication token.", e10);
                    r10 = eVar;
                    str = "";
                }
                W5.K id2 = r10.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                c1297t.f10075a = str;
                c1297t.f10078d = 2;
                objA = De.c.a(id2, c1297t);
                eVar = str;
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str2 = (String) objA;
                r11 = eVar;
                if (str2 != null) {
                    str3 = str2;
                    r11 = eVar;
                }
            } catch (Exception e11) {
                Log.w("FirebaseSessions", "Error getting Firebase installation id .", e11);
                r11 = eVar;
            }
            return new C1298u(str3, r11, null);
        }
    }

    private C1298u(String str, String str2) {
        this.f10080a = str;
        this.f10081b = str2;
    }

    public /* synthetic */ C1298u(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }
}
