package io.flutter.plugin.localization;

import android.app.job.JobWorkItem;
import android.content.Intent;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ JobWorkItem b(Intent intent) {
        return new JobWorkItem(intent);
    }

    public static /* synthetic */ Locale.LanguageRange j(String str) {
        return new Locale.LanguageRange(str);
    }

    public static /* synthetic */ void k() {
    }
}
