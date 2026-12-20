package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.medallia.digital.mobilesdk.AnalyticsBridge;
import com.medallia.digital.mobilesdk.Broadcasts;
import com.medallia.digital.mobilesdk.InviteData;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.MedalliaWebView;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.i1;
import com.medallia.digital.mobilesdk.s1;
import com.medallia.digital.mobilesdk.w3;

/* loaded from: classes3.dex */
class d3 {

    /* renamed from: r, reason: collision with root package name */
    private static final String f23205r = "https://play.google.com/store/apps/details?id=";

    /* renamed from: b, reason: collision with root package name */
    private String f23207b;

    /* renamed from: c, reason: collision with root package name */
    private MDEngagementType f23208c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.app.c f23209d;

    /* renamed from: e, reason: collision with root package name */
    private h4 f23210e;

    /* renamed from: i, reason: collision with root package name */
    private q f23214i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f23215j;

    /* renamed from: k, reason: collision with root package name */
    private h2 f23216k;

    /* renamed from: l, reason: collision with root package name */
    private String f23217l;

    /* renamed from: n, reason: collision with root package name */
    private String f23219n;

    /* renamed from: q, reason: collision with root package name */
    private String f23222q;

    /* renamed from: a, reason: collision with root package name */
    private InviteData f23206a = null;

    /* renamed from: f, reason: collision with root package name */
    private long f23211f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f23212g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f23213h = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f23218m = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f23220o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f23221p = false;

    class a implements OnCompleteListener<ReviewInfo> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReviewManager f23223a;

        /* renamed from: com.medallia.digital.mobilesdk.d3$a$a, reason: collision with other inner class name */
        class C0162a implements OnCompleteListener<Void> {
            C0162a() {
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<Void> task) {
                z3.e("In App review completed successfully");
            }
        }

        a(ReviewManager reviewManager) {
            this.f23223a = reviewManager;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<ReviewInfo> task) {
            if (!task.isSuccessful()) {
                z3.c(task.getException() != null ? task.getException().getMessage() : "In App review Error");
                return;
            }
            z3.e("In App review task success - calling show method");
            try {
                Task<Void> launchReviewFlow = this.f23223a.launchReviewFlow((Activity) g4.c().d().getBaseContext(), task.getResult());
                z3.e("In App review launch review called");
                CollectorsInfrastructure.getInstance().appRatingLastTriggerTimestampCollector.a((u) Long.valueOf(System.currentTimeMillis()));
                AnalyticsBridge.getInstance().reportPromptTriggeredEvent(d3.this.f23214i.a());
                Broadcasts.e.a(Broadcasts.e.a.interceptTriggered, d3.this.f23207b);
                launchReviewFlow.addOnCompleteListener(new C0162a());
            } catch (Exception unused) {
                z3.c("In App review task failure - unable to get current Activity");
                d3.this.f23221p = false;
            }
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23226a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BannerData f23227b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23228c;

        class a extends x {
            a() {
            }

            @Override // com.medallia.digital.mobilesdk.x
            public void a() {
            }

            @Override // com.medallia.digital.mobilesdk.x
            public void b(c3 c3Var) {
                d3.this.a(c3Var);
                d3.this.f23210e = null;
            }

            @Override // com.medallia.digital.mobilesdk.x
            public void c(c3 c3Var) {
                d3.this.c(c3Var);
                d3.this.f23210e = null;
            }

            @Override // com.medallia.digital.mobilesdk.x
            public void a(c3 c3Var) {
                d3.this.b(c3Var);
                d3.this.f23210e = null;
            }

            @Override // com.medallia.digital.mobilesdk.x
            void a(h4 h4Var) {
            }
        }

        b(long j10, BannerData bannerData, boolean z10) {
            this.f23226a = j10;
            this.f23227b = bannerData;
            this.f23228c = z10;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (!d3.this.a(this.f23226a)) {
                d3.this.b();
                return;
            }
            t5 a10 = u7.c().a(this.f23227b.getThemeName());
            d3 d3Var = d3.this;
            d3Var.f23210e = d3Var.a(this.f23227b, this.f23228c, a10, new a());
            if (!d3.this.a(this.f23226a)) {
                d3.this.b();
                d3.this.f23210e = null;
            } else if (d3.this.a(this.f23226a)) {
                d3.this.f23210e.B();
            } else {
                d3.this.a((c3.b) null);
            }
        }
    }

    class c extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23231a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InviteData f23232b;

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                d3.this.c(new c3(null, false));
                if (d3.this.f23209d == null || !d3.this.f23209d.isShowing()) {
                    return;
                }
                d3.this.f23209d.dismiss();
                d3.this.f23209d = null;
            }
        }

        class b implements DialogInterface.OnClickListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                d3.this.b(new c3((c3.c) null, c3.a.buttonClicked, false));
                if (d3.this.f23209d == null || !d3.this.f23209d.isShowing()) {
                    return;
                }
                d3.this.f23209d.dismiss();
                d3.this.f23209d = null;
            }
        }

        /* renamed from: com.medallia.digital.mobilesdk.d3$c$c, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0163c implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0163c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                d3.this.a(new c3((c3.c) null, c3.b.maybeLater, false));
                if (d3.this.f23209d == null || !d3.this.f23209d.isShowing()) {
                    return;
                }
                d3.this.f23209d.dismiss();
                d3.this.f23209d = null;
            }
        }

        class d implements DialogInterface.OnCancelListener {
            d() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                d3.this.a(new c3((c3.c) null, c3.b.androidBackButton, false));
                if (d3.this.f23209d != null) {
                    d3.this.f23209d.dismiss();
                    d3.this.f23209d = null;
                }
            }
        }

        c(long j10, InviteData inviteData) {
            this.f23231a = j10;
            this.f23232b = inviteData;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (!d3.this.a(this.f23231a)) {
                d3.this.b();
                return;
            }
            d3 d3Var = d3.this;
            d3Var.f23209d = d3Var.b(this.f23232b, MDAppearanceMode.unknown, new a(), new b(), new DialogInterfaceOnClickListenerC0163c(), new d());
            if (!d3.this.a(this.f23231a)) {
                d3.this.b();
                d3.this.f23209d = null;
                return;
            }
            if (d3.this.f23209d != null) {
                d3.this.f23209d.show();
            }
            d3.this.a(-1, R.id.invitation_positive);
            d3.this.a(-2, R.id.invitation_negative);
            d3.this.a(-3, R.id.invitation_neutral);
        }
    }

    class d extends t4 {
        d() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            v8.b().a(MedalliaWebView.f.invitationProducer);
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23239a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23240b;

        static {
            int[] iArr = new int[MDInterceptActionType.values().length];
            f23240b = iArr;
            try {
                iArr[MDInterceptActionType.accepted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23240b[MDInterceptActionType.declined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23240b[MDInterceptActionType.skipped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23240b[MDInterceptActionType.deferred.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[MDEngagementType.values().length];
            f23239a = iArr2;
            try {
                iArr2[MDEngagementType.appRating.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23239a[MDEngagementType.form.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    d3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.appcompat.app.c b(InviteData inviteData, MDAppearanceMode mDAppearanceMode, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener) {
        String invitationTitle;
        String invitationBody;
        Context b10;
        int i10;
        String provideButtonText = inviteData.getProvideButtonText();
        String declineButtonText = inviteData.getDeclineButtonText();
        String laterButtonText = inviteData.getLaterButtonText();
        if (inviteData.getType() == InviteData.a.ALERT) {
            invitationTitle = inviteData.getInvitationHeadline();
            invitationBody = inviteData.getInvitationText();
        } else if (inviteData.getBannerData().getInvitationTitle() == null && inviteData.getBannerData().getInvitationBody() == null) {
            if (MDEngagementType.form.equals(this.f23208c)) {
                invitationTitle = g4.c().b().getString(R.string.alert_app_rating_default_title);
                b10 = g4.c().b();
                i10 = R.string.alert_app_rating_default_message;
            } else {
                invitationTitle = g4.c().b().getString(R.string.alert_form_default_title);
                b10 = g4.c().b();
                i10 = R.string.alert_form_default_message;
            }
            invitationBody = b10.getString(i10);
        } else {
            invitationTitle = inviteData.getBannerData().getInvitationTitle();
            invitationBody = inviteData.getBannerData().getInvitationBody();
        }
        return u7.c().a(this.f23220o, provideButtonText, declineButtonText, laterButtonText, invitationTitle, invitationBody, onClickListener, onClickListener2, onClickListener3, onCancelListener, this.f23218m, mDAppearanceMode).create();
    }

    private Intent f() {
        boolean z10;
        boolean z11;
        Intent intent;
        InviteData inviteData;
        ConfigurationContract a10 = t0.c().a();
        boolean z12 = false;
        if (a10 == null || a10.getSdkConfiguration() == null || a10.getSdkConfiguration().getFormConfigurations() == null) {
            z10 = true;
        } else {
            z10 = a10.getSdkConfiguration().getFormConfigurations().isVulnEnabled();
            boolean isInheritOrientation = a10.getSdkConfiguration().getFormConfigurations().isInheritOrientation();
            if (a10.getSdkConfiguration().getMedalliaDigitalBrain() != null) {
                z11 = a10.getSdkConfiguration().getMedalliaDigitalBrain().isRemoveTaskContainingFormActivityOnly();
                z12 = isInheritOrientation;
                h2 c10 = p2.f().c(this.f23207b);
                intent = new Intent(g4.c().b(), (Class<?>) ((c10 == null && c10.getFormViewType() == FormViewType.modal) ? MedalliaModalFormActivity.class : MedalliaFullFormActivity.class));
                intent.putExtra("com.medallia.digital.mobilesdk.form_data", c10);
                intent.putExtra("com.medallia.digital.mobilesdk.vuln_enabled", z10);
                intent.putExtra("com.medallia.digital.mobilesdk.inherit_orientation", z12);
                intent.putExtra("com.medallia.digital.mobilesdk.remove_task", z11);
                inviteData = this.f23206a;
                if (inviteData != null && inviteData.getType() != null) {
                    intent.putExtra("com.medallia.digital.mobilesdk.extra_invite_type", this.f23206a.getType().name());
                }
                intent.addFlags(268435456);
                return intent;
            }
            z12 = isInheritOrientation;
        }
        z11 = false;
        h2 c102 = p2.f().c(this.f23207b);
        intent = new Intent(g4.c().b(), (Class<?>) ((c102 == null && c102.getFormViewType() == FormViewType.modal) ? MedalliaModalFormActivity.class : MedalliaFullFormActivity.class));
        intent.putExtra("com.medallia.digital.mobilesdk.form_data", c102);
        intent.putExtra("com.medallia.digital.mobilesdk.vuln_enabled", z10);
        intent.putExtra("com.medallia.digital.mobilesdk.inherit_orientation", z12);
        intent.putExtra("com.medallia.digital.mobilesdk.remove_task", z11);
        inviteData = this.f23206a;
        if (inviteData != null) {
            intent.putExtra("com.medallia.digital.mobilesdk.extra_invite_type", this.f23206a.getType().name());
        }
        intent.addFlags(268435456);
        return intent;
    }

    private c3.c h() {
        h4 h4Var = this.f23210e;
        if (h4Var == null) {
            return null;
        }
        return h4Var.p();
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) g4.c().a().getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    private void m() {
        try {
            this.f23221p = true;
            ReviewManager create = ReviewManagerFactory.create(g4.c().b());
            Task<ReviewInfo> requestReviewFlow = create.requestReviewFlow();
            z3.e("In App review calling API");
            requestReviewFlow.addOnCompleteListener(new a(create));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        this.f23221p = false;
    }

    protected androidx.appcompat.app.c a(InviteData inviteData, MDAppearanceMode mDAppearanceMode, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener) {
        androidx.appcompat.app.c b10 = b(inviteData, mDAppearanceMode, onClickListener, onClickListener2, onClickListener3, onCancelListener);
        this.f23209d = b10;
        return b10;
    }

    void c() {
        this.f23215j = true;
        try {
            androidx.appcompat.app.c cVar = this.f23209d;
            if (cVar != null && cVar.isShowing()) {
                this.f23209d.dismiss();
                this.f23209d = null;
            }
            h4 h4Var = this.f23210e;
            if (h4Var == null || !h4Var.x()) {
                return;
            }
            this.f23211f = this.f23210e.i();
            this.f23212g = this.f23210e.w();
            this.f23210e.b();
            this.f23210e = null;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected String g() {
        return this.f23207b;
    }

    boolean j() {
        return this.f23221p;
    }

    protected boolean k() {
        InviteData inviteData = this.f23206a;
        return (inviteData == null || inviteData.getType() == null || this.f23206a.getType() != InviteData.a.BANNER) ? false : true;
    }

    boolean l() {
        h4 h4Var;
        androidx.appcompat.app.c cVar = this.f23209d;
        return (cVar != null && cVar.isShowing()) || ((h4Var = this.f23210e) != null && h4Var.x()) || this.f23215j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(c3 c3Var) {
        String a10 = a(this.f23206a);
        if (a10 != null && !a10.equals("CUSTOM")) {
            Broadcasts.e.a(Broadcasts.e.a.interceptAccepted, this.f23207b, a10, this.f23208c, c3Var);
        }
        int i10 = e.f23239a[this.f23208c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            if (a10 != null && !a10.equals("CUSTOM")) {
                AnalyticsBridge.getInstance().reportInvitationAcceptedEvent(this.f23207b, a10, c3Var);
            }
            Intent f10 = f();
            if (f10 != null) {
                g4.c().b().startActivity(f10);
                return;
            }
            return;
        }
        if (a10 != null && !a10.equals("CUSTOM")) {
            AnalyticsBridge.getInstance().reportPromptAcceptedEvent(this.f23207b, a10, c3Var);
        }
        Intent intent = new Intent("com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollectorFilter");
        intent.putExtra("com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollector", System.currentTimeMillis());
        o4.a(g4.c().b()).a(intent);
        Context b10 = g4.c().b();
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setFlags(268435456);
        String str = f23205r + b10.getPackageName();
        q qVar = this.f23214i;
        if (qVar != null && qVar.c() != null) {
            str = f23205r + this.f23214i.c();
        }
        intent2.setData(Uri.parse(str));
        b10.startActivity(intent2);
    }

    private String d() {
        MDEngagementType mDEngagementType = this.f23208c;
        if (mDEngagementType == MDEngagementType.form) {
            h2 h2Var = this.f23216k;
            if (h2Var == null) {
                return null;
            }
            return h2Var.getFormLanguage();
        }
        if (mDEngagementType != MDEngagementType.appRating) {
            if (this.f23218m) {
                return this.f23219n;
            }
            return null;
        }
        q qVar = this.f23214i;
        if (qVar == null) {
            return null;
        }
        return qVar.b();
    }

    protected MDEngagementType e() {
        return this.f23208c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        d dVar = new d();
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(dVar);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            try {
                v7.b().c().execute(dVar);
            } catch (Exception unused) {
                z3.c(e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c3 c3Var) {
        String a10 = a(this.f23206a);
        if (a10 != null && !a10.equals("CUSTOM")) {
            Broadcasts.e.a(Broadcasts.e.a.interceptDeclined, this.f23207b, a10, this.f23208c, c3Var);
        }
        int i10 = e.f23239a[this.f23208c.ordinal()];
        if (i10 == 1) {
            AnalyticsBridge.getInstance().reportPromptDeclinedEvent(this.f23207b, a10, c3Var);
            Intent intent = new Intent("com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollectorFilter");
            intent.putExtra("com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollector", System.currentTimeMillis());
            o4.a(g4.c().b()).a(intent);
            return;
        }
        if (i10 != 2) {
            return;
        }
        AnalyticsBridge.getInstance().reportInvitationDeclinedEvent(this.f23207b, a10, c3Var);
        Intent intent2 = new Intent("com.medallia.digital.mobilesdk.LastDeclineTimestampCollectorFilter");
        intent2.putExtra("com.medallia.digital.mobilesdk.LastDeclineTimestampCollector", System.currentTimeMillis());
        o4.a(g4.c().b()).a(intent2);
        b();
        j7.b().a(s1.b.declineInvitation);
    }

    protected h4 a(BannerData bannerData, t5 t5Var, x xVar) {
        h4 a10 = a(bannerData, false, t5Var, xVar);
        this.f23210e = a10;
        return a10;
    }

    protected h4 a(BannerData bannerData, boolean z10, t5 t5Var, x xVar) {
        j4 j4Var = new j4();
        i1.c position = i1.c.getPosition(bannerData.getPosition());
        j4Var.d(bannerData.getBackgroundColor());
        j4Var.h(bannerData.getTextColor());
        j4Var.a(bannerData.getAcceptButtonBackgroundColor());
        j4Var.e(bannerData.getCloseButtonColor());
        j4Var.c(bannerData.getAcceptButtonTextColor());
        if ((this.f23218m || this.f23220o) && t5Var != null && t5Var.b() != null && t5Var.c() != null && t5Var.a() != null) {
            j4Var.d(t5Var.b().a());
            j4Var.h(t5Var.c().c());
            j4Var.a(t5Var.a().a());
            j4Var.e(t5Var.a().b());
            j4Var.c(t5Var.c().a());
        }
        j4Var.a(position);
        j4Var.g(bannerData.getInvitationBody());
        j4Var.i(bannerData.getInvitationTitle());
        j4Var.b(bannerData.getAcceptButtonText());
        j4Var.b(bannerData.isPartial());
        j4Var.c(bannerData.isSticky());
        j4Var.a(bannerData.isButtonsDisplay());
        j4Var.f(bannerData.getFont());
        return h4.a(this.f23211f, this.f23212g, (Activity) g4.c().d().getBaseContext(), j4Var.a(g4.c().d().getBaseContext(), d()), new i1.b().a(bannerData.getInvitationTimeout()).a(position).a(z10).a(), xVar);
    }

    protected void b(String str, MDEngagementType mDEngagementType, long j10, long j11, long j12, boolean z10) {
        this.f23208c = mDEngagementType;
        this.f23207b = str;
        this.f23215j = false;
        int i10 = e.f23239a[mDEngagementType.ordinal()];
        if (i10 == 1) {
            q b10 = p2.f().b(str);
            this.f23214i = b10;
            if (b10 == null) {
                a(j10, (String) null, Reason.inviteDataMissing, AnalyticsBridge.c.failure);
                return;
            } else if (b10.e()) {
                m();
                return;
            } else {
                this.f23206a = this.f23214i.d();
                this.f23220o = this.f23214i.f();
                CollectorsInfrastructure.getInstance().promptDisplayedCollector.a((a6) Boolean.TRUE);
            }
        } else {
            if (i10 != 2) {
                return;
            }
            h2 c10 = p2.f().c(str);
            this.f23216k = c10;
            if (c10 != null) {
                this.f23206a = c10.getInviteData();
                this.f23220o = this.f23216k.isDarkModeEnabled();
            } else {
                a(j10, (String) null, Reason.inviteDataMissing, AnalyticsBridge.c.failure);
            }
        }
        a(j10, j11, j12, z10);
    }

    protected void b(boolean z10) {
        this.f23218m = z10;
    }

    private String a(InviteData inviteData) {
        if (inviteData == null) {
            return null;
        }
        return inviteData.getType() != null ? inviteData.getType().toString() : "";
    }

    private String a(w3.c cVar) {
        AccessibilityManager accessibilityManager;
        String d10;
        x3 localization;
        try {
            accessibilityManager = (AccessibilityManager) g4.c().b().getSystemService("accessibility");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (d10 = d()) == null || (localization = t0.c().a().getLocalization()) == null) {
            return "";
        }
        ResourceContract f10 = localization.f();
        String a10 = w3.d().a(f10 != null ? f10.getLocalUrl() : null, d10, cVar, (w3.a) null);
        return !TextUtils.isEmpty(a10) ? a10 : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, int i11) {
        Button d10 = this.f23209d.d(i10);
        d10.setMaxLines(1);
        d10.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) d10.getLayoutParams();
        layoutParams.gravity = 8388613;
        d10.setLayoutParams(layoutParams);
        d10.setId(i11);
    }

    private void a(long j10, long j11, long j12, boolean z10) {
        String str;
        Reason reason;
        AnalyticsBridge.c cVar;
        Broadcasts.e.a aVar;
        String str2;
        MDEngagementType mDEngagementType;
        MDAppearanceMode mDAppearanceMode;
        MDAppearanceMode mDAppearanceMode2;
        if (this.f23206a == null) {
            str = this.f23207b;
            reason = Reason.inviteDataMissing;
        } else {
            if (g4.c().d() != null) {
                androidx.appcompat.app.c cVar2 = this.f23209d;
                if (cVar2 == null || !cVar2.isShowing()) {
                    if (this.f23206a.getType() == InviteData.a.CUSTOM) {
                        if (!a(this.f23206a.getCustomInterceptData(), j10, j11, j12)) {
                            return;
                        }
                    } else if (this.f23206a.getType() == InviteData.a.ALERT) {
                        if (!a(this.f23206a, j10)) {
                            return;
                        }
                    } else if (this.f23206a.getType() == InviteData.a.LOCAL_NOTIFICATION) {
                        u3.f().i();
                        u3.f().b(this.f23206a.getLocalNotificationData(), f());
                    } else if (!a(this.f23206a.getBannerData(), j10, z10)) {
                        return;
                    }
                    if (this.f23213h) {
                        return;
                    }
                    String a10 = a(this.f23206a);
                    if (a10 != null && !a10.equals("CUSTOM")) {
                        if (this.f23220o) {
                            aVar = Broadcasts.e.a.interceptDisplayed;
                            str2 = this.f23207b;
                            mDEngagementType = this.f23208c;
                            mDAppearanceMode = u7.c().b();
                            mDAppearanceMode2 = u7.c().a();
                        } else {
                            aVar = Broadcasts.e.a.interceptDisplayed;
                            str2 = this.f23207b;
                            mDEngagementType = this.f23208c;
                            mDAppearanceMode = MDAppearanceMode.unknown;
                            mDAppearanceMode2 = MDAppearanceMode.light;
                        }
                        Broadcasts.e.a(aVar, str2, a10, mDEngagementType, null, mDAppearanceMode, mDAppearanceMode2);
                    }
                    InviteData inviteData = this.f23206a;
                    boolean z11 = (inviteData == null || inviteData.getBannerData() == null || !this.f23206a.getBannerData().isButtonsDisplay()) ? false : true;
                    InviteData inviteData2 = this.f23206a;
                    c3.c cVar3 = (inviteData2 == null || inviteData2.getBannerData() == null || !this.f23206a.getBannerData().isSticky()) ? c3.c.No : c3.c.StickyByConfiguration;
                    if (!MDEngagementType.form.equals(this.f23208c) || a10 == null || a10.equals("CUSTOM")) {
                        if (MDEngagementType.appRating.equals(this.f23208c)) {
                            AnalyticsBridge.getInstance().reportPromptDisplayedEvent(this.f23207b, a10, new c3(cVar3, z11), u7.c().b());
                        }
                    } else {
                        AnalyticsBridge.getInstance().reportInvitationDisplayedEvent(this.f23207b, a10, new c3(cVar3, z11), u7.c().b());
                    }
                    str = this.f23207b;
                    cVar = AnalyticsBridge.c.success;
                    reason = null;
                    a(j10, str, reason, cVar);
                }
                a(j10, this.f23207b, Reason.invitationOpened, AnalyticsBridge.c.failure);
                return;
            }
            str = this.f23207b;
            reason = Reason.formInBackground;
        }
        cVar = AnalyticsBridge.c.failure;
        a(j10, str, reason, cVar);
    }

    private void a(long j10, String str, Reason reason, AnalyticsBridge.c cVar) {
        AnalyticsBridge.getInstance().reportInterceptMechanismEvent(j10, System.currentTimeMillis(), str, reason, cVar);
    }

    protected void a(c3.b bVar) {
        try {
            this.f23213h = false;
            this.f23215j = false;
            androidx.appcompat.app.c cVar = this.f23209d;
            if (cVar != null && cVar.isShowing()) {
                this.f23209d.dismiss();
                this.f23209d = null;
                if (bVar != null) {
                    a(new c3((c3.c) null, bVar, false));
                }
            }
            h4 h4Var = this.f23210e;
            if (h4Var != null && h4Var.x()) {
                boolean u10 = this.f23210e.u();
                this.f23210e.b();
                this.f23210e = null;
                if (bVar != null) {
                    a(new c3(h(), bVar, u10));
                }
            }
            this.f23211f = 0L;
            this.f23212g = false;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c3 c3Var) {
        String a10 = a(this.f23206a);
        if (c3Var.a().equals(c3.b.closed.toString())) {
            Broadcasts.e.a(Broadcasts.e.a.interceptClosed, this.f23207b, this.f23222q, this.f23208c, null, u7.c().b(), u7.c().a());
            AnalyticsBridge.getInstance().reportCloseEngagementEvent(this.f23208c.toString(), this.f23222q, this.f23207b);
        } else {
            Broadcasts.e.a(Broadcasts.e.a.interceptDeferred, this.f23207b, a10, this.f23208c, c3Var);
            int i10 = e.f23239a[this.f23208c.ordinal()];
            if (i10 == 1) {
                AnalyticsBridge.getInstance().reportPromptDeferredEvent(this.f23207b, a10, c3Var);
            } else if (i10 == 2) {
                AnalyticsBridge.getInstance().reportInvitationDeferredEvent(this.f23207b, a10, c3Var);
            }
        }
        MDEngagementType mDEngagementType = this.f23208c;
        if (mDEngagementType == null || !mDEngagementType.equals(MDEngagementType.form)) {
            return;
        }
        b();
    }

    protected void a(String str) {
        this.f23219n = str;
    }

    void a(String str, MDEngagementType mDEngagementType, long j10, long j11, long j12) {
        a(str, mDEngagementType, j10, j11, j12, false);
    }

    void a(String str, MDEngagementType mDEngagementType, long j10, long j11, long j12, boolean z10) {
        this.f23213h = true;
        try {
            androidx.appcompat.app.c cVar = this.f23209d;
            if (cVar != null && cVar.isShowing()) {
                this.f23209d.dismiss();
                this.f23209d = null;
            }
            h4 h4Var = this.f23210e;
            if (h4Var != null && h4Var.x()) {
                this.f23211f = this.f23210e.i();
                this.f23212g = this.f23210e.w();
                this.f23210e.b();
                this.f23210e = null;
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        b(str, mDEngagementType, j10, j11, j12, z10);
    }

    protected void a(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        StringBuilder sb2;
        String str2;
        MDEngagementType mDEngagementType = this.f23208c;
        String str3 = mDEngagementType != null ? mDEngagementType.toString() : null;
        String str4 = this.f23217l;
        if (str4 == null || !str4.equals(str)) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.FORM_INVALID_ENGAGEMENT_ID);
            mDFailureCallback.onError(mDExternalError);
            AnalyticsBridge.getInstance().reportCustomInterceptTriggerCallbackEvent(AnalyticsBridge.c.failure, str, str3, Integer.valueOf(mDExternalError.getErrorCode()), mDExternalError.getMessage());
            z3.c(mDExternalError.getMessage() + ", engagementId ID: " + str);
            return;
        }
        AnalyticsBridge.getInstance().reportCustomInterceptTriggerCallbackEvent(AnalyticsBridge.c.success, str, str3, null, null);
        if (mDInterceptActionType != null) {
            int i10 = e.f23240b[mDInterceptActionType.ordinal()];
            if (i10 == 1) {
                c((c3) null);
                AnalyticsBridge.getInstance().reportCustomInterceptAcceptedEvent(str);
                sb2 = new StringBuilder();
                str2 = "Custom Intercept was Accepted engagementId: ";
            } else if (i10 == 2) {
                b((c3) null);
                AnalyticsBridge.getInstance().reportCustomInterceptDeclinedEvent(str);
                sb2 = new StringBuilder();
                str2 = "Custom Intercept was Declined engagementId: ";
            } else if (i10 == 3) {
                c((c3) null);
                AnalyticsBridge.getInstance().reportCustomInterceptSkippedEvent(str);
                sb2 = new StringBuilder();
                str2 = "Custom Intercept was Skipped engagementId: ";
            } else if (i10 == 4) {
                b();
                AnalyticsBridge.getInstance().reportCustomInterceptDeferredEvent(str);
                sb2 = new StringBuilder();
                str2 = "Custom Intercept was Deferred engagementId: ";
            }
            sb2.append(str2);
            sb2.append(str);
            sb2.append(", engagementType: ");
            sb2.append(str3);
            z3.e(sb2.toString());
        } else {
            z3.b("Custom Intercept ActionType is null");
        }
        this.f23217l = null;
    }

    protected void a(boolean z10) {
        this.f23215j = z10;
    }

    protected boolean a() {
        if (!l()) {
            return false;
        }
        a(c3.b.closed);
        this.f23222q = (this.f23206a.getType() == InviteData.a.BANNER ? x2.BANNER : x2.ALERT).toString();
        z3.e(this.f23222q + " Closed successfully");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(long j10) {
        h4 h4Var;
        String str;
        Reason reason;
        if (!j7.b().c()) {
            str = this.f23207b;
            reason = Reason.interceptDisabled;
        } else if (q3.b().e()) {
            str = this.f23207b;
            reason = Reason.formOpened;
        } else {
            androidx.appcompat.app.c cVar = this.f23209d;
            if ((cVar == null || !cVar.isShowing()) && ((h4Var = this.f23210e) == null || !h4Var.x())) {
                m4 f10 = r7.e().f();
                if (f10 == null || !f10.isShowing()) {
                    return true;
                }
                str = this.f23207b;
                reason = Reason.thankYouPromptOpened;
            } else {
                str = this.f23207b;
                reason = Reason.invitationOpened;
            }
        }
        a(j10, str, reason, AnalyticsBridge.c.failure);
        return false;
    }

    private boolean a(BannerData bannerData, long j10, boolean z10) {
        if (bannerData == null || bannerData.getInvitationBody() == null || bannerData.getInvitationTitle() == null) {
            a(j10, this.f23207b, Reason.inviteDataMissing, AnalyticsBridge.c.failure);
            return false;
        }
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new b(j10, bannerData, z10));
            return true;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return false;
        }
    }

    private boolean a(InviteData inviteData, long j10) {
        if (inviteData.getProvideButtonText() == null || inviteData.getDeclineButtonText() == null || inviteData.getLaterButtonText() == null) {
            a(j10, this.f23207b, Reason.inviteDataMissing, AnalyticsBridge.c.failure);
            return false;
        }
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new c(j10, inviteData));
            return true;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return false;
        }
    }

    private boolean a(a1 a1Var, long j10, long j11, long j12) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        this.f23217l = this.f23207b;
        if (!a(j10)) {
            return false;
        }
        if (a1Var != null) {
            String c10 = a1Var.c();
            String b10 = a1Var.b();
            String e10 = a1Var.e();
            str4 = a1Var.a();
            str5 = a1Var.d();
            str2 = b10;
            str3 = e10;
            str = c10;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        Broadcasts.b.a(Broadcasts.b.a.TargetEvaluationSuccess, this.f23207b, j12, j11, this.f23208c, new MDCustomInterceptPayload(str, str2, str3, str4, str5));
        return true;
    }
}
