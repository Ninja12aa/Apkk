package p297sb;

import S9.a;
import W5.m;
import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: sb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsb/d;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3260d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3260d f35889a = new C3260d();

    private C3260d() {
    }

    public static String a(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, false, 0, 6, null);
        Object obj = null;
        if (listSplit$default.size() < 4 || !Intrinsics.a(listSplit$default.get(0), "1") || !Intrinsics.a(listSplit$default.get(2), "android")) {
            return null;
        }
        Object obj2 = listSplit$default.get(1);
        String str2 = (String) obj2;
        if (str2.length() > 0) {
            for (int i10 = 0; i10 < str2.length(); i10++) {
                if (Character.isDigit(str2.charAt(i10))) {
                }
            }
            obj = obj2;
        }
        return (String) obj;
    }

    @NotNull
    public static void b(@NotNull Task token, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            m.a(token);
            a.i("FCM legacy token obtained through OneSignal's FirebaseApp because " + reason + '.', null);
        } catch (ExecutionException e10) {
            e = e10;
            String strJ = Dc.a.j('.', "FCM legacy token registration through OneSignal's FirebaseApp failed after ", reason);
            Exception exception = token.getException();
            if (exception != null) {
                e = exception;
            }
            a.c(strJ, e);
        }
    }
}
