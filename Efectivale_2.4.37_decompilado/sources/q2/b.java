package q2;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends Api.a {
    @Override // com.google.android.gms.common.api.Api.a
    public final /* bridge */ /* synthetic */ Api.Client c(Context context, Looper looper, t1.c cVar, Object obj, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        return new com.google.android.gms.signin.internal.a(context, looper, true, cVar, com.google.android.gms.signin.internal.a.q0(cVar), connectionCallbacks, onConnectionFailedListener);
    }
}
