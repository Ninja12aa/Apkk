package p340v6;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.mlkit.common.MlKitException;
import p079f.b;

/* JADX INFO: compiled from: MaterialBackAnimationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<V extends View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f36657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final V f36658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f36662f;

    public a(@NonNull V v10) {
        this.f36658b = v10;
        Context context = v10.getContext();
        this.f36657a = i.d(context, R.attr.motionEasingStandardDecelerateInterpolator, G0.a.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f36659c = i.c(context, R.attr.motionDurationMedium2, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f36660d = i.c(context, R.attr.motionDurationShort3, 150);
        this.f36661e = i.c(context, R.attr.motionDurationShort2, 100);
    }

    public final b a() {
        if (this.f36662f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        b bVar = this.f36662f;
        this.f36662f = null;
        return bVar;
    }
}
