package com.medallia.digital.mobilesdk;

import W5.C1246k;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertController;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2572n1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f25128r = "https://play.google.com/store/apps/details?id=";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MDEngagementType f25131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.appcompat.app.e f25132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DialogInterfaceOnCancelListenerC2501b2 f25133e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2588q f25137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f25138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private O0 f25139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25140l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25142n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f25145q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InviteData f25129a = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f25134f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25135g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25136h = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25141m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f25143o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f25144p = false;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$a */
    public class a implements OnCompleteListener<M6.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ M6.c f25146a;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$a$a, reason: collision with other inner class name */
        public class C0291a implements OnCompleteListener<Void> {
            public C0291a() {
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(@NonNull Task<Void> task) {
                J1.e("In App review completed successfully");
            }
        }

        public a(M6.c cVar) {
            this.f25146a = cVar;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(@NonNull Task<M6.b> task) {
            W5.K kE;
            if (!task.isSuccessful()) {
                if (task.getException() != null) {
                    J1.c(task.getException().getMessage());
                    return;
                } else {
                    J1.c("In App review Error");
                    return;
                }
            }
            J1.e("In App review task success - calling show method");
            M6.b result = task.getResult();
            try {
                Activity activity = (Activity) S1.c().d().getBaseContext();
                M6.g gVar = (M6.g) this.f25146a;
                gVar.getClass();
                if (result.b()) {
                    kE = W5.m.e(null);
                } else {
                    Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
                    intent.putExtra("confirmation_intent", result.a());
                    intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
                    C1246k c1246k = new C1246k();
                    intent.putExtra("result_receiver", new M6.f(gVar, gVar.f4676b, c1246k));
                    activity.startActivity(intent);
                    kE = c1246k.f8920a;
                }
                J1.e("In App review launch review called");
                CollectorsInfrastructure.getInstance().appRatingLastTriggerTimestampCollector.a(Long.valueOf(System.currentTimeMillis()));
                AnalyticsBridge.getInstance().reportPromptTriggeredEvent(C2572n1.this.f25137i.a());
                Broadcasts.f.a(Broadcasts.f.a.interceptTriggered, C2572n1.this.f25130b);
                kE.addOnCompleteListener(new C0291a());
            } catch (Exception unused) {
                J1.c("In App review task failure - unable to get current Activity");
                C2572n1.this.f25144p = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$b */
    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f25149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BannerData f25150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25151c;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$b$a */
        public class a extends AbstractC2619w {
            public a() {
            }

            @Override // com.medallia.digital.mobilesdk.AbstractC2619w
            public void a() {
            }

            @Override // com.medallia.digital.mobilesdk.AbstractC2619w
            public void a(DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2) {
            }

            @Override // com.medallia.digital.mobilesdk.AbstractC2619w
            public void a(C2566m1 c2566m1) {
                C2572n1.this.b(c2566m1);
                C2572n1.this.f25133e = null;
            }

            @Override // com.medallia.digital.mobilesdk.AbstractC2619w
            public void b(C2566m1 c2566m1) {
                C2572n1.this.a(c2566m1);
                C2572n1.this.f25133e = null;
            }

            @Override // com.medallia.digital.mobilesdk.AbstractC2619w
            public void c(C2566m1 c2566m1) {
                C2572n1.this.c(c2566m1);
                C2572n1.this.f25133e = null;
            }
        }

        public b(long j10, BannerData bannerData, boolean z10) {
            this.f25149a = j10;
            this.f25150b = bannerData;
            this.f25151c = z10;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (!C2572n1.this.a(this.f25149a)) {
                C2572n1.this.b();
                return;
            }
            O2 o2A = R3.c().a(this.f25150b.getThemeName());
            C2572n1 c2572n1 = C2572n1.this;
            c2572n1.f25133e = c2572n1.a(this.f25150b, this.f25151c, o2A, new a());
            if (!C2572n1.this.a(this.f25149a)) {
                C2572n1.this.b();
                C2572n1.this.f25133e = null;
            } else if (C2572n1.this.a(this.f25149a)) {
                C2572n1.this.f25133e.B();
            } else {
                C2572n1.this.a((C2566m1.b) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$c */
    public class c extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f25154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InviteData f25155b;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$c$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                C2572n1.this.c(new C2566m1(null, false));
                androidx.appcompat.app.e eVar = C2572n1.this.f25132d;
                if (eVar == null || !eVar.isShowing()) {
                    return;
                }
                C2572n1.this.f25132d.dismiss();
                C2572n1.this.f25132d = null;
            }
        }

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$c$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                C2572n1.this.b(new C2566m1((C2566m1.c) null, C2566m1.a.buttonClicked, false));
                androidx.appcompat.app.e eVar = C2572n1.this.f25132d;
                if (eVar == null || !eVar.isShowing()) {
                    return;
                }
                C2572n1.this.f25132d.dismiss();
                C2572n1.this.f25132d = null;
            }
        }

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$c$c, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0292c implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC0292c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                C2572n1.this.a(new C2566m1((C2566m1.c) null, C2566m1.b.maybeLater, false));
                androidx.appcompat.app.e eVar = C2572n1.this.f25132d;
                if (eVar == null || !eVar.isShowing()) {
                    return;
                }
                C2572n1.this.f25132d.dismiss();
                C2572n1.this.f25132d = null;
            }
        }

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$c$d */
        public class d implements DialogInterface.OnCancelListener {
            public d() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                C2572n1.this.a(new C2566m1((C2566m1.c) null, C2566m1.b.androidBackButton, false));
                androidx.appcompat.app.e eVar = C2572n1.this.f25132d;
                if (eVar != null) {
                    eVar.dismiss();
                    C2572n1.this.f25132d = null;
                }
            }
        }

        public c(long j10, InviteData inviteData) {
            this.f25154a = j10;
            this.f25155b = inviteData;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (!C2572n1.this.a(this.f25154a)) {
                C2572n1.this.b();
                return;
            }
            C2572n1 c2572n1 = C2572n1.this;
            InviteData inviteData = this.f25155b;
            MDAppearanceMode mDAppearanceMode = MDAppearanceMode.unknown;
            O0 o10 = c2572n1.f25139k;
            c2572n1.f25132d = c2572n1.b(inviteData, mDAppearanceMode, (o10 != null && o10.isRtl()) || this.f25155b.isRtl(), new a(), new b(), new DialogInterfaceOnClickListenerC0292c(), new d());
            if (!C2572n1.this.a(this.f25154a)) {
                C2572n1.this.b();
                C2572n1.this.f25132d = null;
                return;
            }
            androidx.appcompat.app.e eVar = C2572n1.this.f25132d;
            if (eVar != null) {
                eVar.show();
            }
            C2572n1.this.a(-1, R.id.invitation_positive);
            C2572n1.this.a(-2, R.id.invitation_negative);
            C2572n1.this.a(-3, R.id.invitation_neutral);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$d */
    public class d extends RunnableC2573n2 {
        public d() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            s4.b().a(MedalliaWebView.f.invitationProducer);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n1$e */
    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f25163b;

        static {
            int[] iArr = new int[MDInterceptActionType.values().length];
            f25163b = iArr;
            try {
                iArr[MDInterceptActionType.accepted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25163b[MDInterceptActionType.declined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25163b[MDInterceptActionType.skipped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25163b[MDInterceptActionType.deferred.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[MDEngagementType.values().length];
            f25162a = iArr2;
            try {
                iArr2[MDEngagementType.appRating.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25162a[MDEngagementType.form.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private String a(G1.c cVar) {
        String strD;
        H1 localization;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) S1.c().b().getSystemService("accessibility");
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (strD = d()) == null || (localization = V.c().a().getLocalization()) == null) {
                return "";
            }
            ResourceContract resourceContractF = localization.f();
            String strA = G1.e().a(resourceContractF != null ? resourceContractF.getLocalUrl() : null, strD, cVar, (G1.a) null);
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        return "";
    }

    private String a(InviteData inviteData) {
        if (inviteData == null) {
            return null;
        }
        return inviteData.getType() != null ? inviteData.getType().toString() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, int i11) {
        Button button;
        AlertController alertController = this.f25132d.f11015f;
        if (i10 == -3) {
            button = alertController.f10956w;
        } else if (i10 == -2) {
            button = alertController.f10952s;
        } else if (i10 != -1) {
            alertController.getClass();
            button = null;
        } else {
            button = alertController.f10948o;
        }
        button.setMaxLines(1);
        button.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 8388613;
        button.setLayoutParams(layoutParams);
        button.setId(i11);
    }

    private void a(long j10, long j11, long j12, boolean z10) {
        if (this.f25129a == null) {
            a(j10, this.f25130b, Reason.inviteDataMissing, AnalyticsBridge.b.failure);
            return;
        }
        if (S1.c().d() == null) {
            a(j10, this.f25130b, Reason.formInBackground, AnalyticsBridge.b.failure);
            return;
        }
        androidx.appcompat.app.e eVar = this.f25132d;
        if (eVar != null && eVar.isShowing()) {
            a(j10, this.f25130b, Reason.invitationOpened, AnalyticsBridge.b.failure);
            return;
        }
        if (this.f25129a.getType() == InviteData.a.CUSTOM) {
            if (!a(this.f25129a.getCustomInterceptData(), j10, j11, j12)) {
                return;
            }
        } else if (this.f25129a.getType() == InviteData.a.ALERT) {
            if (!a(this.f25129a, j10)) {
                return;
            }
        } else if (this.f25129a.getType() == InviteData.a.LOCAL_NOTIFICATION) {
            E1.f().i();
            E1.f().b(this.f25129a.getLocalNotificationData(), f());
        } else if (this.f25129a.getType() == InviteData.a.SKIP_INVITE) {
            if (a(j10)) {
                c((C2566m1) null);
                return;
            }
            return;
        } else if (!a(this.f25129a.getBannerData(), j10, z10)) {
            return;
        }
        if (this.f25136h) {
            return;
        }
        String strA = a(this.f25129a);
        if (strA != null && !strA.equals("CUSTOM")) {
            if (this.f25143o) {
                Broadcasts.f.a(Broadcasts.f.a.interceptDisplayed, this.f25130b, strA, this.f25131c, null, R3.c().b(), R3.c().a());
            } else {
                Broadcasts.f.a(Broadcasts.f.a.interceptDisplayed, this.f25130b, strA, this.f25131c, null, MDAppearanceMode.unknown, MDAppearanceMode.light);
            }
        }
        InviteData inviteData = this.f25129a;
        boolean z11 = (inviteData == null || inviteData.getBannerData() == null || !this.f25129a.getBannerData().isButtonsDisplay()) ? false : true;
        InviteData inviteData2 = this.f25129a;
        C2566m1.c cVar = (inviteData2 == null || inviteData2.getBannerData() == null || !this.f25129a.getBannerData().isSticky()) ? C2566m1.c.No : C2566m1.c.StickyByConfiguration;
        if (MDEngagementType.form.equals(this.f25131c) && strA != null && !strA.equals("CUSTOM")) {
            AnalyticsBridge.getInstance().reportInvitationDisplayedEvent(this.f25130b, strA, new C2566m1(cVar, z11), R3.c().b());
            Broadcasts.i.a(Broadcasts.i.a.invitationDisplayed);
        } else if (MDEngagementType.appRating.equals(this.f25131c)) {
            AnalyticsBridge.getInstance().reportPromptDisplayedEvent(this.f25130b, strA, new C2566m1(cVar, z11), R3.c().b());
            Broadcasts.i.a(Broadcasts.i.a.promptDisplayed);
        }
        a(j10, this.f25130b, (Reason) null, AnalyticsBridge.b.success);
    }

    private void a(long j10, String str, Reason reason, AnalyticsBridge.b bVar) {
        AnalyticsBridge.getInstance().reportInterceptMechanismEvent(j10, System.currentTimeMillis(), str, reason, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C2566m1 c2566m1) {
        String strA = a(this.f25129a);
        if (c2566m1.a().equals(C2566m1.b.closed.toString())) {
            Broadcasts.f.a(Broadcasts.f.a.interceptClosed, this.f25130b, this.f25145q, this.f25131c, null, R3.c().b(), R3.c().a());
            AnalyticsBridge.getInstance().reportCloseEngagementEvent(this.f25131c.toString(), this.f25145q, this.f25130b);
        } else {
            Broadcasts.f.a(Broadcasts.f.a.interceptDeferred, this.f25130b, strA, this.f25131c, c2566m1);
            int i10 = e.f25162a[this.f25131c.ordinal()];
            if (i10 == 1) {
                AnalyticsBridge.getInstance().reportPromptDeferredEvent(this.f25130b, strA, c2566m1);
            } else if (i10 == 2) {
                AnalyticsBridge.getInstance().reportInvitationDeferredEvent(this.f25130b, strA, c2566m1);
            }
        }
        MDEngagementType mDEngagementType = this.f25131c;
        if (mDEngagementType == null || !mDEngagementType.equals(MDEngagementType.form)) {
            return;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(long j10) {
        if (!H3.b().c()) {
            a(j10, this.f25130b, Reason.interceptDisabled, AnalyticsBridge.b.failure);
            return false;
        }
        if (A1.b().e()) {
            a(j10, this.f25130b, Reason.formOpened, AnalyticsBridge.b.failure);
            return false;
        }
        androidx.appcompat.app.e eVar = this.f25132d;
        if (eVar != null && eVar.isShowing()) {
            a(j10, this.f25130b, Reason.invitationOpened, AnalyticsBridge.b.failure);
            return false;
        }
        DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25133e;
        if (dialogInterfaceOnCancelListenerC2501b2 != null && dialogInterfaceOnCancelListenerC2501b2.x()) {
            a(j10, this.f25130b, Reason.invitationOpened, AnalyticsBridge.b.failure);
            return false;
        }
        DialogC2531g2 dialogC2531g2H = O3.e().h();
        if (dialogC2531g2H == null || !dialogC2531g2H.isShowing()) {
            return true;
        }
        a(j10, this.f25130b, Reason.thankYouPromptOpened, AnalyticsBridge.b.failure);
        return false;
    }

    private boolean a(BannerData bannerData, long j10, boolean z10) {
        if (bannerData == null || bannerData.getInvitationBody() == null || bannerData.getInvitationTitle() == null) {
            a(j10, this.f25130b, Reason.inviteDataMissing, AnalyticsBridge.b.failure);
            return false;
        }
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new b(j10, bannerData, z10));
            return true;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return false;
        }
    }

    private boolean a(InviteData inviteData, long j10) {
        if (inviteData.getProvideButtonText() == null || inviteData.getDeclineButtonText() == null || inviteData.getLaterButtonText() == null) {
            a(j10, this.f25130b, Reason.inviteDataMissing, AnalyticsBridge.b.failure);
            return false;
        }
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new c(j10, inviteData));
            return true;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return false;
        }
    }

    private boolean a(C2511d0 c2511d0, long j10, long j11, long j12) {
        String str;
        String str2;
        String str3;
        String strA;
        String strD;
        this.f25140l = this.f25130b;
        if (!a(j10)) {
            return false;
        }
        if (c2511d0 != null) {
            String strC = c2511d0.c();
            String strB = c2511d0.b();
            String strE = c2511d0.e();
            strA = c2511d0.a();
            strD = c2511d0.d();
            str2 = strB;
            str3 = strE;
            str = strC;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            strA = null;
            strD = null;
        }
        Broadcasts.c.a(Broadcasts.c.a.TargetEvaluationSuccess, this.f25130b, j12, j11, this.f25131c, new MDCustomInterceptPayload(str, str2, str3, strA, strD));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.appcompat.app.e b(InviteData inviteData, MDAppearanceMode mDAppearanceMode, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener) {
        String invitationTitle;
        String invitationBody;
        String provideButtonText = inviteData.getProvideButtonText();
        String declineButtonText = inviteData.getDeclineButtonText();
        String laterButtonText = inviteData.getLaterButtonText();
        if (inviteData.getType() == InviteData.a.ALERT) {
            invitationTitle = inviteData.getInvitationHeadline();
            invitationBody = inviteData.getInvitationText();
        } else if (inviteData.getBannerData().getInvitationTitle() != null || inviteData.getBannerData().getInvitationBody() != null) {
            invitationTitle = inviteData.getBannerData().getInvitationTitle();
            invitationBody = inviteData.getBannerData().getInvitationBody();
        } else if (MDEngagementType.form.equals(this.f25131c)) {
            invitationTitle = S1.c().b().getString(R.string.alert_app_rating_default_title);
            invitationBody = S1.c().b().getString(R.string.alert_app_rating_default_message);
        } else {
            invitationTitle = S1.c().b().getString(R.string.alert_form_default_title);
            invitationBody = S1.c().b().getString(R.string.alert_form_default_message);
        }
        androidx.appcompat.app.e eVarCreate = R3.c().a(this.f25143o, provideButtonText, declineButtonText, laterButtonText, invitationTitle, invitationBody, onClickListener, onClickListener2, onClickListener3, onCancelListener, this.f25141m, mDAppearanceMode).create();
        if (z10) {
            try {
                Window window = eVarCreate.getWindow();
                if (window != null) {
                    window.getDecorView().setLayoutDirection(1);
                    window.getDecorView().setTextDirection(4);
                    J1.e("Dialog direction set to RTL");
                    return eVarCreate;
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        } else {
            try {
                Window window2 = eVarCreate.getWindow();
                if (window2 != null) {
                    window2.getDecorView().setLayoutDirection(0);
                    window2.getDecorView().setTextDirection(3);
                    J1.e("Dialog direction set to LTR");
                    return eVarCreate;
                }
            } catch (Exception e11) {
                J1.c(e11.getMessage());
            }
        }
        return eVarCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        d dVar = new d();
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(dVar);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            try {
                S3.b().c().execute(dVar);
            } catch (Exception unused) {
                J1.c(e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(C2566m1 c2566m1) {
        String strA = a(this.f25129a);
        if (strA != null && !strA.equals("CUSTOM")) {
            Broadcasts.f.a(Broadcasts.f.a.interceptDeclined, this.f25130b, strA, this.f25131c, c2566m1);
        }
        int i10 = e.f25162a[this.f25131c.ordinal()];
        if (i10 == 1) {
            AnalyticsBridge.getInstance().reportPromptDeclinedEvent(this.f25130b, strA, c2566m1);
            Intent intent = new Intent("com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollectorFilter");
            intent.putExtra("com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollector", System.currentTimeMillis());
            C2543i2.a(S1.c().b()).a(intent);
            return;
        }
        if (i10 != 2) {
            return;
        }
        AnalyticsBridge.getInstance().reportInvitationDeclinedEvent(this.f25130b, strA, c2566m1);
        Intent intent2 = new Intent("com.medallia.digital.mobilesdk.LastDeclineTimestampCollectorFilter");
        intent2.putExtra("com.medallia.digital.mobilesdk.LastDeclineTimestampCollector", System.currentTimeMillis());
        C2543i2.a(S1.c().b()).a(intent2);
        b();
        H3.b().a(C2630y0.b.declineInvitation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(C2566m1 c2566m1) {
        String strA = a(this.f25129a);
        if (strA != null && !InviteData.a.CUSTOM.toString().equals(strA) && !InviteData.a.SKIP_INVITE.toString().equals(strA)) {
            Broadcasts.f.a(Broadcasts.f.a.interceptAccepted, this.f25130b, strA, this.f25131c, c2566m1);
        }
        int i10 = e.f25162a[this.f25131c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            if (this.f25139k.getFormViewType().equals(FormViewType.custom)) {
                AnalyticsBridge.getInstance().reportCustomFormTriggeredEvent(this.f25139k.getFormId());
                Broadcasts.b.a(Broadcasts.b.a.customFormTrigger, this.f25139k.getFormId(), FormTriggerType.mobileInvitation);
                return;
            }
            if (InviteData.a.SKIP_INVITE.toString().equals(strA)) {
                AnalyticsBridge.getInstance().reportInvitationSkippedEvent(this.f25130b, strA);
            } else if (strA != null && !InviteData.a.CUSTOM.toString().equals(strA)) {
                AnalyticsBridge.getInstance().reportInvitationAcceptedEvent(this.f25130b, strA, c2566m1);
            }
            Intent intentF = f();
            if (intentF != null) {
                S1.c().b().startActivity(intentF);
                return;
            }
            return;
        }
        if (strA != null && !InviteData.a.CUSTOM.toString().equals(strA)) {
            AnalyticsBridge.getInstance().reportPromptAcceptedEvent(this.f25130b, strA, c2566m1);
            Broadcasts.i.a(Broadcasts.i.a.promptAccepted);
        }
        Intent intent = new Intent("com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollectorFilter");
        intent.putExtra("com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollector", System.currentTimeMillis());
        C2543i2.a(S1.c().b()).a(intent);
        Context contextB = S1.c().b();
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setFlags(268435456);
        String str = f25128r + contextB.getPackageName();
        C2588q c2588q = this.f25137i;
        if (c2588q != null && c2588q.c() != null) {
            str = f25128r + this.f25137i.c();
        }
        intent2.setData(Uri.parse(str));
        contextB.startActivity(intent2);
    }

    private String d() {
        MDEngagementType mDEngagementType = this.f25131c;
        if (mDEngagementType == MDEngagementType.form) {
            O0 o10 = this.f25139k;
            if (o10 == null) {
                return null;
            }
            return o10.getFormLanguage();
        }
        if (mDEngagementType != MDEngagementType.appRating) {
            if (this.f25141m) {
                return this.f25142n;
            }
            return null;
        }
        C2588q c2588q = this.f25137i;
        if (c2588q == null) {
            return null;
        }
        return c2588q.b();
    }

    private Intent f() {
        boolean zIsVulnEnabled;
        boolean zIsRemoveTaskContainingFormActivityOnly;
        ConfigurationContract configurationContractA = V.c().a();
        boolean z10 = false;
        if (configurationContractA == null || configurationContractA.getSdkConfiguration() == null || configurationContractA.getSdkConfiguration().getFormConfigurations() == null) {
            zIsVulnEnabled = true;
            zIsRemoveTaskContainingFormActivityOnly = false;
        } else {
            zIsVulnEnabled = configurationContractA.getSdkConfiguration().getFormConfigurations().isVulnEnabled();
            boolean zIsInheritOrientation = configurationContractA.getSdkConfiguration().getFormConfigurations().isInheritOrientation();
            zIsRemoveTaskContainingFormActivityOnly = configurationContractA.getSdkConfiguration().getMedalliaDigitalBrain() != null ? configurationContractA.getSdkConfiguration().getMedalliaDigitalBrain().isRemoveTaskContainingFormActivityOnly() : false;
            z10 = zIsInheritOrientation;
        }
        O0 o0C = X0.e().c(this.f25130b);
        Intent intent = new Intent(S1.c().b(), (Class<?>) ((o0C == null || o0C.getFormViewType() != FormViewType.modal) ? MedalliaFullFormActivity.class : MedalliaModalFormActivity.class));
        intent.putExtra("com.medallia.digital.mobilesdk.form_id", this.f25130b);
        intent.putExtra("com.medallia.digital.mobilesdk.vuln_enabled", zIsVulnEnabled);
        intent.putExtra("com.medallia.digital.mobilesdk.inherit_orientation", z10);
        intent.putExtra("com.medallia.digital.mobilesdk.remove_task", zIsRemoveTaskContainingFormActivityOnly);
        InviteData inviteData = this.f25129a;
        if (inviteData != null && inviteData.getType() != null) {
            intent.putExtra("com.medallia.digital.mobilesdk.extra_invite_type", this.f25129a.getType().name());
        }
        intent.addFlags(268435456);
        return intent;
    }

    private C2566m1.c h() {
        DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25133e;
        if (dialogInterfaceOnCancelListenerC2501b2 == null) {
            return null;
        }
        return dialogInterfaceOnCancelListenerC2501b2.p();
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) S1.c().a().getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    private void m() {
        try {
            this.f25144p = true;
            Context contextB = S1.c().b();
            Context applicationContext = contextB.getApplicationContext();
            if (applicationContext != null) {
                contextB = applicationContext;
            }
            M6.g gVar = new M6.g(new M6.l(contextB));
            W5.K kA = gVar.a();
            J1.e("In App review calling API");
            kA.addOnCompleteListener(new a(gVar));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        this.f25144p = false;
    }

    public androidx.appcompat.app.e a(InviteData inviteData, MDAppearanceMode mDAppearanceMode, boolean z10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener) {
        androidx.appcompat.app.e eVarB = b(inviteData, mDAppearanceMode, z10, onClickListener, onClickListener2, onClickListener3, onCancelListener);
        this.f25132d = eVarB;
        return eVarB;
    }

    public DialogInterfaceOnCancelListenerC2501b2 a(BannerData bannerData, O2 o10, AbstractC2619w abstractC2619w) {
        DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2A = a(bannerData, false, o10, abstractC2619w);
        this.f25133e = dialogInterfaceOnCancelListenerC2501b2A;
        return dialogInterfaceOnCancelListenerC2501b2A;
    }

    public DialogInterfaceOnCancelListenerC2501b2 a(BannerData bannerData, boolean z10, O2 o10, AbstractC2619w abstractC2619w) {
        C2513d2 c2513d2 = new C2513d2();
        C2571n0.b position = C2571n0.b.getPosition(bannerData.getPosition());
        c2513d2.d(bannerData.getBackgroundColor());
        c2513d2.h(bannerData.getTextColor());
        c2513d2.a(bannerData.getAcceptButtonBackgroundColor());
        c2513d2.e(bannerData.getCloseButtonColor());
        c2513d2.c(bannerData.getAcceptButtonTextColor());
        if ((this.f25141m || this.f25143o) && o10 != null && o10.b() != null && o10.c() != null && o10.a() != null) {
            c2513d2.d(o10.b().a());
            c2513d2.h(o10.c().c());
            c2513d2.a(o10.a().a());
            c2513d2.e(o10.a().b());
            c2513d2.c(o10.c().a());
        }
        c2513d2.a(position);
        c2513d2.g(bannerData.getInvitationBody());
        c2513d2.i(bannerData.getInvitationTitle());
        c2513d2.b(bannerData.getAcceptButtonText());
        c2513d2.b(bannerData.isPartial());
        c2513d2.c(bannerData.isSticky());
        c2513d2.a(bannerData.isButtonsDisplay());
        c2513d2.f(bannerData.getFont());
        return DialogInterfaceOnCancelListenerC2501b2.a(this.f25134f, this.f25135g, (Activity) S1.c().d().getBaseContext(), c2513d2.a(S1.c().d().getBaseContext(), d()), new C2571n0.a().a(bannerData.getInvitationTimeout()).a(position).a(z10).a(), abstractC2619w);
    }

    public void a(C2566m1.b bVar) {
        try {
            this.f25136h = false;
            this.f25138j = false;
            androidx.appcompat.app.e eVar = this.f25132d;
            if (eVar != null && eVar.isShowing()) {
                this.f25132d.dismiss();
                this.f25132d = null;
                if (bVar != null) {
                    a(new C2566m1((C2566m1.c) null, bVar, false));
                }
            }
            DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25133e;
            if (dialogInterfaceOnCancelListenerC2501b2 != null && dialogInterfaceOnCancelListenerC2501b2.x()) {
                boolean zU = this.f25133e.u();
                this.f25133e.b();
                this.f25133e = null;
                if (bVar != null) {
                    a(new C2566m1(h(), bVar, zU));
                }
            }
            this.f25134f = 0L;
            this.f25135g = false;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void a(String str) {
        this.f25142n = str;
    }

    public void a(String str, MDEngagementType mDEngagementType, long j10, long j11, long j12) {
        a(str, mDEngagementType, j10, j11, j12, false);
    }

    public void a(String str, MDEngagementType mDEngagementType, long j10, long j11, long j12, boolean z10) {
        this.f25136h = true;
        try {
            androidx.appcompat.app.e eVar = this.f25132d;
            if (eVar != null && eVar.isShowing()) {
                this.f25132d.dismiss();
                this.f25132d = null;
            }
            DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25133e;
            if (dialogInterfaceOnCancelListenerC2501b2 != null && dialogInterfaceOnCancelListenerC2501b2.x()) {
                this.f25134f = this.f25133e.i();
                this.f25135g = this.f25133e.w();
                this.f25133e.b();
                this.f25133e = null;
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        b(str, mDEngagementType, j10, j11, j12, z10);
    }

    public void a(String str, MDInterceptActionType mDInterceptActionType, MDFailureCallback mDFailureCallback) {
        MDEngagementType mDEngagementType = this.f25131c;
        String string = mDEngagementType != null ? mDEngagementType.toString() : null;
        String str2 = this.f25140l;
        if (str2 == null || !str2.equals(str)) {
            MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.FORM_INVALID_ENGAGEMENT_ID);
            mDFailureCallback.onError(mDExternalError);
            AnalyticsBridge.getInstance().reportCustomInterceptTriggerCallbackEvent(AnalyticsBridge.b.failure, str, string, Integer.valueOf(mDExternalError.getErrorCode()), mDExternalError.getMessage());
            J1.c(mDExternalError.getMessage() + ", engagementId ID: " + str);
            return;
        }
        AnalyticsBridge.getInstance().reportCustomInterceptTriggerCallbackEvent(AnalyticsBridge.b.success, str, string, null, null);
        if (mDInterceptActionType != null) {
            int i10 = e.f25163b[mDInterceptActionType.ordinal()];
            if (i10 == 1) {
                c((C2566m1) null);
                AnalyticsBridge.getInstance().reportCustomInterceptAcceptedEvent(str);
                J1.e(androidx.camera.camera2.pipe.internal.j.m("Custom Intercept was Accepted engagementId: ", str, ", engagementType: ", string));
            } else if (i10 == 2) {
                b((C2566m1) null);
                AnalyticsBridge.getInstance().reportCustomInterceptDeclinedEvent(str);
                J1.e(androidx.camera.camera2.pipe.internal.j.m("Custom Intercept was Declined engagementId: ", str, ", engagementType: ", string));
            } else if (i10 == 3) {
                c((C2566m1) null);
                AnalyticsBridge.getInstance().reportCustomInterceptSkippedEvent(str);
                J1.e(androidx.camera.camera2.pipe.internal.j.m("Custom Intercept was Skipped engagementId: ", str, ", engagementType: ", string));
            } else if (i10 == 4) {
                b();
                AnalyticsBridge.getInstance().reportCustomInterceptDeferredEvent(str);
                J1.e(androidx.camera.camera2.pipe.internal.j.m("Custom Intercept was Deferred engagementId: ", str, ", engagementType: ", string));
            }
        } else {
            J1.b("Custom Intercept ActionType is null");
        }
        this.f25140l = null;
    }

    public void a(boolean z10) {
        this.f25138j = z10;
    }

    public boolean a() {
        if (!l()) {
            return false;
        }
        a(C2566m1.b.closed);
        this.f25145q = (this.f25129a.getType() == InviteData.a.BANNER ? EnumC2536h1.BANNER : EnumC2536h1.ALERT).toString();
        J1.e(p246p8.a.h(this.f25145q, " Closed successfully", new StringBuilder()));
        return true;
    }

    public void b(String str, MDEngagementType mDEngagementType, long j10, long j11, long j12, boolean z10) {
        this.f25131c = mDEngagementType;
        this.f25130b = str;
        this.f25138j = false;
        int i10 = e.f25162a[mDEngagementType.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            O0 o0C = X0.e().c(str);
            this.f25139k = o0C;
            if (o0C != null) {
                this.f25129a = o0C.getInviteData();
                this.f25143o = this.f25139k.isDarkModeEnabled();
            } else {
                a(j10, (String) null, Reason.inviteDataMissing, AnalyticsBridge.b.failure);
            }
            a(j10, j11, j12, z10);
            return;
        }
        C2588q c2588qB = X0.e().b(str);
        this.f25137i = c2588qB;
        if (c2588qB == null) {
            a(j10, (String) null, Reason.inviteDataMissing, AnalyticsBridge.b.failure);
            return;
        }
        if (c2588qB.e()) {
            m();
            return;
        }
        this.f25129a = this.f25137i.d();
        this.f25143o = this.f25137i.f();
        CollectorsInfrastructure.getInstance().promptDisplayedCollector.a(Boolean.TRUE);
        a(j10, j11, j12, z10);
    }

    public void b(boolean z10) {
        this.f25141m = z10;
    }

    public void c() {
        this.f25138j = true;
        try {
            androidx.appcompat.app.e eVar = this.f25132d;
            if (eVar != null && eVar.isShowing()) {
                this.f25132d.dismiss();
                this.f25132d = null;
            }
            DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25133e;
            if (dialogInterfaceOnCancelListenerC2501b2 == null || !dialogInterfaceOnCancelListenerC2501b2.x()) {
                return;
            }
            this.f25134f = this.f25133e.i();
            this.f25135g = this.f25133e.w();
            this.f25133e.b();
            this.f25133e = null;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public MDEngagementType e() {
        return this.f25131c;
    }

    public String g() {
        return this.f25130b;
    }

    public boolean j() {
        return this.f25144p;
    }

    public boolean k() {
        InviteData inviteData = this.f25129a;
        return (inviteData == null || inviteData.getType() == null || this.f25129a.getType() != InviteData.a.BANNER) ? false : true;
    }

    public boolean l() {
        androidx.appcompat.app.e eVar = this.f25132d;
        if (eVar != null && eVar.isShowing()) {
            return true;
        }
        DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25133e;
        return (dialogInterfaceOnCancelListenerC2501b2 != null && dialogInterfaceOnCancelListenerC2501b2.x()) || this.f25138j;
    }
}
