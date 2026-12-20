package p259q5;

import android.util.Log;
import java.util.Objects;
import p227o5.C3125b;
import p243p5.a;
import p275r5.InterfaceC3242k;

/* JADX INFO: renamed from: q5.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3194g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3125b f35117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3196h0 f35118b;

    public RunnableC3194g0(C3196h0 c3196h0, C3125b c3125b) {
        this.f35117a = c3125b;
        Objects.requireNonNull(c3196h0);
        this.f35118b = c3196h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3242k interfaceC3242k;
        C3196h0 c3196h0 = this.f35118b;
        C3190e0 c3190e0 = (C3190e0) c3196h0.f35125f.f35109j.get(c3196h0.f35121b);
        if (c3190e0 == null) {
            return;
        }
        C3125b c3125b = this.f35117a;
        if (!c3125b.v()) {
            c3190e0.n(c3125b, null);
            return;
        }
        c3196h0.f35124e = true;
        a.f fVar = c3196h0.f35120a;
        if (fVar.q()) {
            if (!c3196h0.f35124e || (interfaceC3242k = c3196h0.f35122c) == null) {
                return;
            }
            fVar.o(interfaceC3242k, c3196h0.f35123d);
            return;
        }
        try {
            fVar.o(null, fVar.b());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            fVar.d("Failed to get service from broker.");
            c3190e0.n(new C3125b(10), null);
        }
    }
}
