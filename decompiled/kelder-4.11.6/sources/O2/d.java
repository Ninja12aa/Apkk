package O2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Context f2810S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Intent f2811T;

    public d(Context context, Intent intent) {
        this.f2810S = context;
        this.f2811T = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f2810S.startActivity(this.f2811T);
        } catch (ActivityNotFoundException e6) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e6);
        }
    }
}
