package f8;

import android.app.job.JobWorkItem;
import android.content.Intent;
import android.view.autofill.AutofillValue;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ JobWorkItem c(Intent intent) {
        return new JobWorkItem(intent);
    }

    public static /* bridge */ /* synthetic */ AutofillValue g(Object obj) {
        return (AutofillValue) obj;
    }
}
