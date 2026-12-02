package F2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Context f975H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Intent f976L;

    public d(Context context, Intent intent) {
        this.f975H = context;
        this.f976L = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f975H.startActivity(this.f976L);
        } catch (ActivityNotFoundException e5) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e5);
        }
    }
}
