package p259q5;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.annotation.NonNull;
import p275r5.C3247p;

/* JADX INFO: renamed from: q5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3195h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f35119a;

    public C3195h(@NonNull Activity activity) {
        C3247p.i(activity, "Activity must not be null");
        this.f35119a = activity;
    }

    @Deprecated
    public C3195h(@NonNull ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
