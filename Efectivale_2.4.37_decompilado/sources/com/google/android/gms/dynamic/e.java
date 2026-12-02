package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class e implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f7607b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Intent f7608e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context, Intent intent) {
        this.f7607b = context;
        this.f7608e = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f7607b.startActivity(this.f7608e);
        } catch (ActivityNotFoundException e6) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e6);
        }
    }
}
