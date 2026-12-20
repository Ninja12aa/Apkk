package H9;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.WindowManager;
import androidx.datastore.preferences.protobuf.C1443e;
import com.citymarket.nuevaapp.R;
import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertDialogPrepromptForAndroidSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LH9/e;", "", "<init>", "()V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f2844a = new e();

    /* JADX INFO: compiled from: AlertDialogPrepromptForAndroidSettings.kt */
    public interface a {
        void a();

        void b();
    }

    private e() {
    }

    public static void a(@NotNull Activity activity, @NotNull String titlePrefix, @NotNull String previouslyDeniedPostfix, @NotNull final a callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(titlePrefix, "titlePrefix");
        Intrinsics.checkNotNullParameter(previouslyDeniedPostfix, "previouslyDeniedPostfix");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(titlePrefix, "titlePrefix");
        Intrinsics.checkNotNullParameter(previouslyDeniedPostfix, "previouslyDeniedPostfix");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = activity.getString(R.string.permission_not_available_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strM = C1443e.m(1, string, "format(...)", new Object[]{titlePrefix});
        String string2 = activity.getString(R.string.permission_not_available_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        try {
            new AlertDialog.Builder(activity).setTitle(strM).setMessage(C1443e.m(1, string2, "format(...)", new Object[]{previouslyDeniedPostfix})).setPositiveButton(R.string.permission_not_available_open_settings_option, new DialogInterface.OnClickListener() { // from class: H9.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    e eVar = e.f2844a;
                    e.a callback2 = callback;
                    Intrinsics.checkNotNullParameter(callback2, "$callback");
                    callback2.a();
                }
            }).setNegativeButton(android.R.string.no, new b(callback, 0)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: H9.c
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    e eVar = e.f2844a;
                    e.a callback2 = callback;
                    Intrinsics.checkNotNullParameter(callback2, "$callback");
                    callback2.b();
                }
            }).setOnDismissListener(new d()).show();
        } catch (WindowManager.BadTokenException unused) {
            S9.a.f(LogLevel.ERROR, "Alert dialog for Android settings was skipped because the activity was unavailable to display it.");
            callback.b();
        }
    }
}
