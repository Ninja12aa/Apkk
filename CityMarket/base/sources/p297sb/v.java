package p297sb;

import com.google.firebase.messaging.FirebaseMessaging;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class v extends Lambda implements Function0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f35949a = new v();

    public v() {
        super(0);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10;
        f.f35890a.getClass();
        Intrinsics.checkNotNullParameter(FirebaseMessaging.class, "targetClass");
        try {
            FirebaseMessaging.class.getMethod("register", null);
            z10 = true;
        } catch (NoSuchMethodException unused) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
