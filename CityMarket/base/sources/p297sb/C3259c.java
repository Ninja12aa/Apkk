package p297sb;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: sb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "cause", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class C3259c extends Lambda implements Function1<Throwable, Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3259c f35888a = new C3259c();

    public C3259c() {
        super(1);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Throwable invoke(Throwable th) {
        Throwable cause = th;
        Intrinsics.checkNotNullParameter(cause, "cause");
        Throwable cause2 = cause.getCause();
        if (cause2 == null || cause2 == cause) {
            return null;
        }
        return cause2;
    }
}
