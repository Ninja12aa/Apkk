package p259q5;

import android.os.Bundle;
import androidx.annotation.NonNull;
import p227o5.C3125b;
import p243p5.a;
import p243p5.h;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U0 implements h.b, h.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f35018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X f35020g;

    public U0(a aVar, boolean z10) {
        this.f35018e = aVar;
        this.f35019f = z10;
    }

    @Override // p259q5.InterfaceC3189e
    public final void M3(Bundle bundle) {
        C3247p.i(this.f35020g, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.f35020g.M3(bundle);
    }

    @Override // p259q5.InterfaceC3207n
    public final void l(@NonNull C3125b c3125b) {
        boolean z10 = this.f35019f;
        C3247p.i(this.f35020g, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        X x10 = this.f35020g;
        a aVar = this.f35018e;
        x10.f35025e.lock();
        try {
            x10.f35035o.f(c3125b, aVar, z10);
        } finally {
            x10.f35025e.unlock();
        }
    }

    @Override // p259q5.InterfaceC3189e
    public final void onConnectionSuspended(int i10) {
        C3247p.i(this.f35020g, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.f35020g.onConnectionSuspended(i10);
    }
}
