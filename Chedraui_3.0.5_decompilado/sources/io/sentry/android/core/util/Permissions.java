package io.sentry.android.core.util;

import android.content.Context;
import android.os.Process;
import io.sentry.util.Objects;

/* loaded from: classes2.dex */
public final class Permissions {
    private Permissions() {
    }

    public static boolean hasPermission(final Context context, final String permission) {
        Objects.requireNonNull(context, "The application context is required.");
        return context.checkPermission(permission, Process.myPid(), Process.myUid()) == 0;
    }
}
