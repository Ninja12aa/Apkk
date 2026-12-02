package M1;

import B0.DialogInterfaceOnCancelListenerC0057u;
import O2.K7;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Date;
import t1.C1696b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0140l extends DialogInterfaceOnCancelListenerC0057u {

    /* renamed from: d1, reason: collision with root package name */
    public Dialog f2081d1;

    @Override // B0.DialogInterfaceOnCancelListenerC0057u, B0.C
    public final void C() {
        Dialog dialog = this.f626Y0;
        if (dialog != null) {
            C0.b bVar = C0.c.f674a;
            C0.c.b(new C0.h(this, "Attempting to get retain instance for fragment " + this));
            C0.c.a(this).getClass();
            if (this.f387u0) {
                dialog.setDismissMessage(null);
            }
        }
        super.C();
    }

    @Override // B0.C
    public final void G() {
        this.f390x0 = true;
        Dialog dialog = this.f2081d1;
        if (dialog instanceof d0) {
            G5.i.d("null cannot be cast to non-null type com.facebook.internal.WebDialog", dialog);
            ((d0) dialog).d();
        }
    }

    @Override // B0.DialogInterfaceOnCancelListenerC0057u
    public final Dialog R(Bundle bundle) {
        Dialog dialog = this.f2081d1;
        if (dialog == null) {
            B0.H l4 = l();
            if (l4 != null) {
                Intent intent = l4.getIntent();
                G5.i.e("fragmentActivity.intent", intent);
                l4.setResult(-1, J.e(intent, null, null));
                l4.finish();
            }
            this.U0 = false;
            return super.R(bundle);
        }
        return dialog;
    }

    @Override // B0.C, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        G5.i.f("newConfig", configuration);
        this.f390x0 = true;
        Dialog dialog = this.f2081d1;
        if ((dialog instanceof d0) && this.f355H >= 7) {
            G5.i.d("null cannot be cast to non-null type com.facebook.internal.WebDialog", dialog);
            ((d0) dialog).d();
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [M1.d0, android.app.Dialog] */
    @Override // B0.DialogInterfaceOnCancelListenerC0057u, B0.C
    public final void z(Bundle bundle) {
        B0.H l4;
        boolean z3;
        d0 d0Var;
        String str;
        Bundle bundle2;
        super.z(bundle);
        if (this.f2081d1 != null || (l4 = l()) == null) {
            return;
        }
        Intent intent = l4.getIntent();
        G5.i.e("intent", intent);
        Bundle h6 = J.h(intent);
        final int i6 = 0;
        if (h6 != null) {
            z3 = h6.getBoolean("is_fallback", false);
        } else {
            z3 = false;
        }
        String str2 = null;
        if (!z3) {
            if (h6 != null) {
                str = h6.getString("action");
            } else {
                str = null;
            }
            if (h6 != null) {
                bundle2 = h6.getBundle("params");
            } else {
                bundle2 = null;
            }
            if (T.y(str)) {
                t1.s sVar = t1.s.f12996a;
                l4.finish();
                return;
            }
            G5.i.d("null cannot be cast to non-null type kotlin.String", str);
            Date date = C1696b.f12919e0;
            C1696b b6 = K7.b();
            if (!K7.c()) {
                str2 = t1.s.b();
            }
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            Y y2 = new Y(this) { // from class: M1.k

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C0140l f2080L;

                {
                    this.f2080L = this;
                }

                @Override // M1.Y
                public final void a(Bundle bundle3, t1.n nVar) {
                    int i7;
                    switch (i6) {
                        case 0:
                            B0.H l6 = this.f2080L.l();
                            if (l6 != null) {
                                Intent intent2 = l6.getIntent();
                                G5.i.e("fragmentActivity.intent", intent2);
                                Intent e5 = J.e(intent2, bundle3, nVar);
                                if (nVar == null) {
                                    i7 = -1;
                                } else {
                                    i7 = 0;
                                }
                                l6.setResult(i7, e5);
                                l6.finish();
                                return;
                            }
                            return;
                        default:
                            B0.H l7 = this.f2080L.l();
                            if (l7 != null) {
                                Intent intent3 = new Intent();
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                intent3.putExtras(bundle3);
                                l7.setResult(-1, intent3);
                                l7.finish();
                                return;
                            }
                            return;
                    }
                }
            };
            if (b6 != null) {
                bundle2.putString("app_id", b6.f12929a0);
                bundle2.putString("access_token", b6.f12926X);
            } else {
                bundle2.putString("app_id", str2);
            }
            d0.b(l4);
            d0Var = new d0(l4, str, bundle2, U1.J.FACEBOOK, y2);
        } else {
            if (h6 != null) {
                str2 = h6.getString("url");
            }
            if (T.y(str2)) {
                t1.s sVar2 = t1.s.f12996a;
                l4.finish();
                return;
            }
            final int i7 = 1;
            String format = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{t1.s.b()}, 1));
            int i8 = DialogC0144p.h0;
            G5.i.d("null cannot be cast to non-null type kotlin.String", str2);
            d0.b(l4);
            AbstractC0138j.m();
            int i9 = d0.f2059f0;
            if (i9 == 0) {
                AbstractC0138j.m();
                i9 = d0.f2059f0;
            }
            ?? dialog = new Dialog(l4, i9);
            dialog.f2060H = str2;
            dialog.f2061L = format;
            dialog.f2062M = new Y(this) { // from class: M1.k

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C0140l f2080L;

                {
                    this.f2080L = this;
                }

                @Override // M1.Y
                public final void a(Bundle bundle3, t1.n nVar) {
                    int i72;
                    switch (i7) {
                        case 0:
                            B0.H l6 = this.f2080L.l();
                            if (l6 != null) {
                                Intent intent2 = l6.getIntent();
                                G5.i.e("fragmentActivity.intent", intent2);
                                Intent e5 = J.e(intent2, bundle3, nVar);
                                if (nVar == null) {
                                    i72 = -1;
                                } else {
                                    i72 = 0;
                                }
                                l6.setResult(i72, e5);
                                l6.finish();
                                return;
                            }
                            return;
                        default:
                            B0.H l7 = this.f2080L.l();
                            if (l7 != null) {
                                Intent intent3 = new Intent();
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                intent3.putExtras(bundle3);
                                l7.setResult(-1, intent3);
                                l7.finish();
                                return;
                            }
                            return;
                    }
                }
            };
            d0Var = dialog;
        }
        this.f2081d1 = d0Var;
    }
}
