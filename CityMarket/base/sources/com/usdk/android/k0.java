package com.usdk.android;

import android.app.Activity;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class k0 extends C2661h {

    public class a {
        public a() {
        }

        public final void a() {
            k0 k0Var = k0.this;
            try {
                k0Var.n();
            } catch (Exception e10) {
                Log.e("n", "Error during resend action: ", e10);
                Error error = Error.GENERIC_SDK_ERROR;
                k0Var.i(error.getCode(), error.getDescription());
                C2670q.b(s0.a(k0Var.f26189f, error, e10.getMessage()));
            }
        }

        public final void b(c0.b bVar) {
            k0 k0Var = k0.this;
            k0Var.getClass();
            Log.d("h", "User submitted data");
            L l9 = k0Var.f26189f;
            if (l9.f26075d < System.currentTimeMillis()) {
                k0Var.f26190g.b();
                return;
            }
            ChallengeActivity challengeActivity = k0Var.f26184a;
            challengeActivity.getClass();
            challengeActivity.runOnUiThread(new RunnableC2659f(challengeActivity));
            l0 l0VarA = l0.a(l9);
            Boolean bool = bVar.f26163b;
            if (bool != null) {
                l0VarA.f26237o = bool.booleanValue() ? "Y" : "N";
            }
            ScaData scaDataA = k0Var.m().a();
            UIType uIType = ((C2669p) k0Var.f26191h).f26290s;
            if (uIType == UIType.OOB) {
                if (l9.f26085n.compareTo(MessageVersion.V2_3_0) >= 0) {
                    l0VarA.f26232j = bVar.f26165d;
                    l0VarA.f26233k = bVar.f26164c;
                } else {
                    l0VarA.f26232j = Boolean.TRUE;
                    if (l9.f26085n == MessageVersion.V2_2_0) {
                        i0 i0Var = l0VarA.f26241s;
                        i0Var.f26214a = bVar.f26165d;
                        i0Var.f26215b = bVar.f26164c;
                    }
                }
            } else if (uIType == UIType.HTML) {
                l0VarA.f26231i = bVar.f26162a;
            } else {
                l0VarA.f26230h = bVar.f26162a;
            }
            if (scaDataA != null && scaDataA.getMethods().contains("BEHAVIORAL_METRICS")) {
                k0Var.b(scaDataA, l0VarA);
            }
            if (scaDataA != null && scaDataA.getMethods().contains("WEBAUTHN")) {
                k0Var.f26193j.getClass();
                k0Var.f26193j.getClass();
            }
            C2670q.a(l0VarA, k0Var.f26188e);
        }

        public final void c(Boolean bool) {
            k0 k0Var = k0.this;
            try {
                k0Var.e(bool);
            } catch (Exception e10) {
                Log.e("n", "Error when user submitted nothing: ", e10);
                Error error = Error.GENERIC_SDK_ERROR;
                k0Var.i(error.getCode(), error.getDescription());
                C2670q.b(s0.a(k0Var.f26189f, error, e10.getMessage()));
            }
        }
    }

    public k0(Activity activity, L l9) {
        super(activity, l9);
        this.f26194k = new a();
    }
}
