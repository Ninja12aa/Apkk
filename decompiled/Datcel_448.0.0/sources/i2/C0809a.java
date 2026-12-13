package i2;

import C0.C0010c;
import F6.e;
import V6.b;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.t;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l5.g;
import q.f1;

/* renamed from: i2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0809a implements b, p, W6.a, t {

    /* renamed from: c, reason: collision with root package name */
    public static i f12457c;

    /* renamed from: d, reason: collision with root package name */
    public static e f12458d;

    /* renamed from: a, reason: collision with root package name */
    public r f12459a;

    /* renamed from: b, reason: collision with root package name */
    public W6.b f12460b;

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        i iVar;
        if (i9 != 1001 || (iVar = f12457c) == null) {
            return false;
        }
        iVar.a(null, "authorization-error/canceled", "The user closed the Custom Tab");
        f12457c = null;
        f12458d = null;
        return false;
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        k.f(binding, "binding");
        this.f12460b = binding;
        ((f1) binding).a(this);
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        r rVar = new r(flutterPluginBinding.f7108c, "com.aboutyou.dart_packages.sign_in_with_apple");
        this.f12459a = rVar;
        rVar.b(this);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        W6.b bVar = this.f12460b;
        if (bVar != null) {
            ((f1) bVar).i(this);
        }
        this.f12460b = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f12459a;
        if (rVar != null) {
            rVar.b(null);
        }
        this.f12459a = null;
    }

    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        k.f(call, "call");
        String str = call.f8214a;
        if (k.a(str, "isAvailable")) {
            ((i) qVar).c(Boolean.TRUE);
            return;
        }
        if (!k.a(str, "performAuthorizationRequest")) {
            ((i) qVar).b();
            return;
        }
        W6.b bVar = this.f12460b;
        AbstractActivityC0918A abstractActivityC0918A = bVar != null ? (AbstractActivityC0918A) ((f1) bVar).f15288a : null;
        Object obj = call.f8215b;
        if (abstractActivityC0918A == null) {
            ((i) qVar).a(obj, "MISSING_ACTIVITY", "Plugin is not attached to an activity");
            return;
        }
        String str2 = (String) call.a("url");
        if (str2 == null) {
            ((i) qVar).a(obj, "MISSING_ARG", "Missing 'url' argument");
            return;
        }
        i iVar = f12457c;
        if (iVar != null) {
            iVar.a(null, "NEW_REQUEST", "A new request came in while this was still pending. The previous request (this one) was then cancelled.");
        }
        e eVar = f12458d;
        if (eVar != null) {
            eVar.invoke();
        }
        f12457c = (i) qVar;
        f12458d = new e(abstractActivityC0918A, 2);
        g b9 = new C0010c().b();
        Uri parse = Uri.parse(str2);
        Intent intent = (Intent) b9.f14178b;
        intent.setData(parse);
        abstractActivityC0918A.startActivityForResult(intent, 1001, (Bundle) b9.f14179c);
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        k.f(binding, "binding");
        onAttachedToActivity(binding);
    }
}
