package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class w1 {
    private v1 A;
    private v1 B;
    private v1 C;
    private v1 D;
    private v1 E;
    private v1 F;
    private v1 G;
    private v1 H;
    private v1 I;
    private v1 J;
    private v1 K;
    private v1 L;
    private v1 M;
    private v1 N;
    private v1 O;
    private v1 P;
    private v1 Q;
    private v1 R;
    private v1 S;
    private v1 T;
    private v1 U;
    private v1 V;
    private v1 W;
    private v1 X;
    private v1 Y;
    private v1 Z;

    /* renamed from: a, reason: collision with root package name */
    private v1 f24543a;

    /* renamed from: a0, reason: collision with root package name */
    private v1 f24544a0;

    /* renamed from: b, reason: collision with root package name */
    private v1 f24545b;

    /* renamed from: b0, reason: collision with root package name */
    private v1 f24546b0;

    /* renamed from: c, reason: collision with root package name */
    private v1 f24547c;

    /* renamed from: c0, reason: collision with root package name */
    private v1 f24548c0;

    /* renamed from: d, reason: collision with root package name */
    private v1 f24549d;

    /* renamed from: d0, reason: collision with root package name */
    private v1 f24550d0;

    /* renamed from: e, reason: collision with root package name */
    private v1 f24551e;

    /* renamed from: e0, reason: collision with root package name */
    private v1 f24552e0;

    /* renamed from: f, reason: collision with root package name */
    private v1 f24553f;

    /* renamed from: f0, reason: collision with root package name */
    private v1 f24554f0;

    /* renamed from: g, reason: collision with root package name */
    private v1 f24555g;

    /* renamed from: g0, reason: collision with root package name */
    private v1 f24556g0;

    /* renamed from: h, reason: collision with root package name */
    private v1 f24557h;

    /* renamed from: h0, reason: collision with root package name */
    private v1 f24558h0;

    /* renamed from: i, reason: collision with root package name */
    private v1 f24559i;

    /* renamed from: i0, reason: collision with root package name */
    private v1 f24560i0;

    /* renamed from: j, reason: collision with root package name */
    private v1 f24561j;

    /* renamed from: j0, reason: collision with root package name */
    private v1 f24562j0;

    /* renamed from: k, reason: collision with root package name */
    private v1 f24563k;

    /* renamed from: k0, reason: collision with root package name */
    private v1 f24564k0;

    /* renamed from: l, reason: collision with root package name */
    private v1 f24565l;

    /* renamed from: l0, reason: collision with root package name */
    private v1 f24566l0;

    /* renamed from: m, reason: collision with root package name */
    private v1 f24567m;

    /* renamed from: n, reason: collision with root package name */
    private v1 f24568n;

    /* renamed from: o, reason: collision with root package name */
    private v1 f24569o;

    /* renamed from: p, reason: collision with root package name */
    private v1 f24570p;

    /* renamed from: q, reason: collision with root package name */
    private v1 f24571q;

    /* renamed from: r, reason: collision with root package name */
    private v1 f24572r;

    /* renamed from: s, reason: collision with root package name */
    private v1 f24573s;

    /* renamed from: t, reason: collision with root package name */
    private v1 f24574t;

    /* renamed from: u, reason: collision with root package name */
    private v1 f24575u;

    /* renamed from: v, reason: collision with root package name */
    private v1 f24576v;

    /* renamed from: w, reason: collision with root package name */
    private v1 f24577w;

    /* renamed from: x, reason: collision with root package name */
    private v1 f24578x;

    /* renamed from: y, reason: collision with root package name */
    private v1 f24579y;

    /* renamed from: z, reason: collision with root package name */
    private v1 f24580z;

    w1(JSONObject jSONObject) {
        String str;
        try {
            if (!jSONObject.has("Init") || jSONObject.isNull("Init")) {
                str = "InvitationAccepted";
            } else {
                str = "InvitationAccepted";
                this.f24543a = new v1(jSONObject.getJSONObject("Init"));
            }
            if (jSONObject.has("ShowForm") && !jSONObject.isNull("ShowForm")) {
                this.f24545b = new v1(jSONObject.getJSONObject("ShowForm"));
            }
            if (jSONObject.has("SetCustomParameter") && !jSONObject.isNull("SetCustomParameter")) {
                this.f24547c = new v1(jSONObject.getJSONObject("SetCustomParameter"));
            }
            if (jSONObject.has("SetCustomParameters") && !jSONObject.isNull("SetCustomParameters")) {
                this.f24549d = new v1(jSONObject.getJSONObject("SetCustomParameters"));
            }
            if (jSONObject.has("EnableIntercept") && !jSONObject.isNull("EnableIntercept")) {
                this.f24551e = new v1(jSONObject.getJSONObject("EnableIntercept"));
            }
            if (jSONObject.has("DisableIntercept") && !jSONObject.isNull("DisableIntercept")) {
                this.f24553f = new v1(jSONObject.getJSONObject("DisableIntercept"));
            }
            if (jSONObject.has("HandleNotification") && !jSONObject.isNull("HandleNotification")) {
                this.f24555g = new v1(jSONObject.getJSONObject("HandleNotification"));
            }
            if (jSONObject.has("StopSDK") && !jSONObject.isNull("StopSDK")) {
                this.f24557h = new v1(jSONObject.getJSONObject("StopSDK"));
            }
            if (jSONObject.has("RevertStopSDK") && !jSONObject.isNull("RevertStopSDK")) {
                this.f24559i = new v1(jSONObject.getJSONObject("RevertStopSDK"));
            }
            if (jSONObject.has("FeedbackRetryMechanism") && !jSONObject.isNull("FeedbackRetryMechanism")) {
                this.f24561j = new v1(jSONObject.getJSONObject("FeedbackRetryMechanism"));
            }
            if (jSONObject.has("MediaFeedbackRetryMechanism") && !jSONObject.isNull("MediaFeedbackRetryMechanism")) {
                this.f24563k = new v1(jSONObject.getJSONObject("MediaFeedbackRetryMechanism"));
            }
            if (jSONObject.has("InvitationDisplayed") && !jSONObject.isNull("InvitationDisplayed")) {
                this.f24565l = new v1(jSONObject.getJSONObject("InvitationDisplayed"));
            }
            String str2 = str;
            if (jSONObject.has(str2) && !jSONObject.isNull(str2)) {
                this.f24567m = new v1(jSONObject.getJSONObject(str2));
            }
            if (jSONObject.has("InvitationDeclined") && !jSONObject.isNull("InvitationDeclined")) {
                this.f24568n = new v1(jSONObject.getJSONObject("InvitationDeclined"));
            }
            if (jSONObject.has("InvitationDeferred") && !jSONObject.isNull("InvitationDeferred")) {
                this.f24569o = new v1(jSONObject.getJSONObject("InvitationDeferred"));
            }
            if (jSONObject.has("CustomInterceptAccepted") && !jSONObject.isNull("CustomInterceptAccepted")) {
                this.f24571q = new v1(jSONObject.getJSONObject("CustomInterceptAccepted"));
            }
            if (jSONObject.has("CustomInterceptDeclined") && !jSONObject.isNull("CustomInterceptDeclined")) {
                this.f24572r = new v1(jSONObject.getJSONObject("CustomInterceptDeclined"));
            }
            if (jSONObject.has("CustomInterceptDeferred") && !jSONObject.isNull("CustomInterceptDeferred")) {
                this.f24573s = new v1(jSONObject.getJSONObject("CustomInterceptDeferred"));
            }
            if (jSONObject.has("CustomInterceptSkipped") && !jSONObject.isNull("CustomInterceptSkipped")) {
                this.f24574t = new v1(jSONObject.getJSONObject("CustomInterceptSkipped"));
            }
            if (jSONObject.has("InitCallback") && !jSONObject.isNull("InitCallback")) {
                this.f24578x = new v1(jSONObject.getJSONObject("InitCallback"));
            }
            if (jSONObject.has("ShowFormCallback") && !jSONObject.isNull("ShowFormCallback")) {
                this.f24579y = new v1(jSONObject.getJSONObject("ShowFormCallback"));
            }
            if (jSONObject.has("FormDisplayed") && !jSONObject.isNull("FormDisplayed")) {
                this.f24580z = new v1(jSONObject.getJSONObject("FormDisplayed"));
            }
            if (jSONObject.has("FormLoaded") && !jSONObject.isNull("FormLoaded")) {
                this.A = new v1(jSONObject.getJSONObject("FormLoaded"));
            }
            if (jSONObject.has("FormSubmitted") && !jSONObject.isNull("FormSubmitted")) {
                this.B = new v1(jSONObject.getJSONObject("FormSubmitted"));
            }
            if (jSONObject.has("FormDismissed") && !jSONObject.isNull("FormDismissed")) {
                this.C = new v1(jSONObject.getJSONObject("FormDismissed"));
            }
            if (jSONObject.has("FormClosed") && !jSONObject.isNull("FormClosed")) {
                this.D = new v1(jSONObject.getJSONObject("FormClosed"));
            }
            if (jSONObject.has("ThankYouPromptDisplayed") && !jSONObject.isNull("ThankYouPromptDisplayed")) {
                this.E = new v1(jSONObject.getJSONObject("ThankYouPromptDisplayed"));
            }
            if (jSONObject.has("PromptDisplayed") && !jSONObject.isNull("PromptDisplayed")) {
                this.F = new v1(jSONObject.getJSONObject("PromptDisplayed"));
            }
            if (jSONObject.has("PromptAccepted") && !jSONObject.isNull("PromptAccepted")) {
                this.G = new v1(jSONObject.getJSONObject("PromptAccepted"));
            }
            if (jSONObject.has("PromptDeclined") && !jSONObject.isNull("PromptDeclined")) {
                this.H = new v1(jSONObject.getJSONObject("PromptDeclined"));
            }
            if (jSONObject.has("PromptDeferred") && !jSONObject.isNull("PromptDeferred")) {
                this.I = new v1(jSONObject.getJSONObject("PromptDeferred"));
            }
            if (jSONObject.has("PromptTriggered") && !jSONObject.isNull("PromptTriggered")) {
                this.J = new v1(jSONObject.getJSONObject("PromptTriggered"));
            }
            if (jSONObject.has("RefreshSession") && !jSONObject.isNull("RefreshSession")) {
                this.K = new v1(jSONObject.getJSONObject("RefreshSession"));
            }
            if (jSONObject.has("FormLoadSpinner") && !jSONObject.isNull("FormLoadSpinner")) {
                this.L = new v1(jSONObject.getJSONObject("FormLoadSpinner"));
            }
            if (jSONObject.has("SubmitFeedback") && !jSONObject.isNull("SubmitFeedback")) {
                this.M = new v1(jSONObject.getJSONObject("SubmitFeedback"));
            }
            if (jSONObject.has("MediaCaptureSubmit") && !jSONObject.isNull("MediaCaptureSubmit")) {
                this.N = new v1(jSONObject.getJSONObject("MediaCaptureSubmit"));
            }
            if (jSONObject.has("MediaCaptureCollected") && !jSONObject.isNull("MediaCaptureCollected")) {
                this.O = new v1(jSONObject.getJSONObject("MediaCaptureCollected"));
            }
            if (jSONObject.has("SetInvitationListener") && !jSONObject.isNull("SetInvitationListener")) {
                this.P = new v1(jSONObject.getJSONObject("SetInvitationListener"));
            }
            if (jSONObject.has("SetInterceptListener") && !jSONObject.isNull("SetInterceptListener")) {
                this.Q = new v1(jSONObject.getJSONObject("SetInterceptListener"));
            }
            if (jSONObject.has("SetCustomInterceptListener") && !jSONObject.isNull("SetCustomInterceptListener")) {
                this.R = new v1(jSONObject.getJSONObject("SetCustomInterceptListener"));
            }
            if (jSONObject.has("SetFormListener") && !jSONObject.isNull("SetFormListener")) {
                this.S = new v1(jSONObject.getJSONObject("SetFormListener"));
            }
            if (jSONObject.has("SetFeedbackListener") && !jSONObject.isNull("SetFeedbackListener")) {
                this.T = new v1(jSONObject.getJSONObject("SetFeedbackListener"));
            }
            if (jSONObject.has("Logger") && !jSONObject.isNull("Logger")) {
                this.U = new v1(jSONObject.getJSONObject("Logger"));
            }
            if (jSONObject.has("SetInterceptCallback") && !jSONObject.isNull("SetInterceptCallback")) {
                this.V = new v1(jSONObject.getJSONObject("SetInterceptCallback"));
            }
            if (jSONObject.has("SetCustomInterceptCallback") && !jSONObject.isNull("SetCustomInterceptCallback")) {
                this.W = new v1(jSONObject.getJSONObject("SetCustomInterceptCallback"));
            }
            if (jSONObject.has("CustomInterceptTriggerCallback") && !jSONObject.isNull("CustomInterceptTriggerCallback")) {
                this.X = new v1(jSONObject.getJSONObject("CustomInterceptTriggerCallback"));
            }
            if (jSONObject.has("SetFormCallback") && !jSONObject.isNull("SetFormCallback")) {
                this.Y = new v1(jSONObject.getJSONObject("SetFormCallback"));
            }
            if (jSONObject.has("SetCustomAppearance") && !jSONObject.isNull("SetCustomAppearance")) {
                this.f24575u = new v1(jSONObject.getJSONObject("SetCustomAppearance"));
            }
            if (jSONObject.has("CloseEngagement") && !jSONObject.isNull("CloseEngagement")) {
                this.f24576v = new v1(jSONObject.getJSONObject("CloseEngagement"));
            }
            if (jSONObject.has("SetUserId") && !jSONObject.isNull("SetUserId")) {
                this.f24577w = new v1(jSONObject.getJSONObject("SetUserId"));
            }
            if (jSONObject.has("SetFeedbackCallback") && !jSONObject.isNull("SetFeedbackCallback")) {
                this.Z = new v1(jSONObject.getJSONObject("SetFeedbackCallback"));
            }
            if (jSONObject.has("PreLoadMechanism") && !jSONObject.isNull("PreLoadMechanism")) {
                this.f24544a0 = new v1(jSONObject.getJSONObject("PreLoadMechanism"));
            }
            if (jSONObject.has("TargetEvaluator") && !jSONObject.isNull("TargetEvaluator")) {
                this.f24546b0 = new v1(jSONObject.getJSONObject("TargetEvaluator"));
            }
            if (jSONObject.has("NativeTargetEvaluator") && !jSONObject.isNull("NativeTargetEvaluator")) {
                this.f24548c0 = new v1(jSONObject.getJSONObject("NativeTargetEvaluator"));
            }
            if (jSONObject.has("InterceptMechanism") && !jSONObject.isNull("InterceptMechanism")) {
                this.f24550d0 = new v1(jSONObject.getJSONObject("InterceptMechanism"));
            }
            if (jSONObject.has("RestClient") && !jSONObject.isNull("RestClient")) {
                this.f24552e0 = new v1(jSONObject.getJSONObject("RestClient"));
            }
            if (jSONObject.has("InternalError") && !jSONObject.isNull("InternalError")) {
                this.f24554f0 = new v1(jSONObject.getJSONObject("InternalError"));
            }
            if (jSONObject.has("SetActivity") && !jSONObject.isNull("SetActivity")) {
                this.f24556g0 = new v1(jSONObject.getJSONObject("SetActivity"));
            }
            if (jSONObject.has("MedalliaCrash") && !jSONObject.isNull("MedalliaCrash")) {
                this.f24558h0 = new v1(jSONObject.getJSONObject("MedalliaCrash"));
            }
            if (jSONObject.has("InitOfflineMechanism") && !jSONObject.isNull("InitOfflineMechanism")) {
                this.f24560i0 = new v1(jSONObject.getJSONObject("InitOfflineMechanism"));
            }
            if (jSONObject.has("ResourcesSize") && !jSONObject.isNull("ResourcesSize")) {
                this.f24562j0 = new v1(jSONObject.getJSONObject("ResourcesSize"));
            }
            if (jSONObject.has("RestoreFromKillSDK") && !jSONObject.isNull("RestoreFromKillSDK")) {
                this.f24566l0 = new v1(jSONObject.getJSONObject("RestoreFromKillSDK"));
            }
            if (jSONObject.has("DeleteStorage") && !jSONObject.isNull("DeleteStorage")) {
                this.f24564k0 = new v1(jSONObject.getJSONObject("DeleteStorage"));
            }
            if (!jSONObject.has("UpdateCustomLocale") || jSONObject.isNull("UpdateCustomLocale")) {
                return;
            }
            this.f24570p = new v1(jSONObject.getJSONObject("UpdateCustomLocale"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    v1 A() {
        return this.f24565l;
    }

    v1 B() {
        return this.U;
    }

    v1 C() {
        return this.f24558h0;
    }

    public v1 D() {
        return this.O;
    }

    public v1 E() {
        return this.N;
    }

    v1 F() {
        return this.f24563k;
    }

    v1 G() {
        return this.f24548c0;
    }

    v1 H() {
        return this.f24544a0;
    }

    v1 I() {
        return this.G;
    }

    v1 J() {
        return this.H;
    }

    v1 K() {
        return this.I;
    }

    v1 L() {
        return this.F;
    }

    v1 M() {
        return this.J;
    }

    v1 N() {
        return this.K;
    }

    v1 O() {
        return this.f24562j0;
    }

    v1 P() {
        return this.f24552e0;
    }

    v1 Q() {
        return this.f24566l0;
    }

    v1 R() {
        return this.f24559i;
    }

    v1 S() {
        return this.f24556g0;
    }

    v1 T() {
        return this.f24575u;
    }

    v1 U() {
        return this.W;
    }

    v1 V() {
        return this.R;
    }

    v1 W() {
        return this.f24547c;
    }

    v1 X() {
        return this.f24549d;
    }

    v1 Y() {
        return this.Z;
    }

    v1 Z() {
        return this.T;
    }

    v1 a() {
        return this.f24576v;
    }

    v1 a0() {
        return this.Y;
    }

    v1 b() {
        return this.f24571q;
    }

    v1 b0() {
        return this.S;
    }

    v1 c() {
        return this.f24572r;
    }

    v1 c0() {
        return this.V;
    }

    v1 d() {
        return this.f24573s;
    }

    v1 d0() {
        return this.Q;
    }

    v1 e() {
        return this.f24574t;
    }

    v1 e0() {
        return this.P;
    }

    v1 f() {
        return this.X;
    }

    v1 f0() {
        return this.f24577w;
    }

    v1 g() {
        return this.f24564k0;
    }

    v1 g0() {
        return this.f24545b;
    }

    v1 h() {
        return this.f24553f;
    }

    v1 h0() {
        return this.f24579y;
    }

    v1 i() {
        return this.f24551e;
    }

    v1 i0() {
        return this.f24557h;
    }

    v1 j() {
        return this.f24561j;
    }

    v1 j0() {
        return this.M;
    }

    v1 k() {
        return this.D;
    }

    v1 k0() {
        return this.f24546b0;
    }

    v1 l() {
        return this.C;
    }

    v1 l0() {
        return this.f24570p;
    }

    v1 m() {
        return this.f24580z;
    }

    String m0() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"Init\":");
            v1 v1Var = this.f24543a;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(v1Var == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var.e());
            sb2.append(",\"ShowForm\":");
            v1 v1Var2 = this.f24545b;
            sb2.append(v1Var2 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var2.e());
            sb2.append(",\"SetCustomParameter\":");
            v1 v1Var3 = this.f24547c;
            sb2.append(v1Var3 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var3.e());
            sb2.append(",\"SetCustomParameters\":");
            v1 v1Var4 = this.f24549d;
            sb2.append(v1Var4 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var4.e());
            sb2.append(",\"EnableIntercept\":");
            v1 v1Var5 = this.f24551e;
            sb2.append(v1Var5 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var5.e());
            sb2.append(",\"DisableIntercept\":");
            v1 v1Var6 = this.f24553f;
            sb2.append(v1Var6 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var6.e());
            sb2.append(",\"HandleNotification\":");
            v1 v1Var7 = this.f24555g;
            sb2.append(v1Var7 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var7.e());
            sb2.append(",\"StopSDK\":");
            v1 v1Var8 = this.f24557h;
            sb2.append(v1Var8 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var8.e());
            sb2.append(",\"RevertStopSDK\":");
            v1 v1Var9 = this.f24559i;
            sb2.append(v1Var9 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var9.e());
            sb2.append(",\"FeedbackRetryMechanism\":");
            v1 v1Var10 = this.f24561j;
            sb2.append(v1Var10 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var10.e());
            sb2.append(",\"MediaFeedbackRetryMechanism\":");
            v1 v1Var11 = this.f24563k;
            sb2.append(v1Var11 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var11.e());
            sb2.append(",\"InvitationDisplayed\":");
            v1 v1Var12 = this.f24565l;
            sb2.append(v1Var12 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var12.e());
            sb2.append(",\"InvitationAccepted\":");
            v1 v1Var13 = this.f24567m;
            sb2.append(v1Var13 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var13.e());
            sb2.append(",\"InvitationDeclined\":");
            v1 v1Var14 = this.f24568n;
            sb2.append(v1Var14 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var14.e());
            sb2.append(",\"InvitationDeferred\":");
            v1 v1Var15 = this.f24569o;
            sb2.append(v1Var15 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var15.e());
            sb2.append(",\"CustomInterceptAccepted\":");
            v1 v1Var16 = this.f24571q;
            sb2.append(v1Var16 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var16.e());
            sb2.append(",\"CustomInterceptDeclined\":");
            v1 v1Var17 = this.f24572r;
            sb2.append(v1Var17 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var17.e());
            sb2.append(",\"CustomInterceptSkipped\":");
            v1 v1Var18 = this.f24574t;
            sb2.append(v1Var18 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var18.e());
            sb2.append(",\"CustomInterceptDeferred\":");
            v1 v1Var19 = this.f24573s;
            sb2.append(v1Var19 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var19.e());
            sb2.append(",\"InitCallback\":");
            v1 v1Var20 = this.f24578x;
            sb2.append(v1Var20 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var20.e());
            sb2.append(",\"ShowFormCallback\":");
            v1 v1Var21 = this.f24579y;
            sb2.append(v1Var21 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var21.e());
            sb2.append(",\"FormDisplayed\":");
            v1 v1Var22 = this.f24580z;
            sb2.append(v1Var22 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var22.e());
            sb2.append(",\"FormLoaded\":");
            v1 v1Var23 = this.A;
            sb2.append(v1Var23 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var23.e());
            sb2.append(",\"FormSubmitted\":");
            v1 v1Var24 = this.B;
            sb2.append(v1Var24 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var24.e());
            sb2.append(",\"FormDismissed\":");
            v1 v1Var25 = this.C;
            sb2.append(v1Var25 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var25.e());
            sb2.append(",\"FormClosed\":");
            v1 v1Var26 = this.D;
            sb2.append(v1Var26 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var26.e());
            sb2.append(",\"ThankYouPromptDisplayed\":");
            v1 v1Var27 = this.E;
            sb2.append(v1Var27 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var27.e());
            sb2.append(",\"PromptDisplayed\":");
            v1 v1Var28 = this.F;
            sb2.append(v1Var28 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var28.e());
            sb2.append(",\"PromptAccepted\":");
            v1 v1Var29 = this.G;
            sb2.append(v1Var29 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var29.e());
            sb2.append(",\"PromptDeclined\":");
            v1 v1Var30 = this.H;
            sb2.append(v1Var30 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var30.e());
            sb2.append(",\"PromptDeferred\":");
            v1 v1Var31 = this.I;
            sb2.append(v1Var31 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var31.e());
            sb2.append(",\"PromptTriggered\":");
            v1 v1Var32 = this.J;
            sb2.append(v1Var32 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var32.e());
            sb2.append(",\"RefreshSession\":");
            v1 v1Var33 = this.K;
            sb2.append(v1Var33 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var33.e());
            sb2.append(",\"FormLoadSpinner\":");
            v1 v1Var34 = this.L;
            sb2.append(v1Var34 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var34.e());
            sb2.append(",\"SubmitFeedback\":");
            v1 v1Var35 = this.M;
            sb2.append(v1Var35 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var35.e());
            sb2.append(",\"MediaCaptureSubmit\":");
            v1 v1Var36 = this.N;
            sb2.append(v1Var36 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var36.e());
            sb2.append(",\"MediaCaptureCollected\":");
            v1 v1Var37 = this.O;
            sb2.append(v1Var37 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var37.e());
            sb2.append(",\"SetInvitationListener\":");
            v1 v1Var38 = this.P;
            sb2.append(v1Var38 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var38.e());
            sb2.append(",\"SetInterceptListener\":");
            v1 v1Var39 = this.Q;
            sb2.append(v1Var39 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var39.e());
            sb2.append(",\"SetCustomInterceptListener\":");
            v1 v1Var40 = this.R;
            sb2.append(v1Var40 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var40.e());
            sb2.append(",\"SetFormListener\":");
            v1 v1Var41 = this.S;
            sb2.append(v1Var41 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var41.e());
            sb2.append(",\"SetCustomAppearance\":");
            v1 v1Var42 = this.f24575u;
            sb2.append(v1Var42 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var42.e());
            sb2.append(",\"CloseEngagement\":");
            v1 v1Var43 = this.f24576v;
            sb2.append(v1Var43 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var43.e());
            sb2.append(",\"SetUserId\":");
            v1 v1Var44 = this.f24577w;
            sb2.append(v1Var44 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var44.e());
            sb2.append(",\"SetFeedbackListener\":");
            v1 v1Var45 = this.T;
            sb2.append(v1Var45 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var45.e());
            sb2.append(",\"Logger\":");
            v1 v1Var46 = this.U;
            sb2.append(v1Var46 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var46.e());
            sb2.append(",\"SetInterceptCallback\":");
            v1 v1Var47 = this.V;
            sb2.append(v1Var47 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var47.e());
            sb2.append(",\"SetCustomInterceptCallback\":");
            sb2.append(this.V == null ? com.google.maps.android.BuildConfig.TRAVIS : this.W.e());
            sb2.append(",\"CustomInterceptTriggerCallback\":");
            v1 v1Var48 = this.X;
            sb2.append(v1Var48 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var48.e());
            sb2.append(",\"SetFormCallback\":");
            v1 v1Var49 = this.Y;
            sb2.append(v1Var49 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var49.e());
            sb2.append(",\"SetFeedbackCallback\":");
            v1 v1Var50 = this.Z;
            sb2.append(v1Var50 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var50.e());
            sb2.append(",\"PreLoadMechanism\":");
            v1 v1Var51 = this.f24544a0;
            sb2.append(v1Var51 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var51.e());
            sb2.append(",\"TargetEvaluator\":");
            v1 v1Var52 = this.f24546b0;
            sb2.append(v1Var52 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var52.e());
            sb2.append(",\"NativeTargetEvaluator\":");
            v1 v1Var53 = this.f24548c0;
            sb2.append(v1Var53 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var53.e());
            sb2.append(",\"InterceptMechanism\":");
            v1 v1Var54 = this.f24550d0;
            sb2.append(v1Var54 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var54.e());
            sb2.append(",\"RestClient\":");
            v1 v1Var55 = this.f24552e0;
            sb2.append(v1Var55 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var55.e());
            sb2.append(",\"InternalError\":");
            v1 v1Var56 = this.f24554f0;
            sb2.append(v1Var56 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var56.e());
            sb2.append(",\"SetActivity\":");
            v1 v1Var57 = this.f24556g0;
            sb2.append(v1Var57 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var57.e());
            sb2.append(",\"MedalliaCrash\":");
            v1 v1Var58 = this.f24558h0;
            sb2.append(v1Var58 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var58.e());
            sb2.append(",\"InitOfflineMechanism\":");
            v1 v1Var59 = this.f24560i0;
            sb2.append(v1Var59 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var59.e());
            sb2.append(",\"ResourcesSize\":");
            v1 v1Var60 = this.f24562j0;
            sb2.append(v1Var60 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var60.e());
            sb2.append(",\"RestoreFromKillSDK\":");
            v1 v1Var61 = this.f24566l0;
            sb2.append(v1Var61 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var61.e());
            sb2.append(",\"DeleteStorage\":");
            v1 v1Var62 = this.f24564k0;
            sb2.append(v1Var62 == null ? com.google.maps.android.BuildConfig.TRAVIS : v1Var62.e());
            sb2.append(",\"UpdateCustomLocale\":");
            v1 v1Var63 = this.f24570p;
            if (v1Var63 != null) {
                str = v1Var63.e();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    v1 n() {
        return this.L;
    }

    v1 o() {
        return this.A;
    }

    v1 p() {
        return this.B;
    }

    v1 q() {
        return this.E;
    }

    v1 r() {
        return this.f24555g;
    }

    v1 s() {
        return this.f24543a;
    }

    v1 t() {
        return this.f24578x;
    }

    v1 u() {
        return this.f24560i0;
    }

    v1 v() {
        return this.f24550d0;
    }

    v1 w() {
        return this.f24554f0;
    }

    v1 x() {
        return this.f24567m;
    }

    v1 y() {
        return this.f24568n;
    }

    v1 z() {
        return this.f24569o;
    }
}
