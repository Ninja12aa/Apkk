package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class N1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDFormListener f24051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24052b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long j10;
            Broadcasts.e.a aVar;
            FormTriggerType formTriggerType;
            long j11;
            if (intent == null || !"com.medallia.digital.mobilesdk.form_action".equals(intent.getAction())) {
                return;
            }
            try {
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_timestamp", 0L);
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_id");
                FormViewType formViewType = (FormViewType) r4.a(intent, "com.medallia.digital.mobilesdk.extra_form_view_type", FormViewType.class);
                if (formViewType == null) {
                    formViewType = FormViewType.none;
                }
                FormViewType formViewType2 = formViewType;
                FormTriggerType formTriggerType2 = (FormTriggerType) r4.a(intent, "com.medallia.digital.mobilesdk.extra_form_trigger_type", FormTriggerType.class);
                long longExtra2 = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_form_time_to_display", 0L);
                Broadcasts.e.a aVar2 = (Broadcasts.e.a) r4.a(intent, "com.medallia.digital.mobilesdk.extra_option", Broadcasts.e.a.class);
                String stringExtra2 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_url");
                String stringExtra3 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_locale_set");
                String stringExtra4 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_locale_display");
                boolean booleanExtra = intent.getBooleanExtra("com.medallia.digital.mobilesdk.extra_thank_you_prompt_button_display", false);
                boolean booleanExtra2 = intent.getBooleanExtra("com.medallia.digital.mobilesdk.extra_thank_you_prompt_image_display", false);
                MDAppearanceMode mDAppearanceMode = (MDAppearanceMode) r4.a(intent, "com.medallia.digital.mobilesdk.extra_form_header_appearance_set", MDAppearanceMode.class);
                MDAppearanceMode mDAppearanceMode2 = (MDAppearanceMode) r4.a(intent, "com.medallia.digital.mobilesdk.extra_form_header_appearance_display", MDAppearanceMode.class);
                MDFormListener mDFormListener = N1.this.f24051a;
                if (mDFormListener == null) {
                    j10 = longExtra2;
                    aVar = aVar2;
                    formTriggerType = formTriggerType2;
                    j11 = longExtra;
                } else {
                    if (aVar2 == Broadcasts.e.a.codeFormReady) {
                        mDFormListener.onCodeFormReady(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    } else if (aVar2 == Broadcasts.e.a.formSubmitted) {
                        mDFormListener.onFormSubmitted(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    } else if (aVar2 == Broadcasts.e.a.formDismissed) {
                        mDFormListener.onFormDismissed(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    } else if (aVar2 == Broadcasts.e.a.formClosed) {
                        mDFormListener.onFormClosed(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    } else if (aVar2 == Broadcasts.e.a.formDisplayed) {
                        j11 = longExtra;
                        formTriggerType = formTriggerType2;
                        j10 = longExtra2;
                        aVar = aVar2;
                        mDFormListener.onFormDisplayed(new MDFormListenerData(longExtra, stringExtra, formTriggerType2, stringExtra3, stringExtra4, mDAppearanceMode, mDAppearanceMode2));
                    } else {
                        j10 = longExtra2;
                        aVar = aVar2;
                        formTriggerType = formTriggerType2;
                        j11 = longExtra;
                        if (aVar == Broadcasts.e.a.formBlockedUrl) {
                            mDFormListener.onFormLinkSelected(new MDFormListenerData(j11, stringExtra, formTriggerType, stringExtra2, true));
                        } else if (aVar == Broadcasts.e.a.formLinkSelected) {
                            mDFormListener.onFormLinkSelected(new MDFormListenerData(j11, stringExtra, formTriggerType, stringExtra2, false));
                        } else if (aVar == Broadcasts.e.a.formThankYouPrompt) {
                            mDFormListener.onFormThankYouPrompt(new MDFormListenerData(j11, stringExtra, formTriggerType, mDAppearanceMode, mDAppearanceMode2));
                        }
                    }
                    j10 = longExtra2;
                    aVar = aVar2;
                    formTriggerType = formTriggerType2;
                    j11 = longExtra;
                }
                N1.this.a(aVar, stringExtra, formTriggerType, formViewType2, j11, j10, stringExtra3, stringExtra4, booleanExtra, booleanExtra2, mDAppearanceMode);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Broadcasts.e.a f24054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FormTriggerType f24056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FormViewType f24057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f24058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f24059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f24060g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f24061h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ MDAppearanceMode f24062i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f24063j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f24064k;

        public b(Broadcasts.e.a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, long j11, String str2, String str3, MDAppearanceMode mDAppearanceMode, boolean z10, boolean z11) {
            this.f24054a = aVar;
            this.f24055b = str;
            this.f24056c = formTriggerType;
            this.f24057d = formViewType;
            this.f24058e = j10;
            this.f24059f = j11;
            this.f24060g = str2;
            this.f24061h = str3;
            this.f24062i = mDAppearanceMode;
            this.f24063j = z10;
            this.f24064k = z11;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            Broadcasts.e.a aVar = this.f24054a;
            if (aVar == Broadcasts.e.a.codeFormReady) {
                AnalyticsBridge.getInstance().reportCodeFormReadyEvent(this.f24055b, this.f24056c, this.f24057d);
            } else if (aVar == Broadcasts.e.a.formSubmitted) {
                AnalyticsBridge.getInstance().reportFormSubmittedEvent(this.f24055b, this.f24056c, this.f24058e, this.f24057d);
            } else if (aVar == Broadcasts.e.a.formDismissed) {
                AnalyticsBridge.getInstance().reportFormDismissedEvent(this.f24055b, this.f24056c, this.f24057d);
            } else if (aVar == Broadcasts.e.a.formClosed) {
                AnalyticsBridge.getInstance().reportFormClosedEvent(this.f24055b, this.f24056c, this.f24057d);
            } else if (aVar == Broadcasts.e.a.formDisplayed) {
                AnalyticsBridge.getInstance().reportFormDisplayedEvent(this.f24055b, this.f24056c, this.f24057d, this.f24059f, this.f24060g, this.f24061h, this.f24062i);
                Broadcasts.i.a(Broadcasts.i.a.formDisplayed);
            } else if (aVar == Broadcasts.e.a.formThankYouPrompt) {
                AnalyticsBridge.getInstance().reportFormThankYouPromptEvent(this.f24055b, this.f24056c, this.f24057d, this.f24063j, this.f24064k, this.f24062i);
            }
            if (N1.this.f24051a != null) {
                AnalyticsBridge.getInstance().reportSetFormCallbackEvent(this.f24054a.name(), this.f24055b, this.f24056c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Broadcasts.e.a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, long j11, String str2, String str3, boolean z10, boolean z11, MDAppearanceMode mDAppearanceMode) {
        S3.b().a().execute(new b(aVar, str, formTriggerType, formViewType, j10, j11, str2, str3, mDAppearanceMode, z10, z11));
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.form_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f24051a != null && obj == null) {
            e();
            this.f24051a = null;
        }
        if (obj instanceof MDFormListener) {
            this.f24051a = (MDFormListener) obj;
        }
        d();
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f24051a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f24052b;
    }
}
