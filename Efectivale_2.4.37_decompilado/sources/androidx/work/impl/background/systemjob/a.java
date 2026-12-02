package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.net.Uri;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ JobInfo.TriggerContentUri a(Uri uri, int i6) {
        return new JobInfo.TriggerContentUri(uri, i6);
    }
}
