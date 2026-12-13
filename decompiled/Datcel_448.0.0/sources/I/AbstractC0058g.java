package I;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;

/* renamed from: I.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0058g {
    public static String a(Context context) {
        return context.getOpPackageName();
    }

    public static void b(Notification.Builder builder, boolean z8) {
        builder.setAllowSystemGeneratedContextualActions(z8);
    }

    public static void c(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void d(Notification.Action.Builder builder, boolean z8) {
        builder.setContextual(z8);
    }

    public static void e(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }
}
