package Z7;

import Y7.InterfaceC1291m;
import Y7.Q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.c;
import p183l7.f;

/* JADX INFO: compiled from: CrashEventReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LZ7/a;", "", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f10242a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Q f10243b;

    private a() {
    }

    public static final void a() {
        try {
            Q q10 = f10243b;
            a aVar = f10242a;
            if (q10 == null) {
                Q.f9964a.getClass();
                Intrinsics.checkNotNullParameter(c.f33062a, "<this>");
                f fVarE = f.e();
                Intrinsics.checkNotNullExpressionValue(fVarE, "getInstance(...)");
                Q qB = ((InterfaceC1291m) fVarE.c(InterfaceC1291m.class)).b();
                aVar.getClass();
                Intrinsics.checkNotNullParameter(qB, "<set-?>");
                f10243b = qB;
            }
            aVar.getClass();
            Q q11 = f10243b;
            if (q11 == null) {
                Intrinsics.l("sharedSessionRepository");
                throw null;
            }
            if (q11.getF22417j()) {
                Q q12 = f10243b;
                if (q12 != null) {
                    q12.b();
                } else {
                    Intrinsics.l("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
