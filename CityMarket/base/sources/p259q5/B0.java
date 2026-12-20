package p259q5;

import T5.b;
import T5.e;
import T5.f;
import U5.d;
import U5.l;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.Set;
import p227o5.C3125b;
import p243p5.h;
import p275r5.C3236e;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B0 extends d implements h.b, h.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f34913l = e.f7951a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f34914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f34915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f34916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f34917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3236e f34918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f34919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3196h0 f34920k;

    public B0(Context context, Handler handler, @NonNull C3236e c3236e) {
        this.f34914e = context;
        this.f34915f = handler;
        C3247p.i(c3236e, "ClientSettings must not be null");
        this.f34918i = c3236e;
        this.f34917h = c3236e.f35554b;
        this.f34916g = f34913l;
    }

    @Override // p259q5.InterfaceC3189e
    public final void M3(Bundle bundle) {
        this.f34919j.f(this);
    }

    @Override // U5.d, U5.f
    public final void f3(l lVar) {
        this.f34915f.post(new A0(this, lVar));
    }

    @Override // p259q5.InterfaceC3207n
    public final void l(@NonNull C3125b c3125b) {
        this.f34920k.b(c3125b);
    }

    @Override // p259q5.InterfaceC3189e
    public final void onConnectionSuspended(int i10) {
        C3196h0 c3196h0 = this.f34920k;
        C3190e0 c3190e0 = (C3190e0) c3196h0.f35125f.f35109j.get(c3196h0.f35121b);
        if (c3190e0 != null) {
            if (c3190e0.f35091m) {
                c3190e0.m(new C3125b(17));
            } else {
                c3190e0.onConnectionSuspended(i10);
            }
        }
    }
}
