package J2;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Date;
import l0.AbstractActivityC0918A;
import l0.DialogInterfaceOnCancelListenerC0958q;
import q2.C1156a;

/* renamed from: J2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0084k extends DialogInterfaceOnCancelListenerC0958q {

    /* renamed from: A0, reason: collision with root package name */
    public Dialog f3562A0;

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        AbstractActivityC0918A o8;
        String string;
        Y dialogC0088o;
        final int i9 = 1;
        final int i10 = 0;
        super.D(bundle);
        if (this.f3562A0 == null && (o8 = o()) != null) {
            Intent intent = o8.getIntent();
            kotlin.jvm.internal.k.e(intent, "intent");
            Bundle h9 = E.h(intent);
            if (h9 != null ? h9.getBoolean("is_fallback", false) : false) {
                string = h9 != null ? h9.getString("url") : null;
                if (N.C(string)) {
                    q2.s sVar = q2.s.f15565a;
                    o8.finish();
                    return;
                }
                String format = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{q2.s.b()}, 1));
                int i11 = DialogC0088o.f3570B;
                kotlin.jvm.internal.k.d(string, "null cannot be cast to non-null type kotlin.String");
                Y.b(o8);
                AbstractC0082i.k();
                int i12 = Y.f3527z;
                if (i12 == 0) {
                    AbstractC0082i.k();
                    i12 = Y.f3527z;
                }
                dialogC0088o = new DialogC0088o(o8, i12);
                dialogC0088o.f3528a = string;
                dialogC0088o.f3529b = format;
                dialogC0088o.f3530c = new T(this) { // from class: J2.j

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0084k f3561b;

                    {
                        this.f3561b = this;
                    }

                    @Override // J2.T
                    public final void a(Bundle bundle2, q2.m mVar) {
                        switch (i9) {
                            case 0:
                                C0084k this$0 = this.f3561b;
                                kotlin.jvm.internal.k.f(this$0, "this$0");
                                AbstractActivityC0918A o9 = this$0.o();
                                if (o9 != null) {
                                    Intent intent2 = o9.getIntent();
                                    kotlin.jvm.internal.k.e(intent2, "fragmentActivity.intent");
                                    o9.setResult(mVar == null ? -1 : 0, E.e(intent2, bundle2, mVar));
                                    o9.finish();
                                    break;
                                }
                                break;
                            default:
                                C0084k this$02 = this.f3561b;
                                kotlin.jvm.internal.k.f(this$02, "this$0");
                                AbstractActivityC0918A o10 = this$02.o();
                                if (o10 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle2 == null) {
                                        bundle2 = new Bundle();
                                    }
                                    intent3.putExtras(bundle2);
                                    o10.setResult(-1, intent3);
                                    o10.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
            } else {
                String string2 = h9 != null ? h9.getString("action") : null;
                Bundle bundle2 = h9 != null ? h9.getBundle("params") : null;
                if (N.C(string2)) {
                    q2.s sVar2 = q2.s.f15565a;
                    o8.finish();
                    return;
                }
                kotlin.jvm.internal.k.d(string2, "null cannot be cast to non-null type kotlin.String");
                Date date = C1156a.f15477y;
                C1156a o9 = E2.e.o();
                string = E2.e.r() ? null : q2.s.b();
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                T t5 = new T(this) { // from class: J2.j

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0084k f3561b;

                    {
                        this.f3561b = this;
                    }

                    @Override // J2.T
                    public final void a(Bundle bundle22, q2.m mVar) {
                        switch (i10) {
                            case 0:
                                C0084k this$0 = this.f3561b;
                                kotlin.jvm.internal.k.f(this$0, "this$0");
                                AbstractActivityC0918A o92 = this$0.o();
                                if (o92 != null) {
                                    Intent intent2 = o92.getIntent();
                                    kotlin.jvm.internal.k.e(intent2, "fragmentActivity.intent");
                                    o92.setResult(mVar == null ? -1 : 0, E.e(intent2, bundle22, mVar));
                                    o92.finish();
                                    break;
                                }
                                break;
                            default:
                                C0084k this$02 = this.f3561b;
                                kotlin.jvm.internal.k.f(this$02, "this$0");
                                AbstractActivityC0918A o10 = this$02.o();
                                if (o10 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle22 == null) {
                                        bundle22 = new Bundle();
                                    }
                                    intent3.putExtras(bundle22);
                                    o10.setResult(-1, intent3);
                                    o10.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (o9 != null) {
                    bundle2.putString("app_id", o9.f15486u);
                    bundle2.putString("access_token", o9.f15483e);
                } else {
                    bundle2.putString("app_id", string);
                }
                Y.b(o8);
                dialogC0088o = new Y(o8, string2, bundle2, 1, t5);
            }
            this.f3562A0 = dialogC0088o;
        }
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void G() {
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            m0.c cVar = m0.d.f14238a;
            m0.d.b(new m0.e(this, "Attempting to get retain instance for fragment " + this));
            m0.d.a(this).getClass();
            if (this.P) {
                dialog.setDismissMessage(null);
            }
        }
        super.G();
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void L() {
        this.f13982S = true;
        Dialog dialog = this.f3562A0;
        if (dialog instanceof Y) {
            kotlin.jvm.internal.k.d(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((Y) dialog).d();
        }
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public final Dialog a0(Bundle bundle) {
        Dialog dialog = this.f3562A0;
        if (dialog != null) {
            return dialog;
        }
        AbstractActivityC0918A o8 = o();
        if (o8 != null) {
            Intent intent = o8.getIntent();
            kotlin.jvm.internal.k.e(intent, "fragmentActivity.intent");
            o8.setResult(-1, E.e(intent, null, null));
            o8.finish();
        }
        this.f13936r0 = false;
        return super.a0(bundle);
    }

    @Override // l0.AbstractComponentCallbacksC0965x, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        this.f13982S = true;
        Dialog dialog = this.f3562A0;
        if (!(dialog instanceof Y) || this.f13990a < 7) {
            return;
        }
        kotlin.jvm.internal.k.d(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
        ((Y) dialog).d();
    }
}
