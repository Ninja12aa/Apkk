package N1;

import H1.C0144a;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v;
import java.util.Arrays;
import java.util.Date;

/* renamed from: N1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0168i extends DialogInterfaceOnCancelListenerC0671v {

    /* renamed from: g0, reason: collision with root package name */
    public Dialog f2647g0;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v
    public final Dialog i(Bundle bundle) {
        Dialog dialog = this.f2647g0;
        if (dialog != null) {
            return dialog;
        }
        androidx.fragment.app.M activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            kotlin.jvm.internal.l.e(intent, "fragmentActivity.intent");
            activity.setResult(-1, D.f(intent, null, null));
            activity.finish();
        }
        this.f6086X = false;
        return super.i(bundle);
    }

    @Override // androidx.fragment.app.H, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.f2647g0 instanceof V) && isResumed()) {
            Dialog dialog = this.f2647g0;
            kotlin.jvm.internal.l.d(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((V) dialog).d();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        androidx.fragment.app.M activity;
        String string;
        V dialogC0172m;
        final int i5 = 1;
        final int i6 = 0;
        super.onCreate(bundle);
        if (this.f2647g0 == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            kotlin.jvm.internal.l.e(intent, "intent");
            Bundle i7 = D.i(intent);
            if (i7 != null ? i7.getBoolean("is_fallback", false) : false) {
                string = i7 != null ? i7.getString("url") : null;
                if (K.y(string)) {
                    H1.w wVar = H1.w.f1987a;
                    activity.finish();
                    return;
                }
                String format = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{H1.w.b()}, 1));
                int i8 = DialogC0172m.f2655g0;
                kotlin.jvm.internal.l.d(string, "null cannot be cast to non-null type kotlin.String");
                V.b(activity);
                dialogC0172m = new DialogC0172m(activity, string);
                dialogC0172m.f2616T = format;
                dialogC0172m.f2617U = new P(this) { // from class: N1.h

                    /* renamed from: T, reason: collision with root package name */
                    public final /* synthetic */ C0168i f2646T;

                    {
                        this.f2646T = this;
                    }

                    @Override // N1.P
                    public final void a(Bundle bundle2, H1.q qVar) {
                        switch (i5) {
                            case 0:
                                C0168i this$0 = this.f2646T;
                                kotlin.jvm.internal.l.f(this$0, "this$0");
                                androidx.fragment.app.M activity2 = this$0.getActivity();
                                if (activity2 != null) {
                                    Intent intent2 = activity2.getIntent();
                                    kotlin.jvm.internal.l.e(intent2, "fragmentActivity.intent");
                                    activity2.setResult(qVar == null ? -1 : 0, D.f(intent2, bundle2, qVar));
                                    activity2.finish();
                                    break;
                                }
                                break;
                            default:
                                C0168i this$02 = this.f2646T;
                                kotlin.jvm.internal.l.f(this$02, "this$0");
                                androidx.fragment.app.M activity3 = this$02.getActivity();
                                if (activity3 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle2 == null) {
                                        bundle2 = new Bundle();
                                    }
                                    intent3.putExtras(bundle2);
                                    activity3.setResult(-1, intent3);
                                    activity3.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
            } else {
                String string2 = i7 != null ? i7.getString("action") : null;
                Bundle bundle2 = i7 != null ? i7.getBundle("params") : null;
                if (K.y(string2)) {
                    H1.w wVar2 = H1.w.f1987a;
                    activity.finish();
                    return;
                }
                kotlin.jvm.internal.l.d(string2, "null cannot be cast to non-null type kotlin.String");
                Date date = C0144a.f1892d0;
                C0144a b2 = X2.H.b();
                string = X2.H.c() ? null : H1.w.b();
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                P p6 = new P(this) { // from class: N1.h

                    /* renamed from: T, reason: collision with root package name */
                    public final /* synthetic */ C0168i f2646T;

                    {
                        this.f2646T = this;
                    }

                    @Override // N1.P
                    public final void a(Bundle bundle22, H1.q qVar) {
                        switch (i6) {
                            case 0:
                                C0168i this$0 = this.f2646T;
                                kotlin.jvm.internal.l.f(this$0, "this$0");
                                androidx.fragment.app.M activity2 = this$0.getActivity();
                                if (activity2 != null) {
                                    Intent intent2 = activity2.getIntent();
                                    kotlin.jvm.internal.l.e(intent2, "fragmentActivity.intent");
                                    activity2.setResult(qVar == null ? -1 : 0, D.f(intent2, bundle22, qVar));
                                    activity2.finish();
                                    break;
                                }
                                break;
                            default:
                                C0168i this$02 = this.f2646T;
                                kotlin.jvm.internal.l.f(this$02, "this$0");
                                androidx.fragment.app.M activity3 = this$02.getActivity();
                                if (activity3 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle22 == null) {
                                        bundle22 = new Bundle();
                                    }
                                    intent3.putExtras(bundle22);
                                    activity3.setResult(-1, intent3);
                                    activity3.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (b2 != null) {
                    bundle2.putString("app_id", b2.f1902Z);
                    bundle2.putString("access_token", b2.f1899W);
                } else {
                    bundle2.putString("app_id", string);
                }
                V.b(activity);
                dialogC0172m = new V(activity, string2, bundle2, 1, p6);
            }
            this.f2647g0 = dialogC0172m;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v, androidx.fragment.app.H
    public final void onDestroyView() {
        Dialog dialog = this.f6090b0;
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        Dialog dialog = this.f2647g0;
        if (dialog instanceof V) {
            kotlin.jvm.internal.l.d(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((V) dialog).d();
        }
    }
}
