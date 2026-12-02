package v1;

import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import t1.i;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends com.google.android.gms.common.api.a implements TelemetryLoggingClient {

    /* renamed from: k, reason: collision with root package name */
    private static final Api.d f15315k;

    /* renamed from: l, reason: collision with root package name */
    private static final Api.a f15316l;

    /* renamed from: m, reason: collision with root package name */
    private static final Api f15317m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f15318n = 0;

    static {
        Api.d dVar = new Api.d();
        f15315k = dVar;
        c cVar = new c();
        f15316l = cVar;
        f15317m = new Api("ClientTelemetry.API", cVar, dVar);
    }

    public d(Context context, i iVar) {
        super(context, f15317m, iVar, a.C0091a.f7081c);
    }

    @Override // com.google.android.gms.common.internal.TelemetryLoggingClient
    public final com.google.android.gms.tasks.c a(final TelemetryData telemetryData) {
        d.a a7 = com.google.android.gms.common.api.internal.d.a();
        a7.d(f2.d.f11768a);
        a7.c(false);
        a7.b(new RemoteCall() { // from class: v1.b
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) {
                TelemetryData telemetryData2 = TelemetryData.this;
                int i6 = d.f15318n;
                ((a) ((e) obj).I()).F0(telemetryData2);
                ((com.google.android.gms.tasks.d) obj2).c(null);
            }
        });
        return c(a7.a());
    }
}
