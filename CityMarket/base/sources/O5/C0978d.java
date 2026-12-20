package O5;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: renamed from: O5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C0978d extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f5487a;

    public C0978d(@NonNull Context context) {
        super(context);
        this.f5487a = new p(this, context, null);
        setClickable(true);
    }

    public C0978d(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5487a = new p(this, context, GoogleMapOptions.t(context, attributeSet));
        setClickable(true);
    }

    public C0978d(@NonNull Context context, @NonNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5487a = new p(this, context, GoogleMapOptions.t(context, attributeSet));
        setClickable(true);
    }

    public C0978d(@NonNull Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f5487a = new p(this, context, googleMapOptions);
        setClickable(true);
    }

    public final void a(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            p pVar = this.f5487a;
            pVar.getClass();
            pVar.d(bundle, new A5.e(pVar, bundle));
            if (pVar.f123a == null) {
                A5.a.b(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
