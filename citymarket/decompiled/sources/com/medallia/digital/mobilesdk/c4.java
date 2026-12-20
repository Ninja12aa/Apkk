package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.medallia.digital.mobilesdk.Broadcasts;

/* loaded from: classes3.dex */
class c4 extends c0 {

    /* renamed from: a, reason: collision with root package name */
    private MDFormListener f23128a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23129b = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str;
            long j10;
            Broadcasts.d.a aVar;
            FormTriggerType formTriggerType;
            MDFormListener mDFormListener;
            MDFormListenerData mDFormListenerData;
            if (intent == null || !"com.medallia.digital.mobilesdk.form_action".equals(intent.getAction())) {
                return;
            }
            try {
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_timestamp", 0L);
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_id");
                FormViewType formViewType = (FormViewType) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_form_view_type");
                if (formViewType == null) {
                    formViewType = FormViewType.none;
                }
                FormViewType formViewType2 = formViewType;
                FormTriggerType formTriggerType2 = (FormTriggerType) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_form_trigger_type");
                long longExtra2 = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_form_time_to_display", 0L);
                Broadcasts.d.a aVar2 = (Broadcasts.d.a) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_option");
                String stringExtra2 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_url");
                String stringExtra3 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_locale_set");
                String stringExtra4 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_locale_display");
                boolean booleanExtra = intent.getBooleanExtra("com.medallia.digital.mobilesdk.extra_thank_you_prompt_button_display", false);
                boolean booleanExtra2 = intent.getBooleanExtra("com.medallia.digital.mobilesdk.extra_thank_you_prompt_image_display", false);
                MDAppearanceMode mDAppearanceMode = (MDAppearanceMode) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_form_header_appearance_set");
                MDAppearanceMode mDAppearanceMode2 = (MDAppearanceMode) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_form_header_appearance_display");
                if (c4.this.f23128a != null) {
                    if (aVar2 == Broadcasts.d.a.formSubmitted) {
                        c4.this.f23128a.onFormSubmitted(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    } else if (aVar2 == Broadcasts.d.a.formDismissed) {
                        c4.this.f23128a.onFormDismissed(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    } else {
                        if (aVar2 != Broadcasts.d.a.formClosed) {
                            if (aVar2 == Broadcasts.d.a.formDisplayed) {
                                j10 = longExtra2;
                                str = stringExtra;
                                aVar = aVar2;
                                formTriggerType = formTriggerType2;
                                c4.this.f23128a.onFormDisplayed(new MDFormListenerData(longExtra, stringExtra, formTriggerType2, stringExtra3, stringExtra4, mDAppearanceMode, mDAppearanceMode2));
                            } else {
                                str = stringExtra;
                                j10 = longExtra2;
                                aVar = aVar2;
                                formTriggerType = formTriggerType2;
                                if (aVar == Broadcasts.d.a.formBlockedUrl) {
                                    mDFormListener = c4.this.f23128a;
                                    mDFormListenerData = new MDFormListenerData(longExtra, str, formTriggerType, stringExtra2, true);
                                } else if (aVar == Broadcasts.d.a.formLinkSelected) {
                                    mDFormListener = c4.this.f23128a;
                                    mDFormListenerData = new MDFormListenerData(longExtra, str, formTriggerType, stringExtra2, false);
                                } else if (aVar == Broadcasts.d.a.formThankYouPrompt) {
                                    c4.this.f23128a.onFormThankYouPrompt(new MDFormListenerData(longExtra, str, formTriggerType, mDAppearanceMode, mDAppearanceMode2));
                                }
                                mDFormListener.onFormLinkSelected(mDFormListenerData);
                            }
                            c4.this.a(aVar, str, formTriggerType, formViewType2, longExtra, j10, stringExtra3, stringExtra4, booleanExtra, booleanExtra2, mDAppearanceMode);
                        }
                        c4.this.f23128a.onFormClosed(new MDFormListenerData(longExtra, stringExtra, formTriggerType2));
                    }
                }
                str = stringExtra;
                j10 = longExtra2;
                aVar = aVar2;
                formTriggerType = formTriggerType2;
                c4.this.a(aVar, str, formTriggerType, formViewType2, longExtra, j10, stringExtra3, stringExtra4, booleanExtra, booleanExtra2, mDAppearanceMode);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Broadcasts.d.a f23131a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23132b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ FormTriggerType f23133c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f23134d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ FormViewType f23135e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f23136f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f23137g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f23138h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ MDAppearanceMode f23139i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f23140j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f23141k;

        b(Broadcasts.d.a aVar, String str, FormTriggerType formTriggerType, long j10, FormViewType formViewType, long j11, String str2, String str3, MDAppearanceMode mDAppearanceMode, boolean z10, boolean z11) {
            this.f23131a = aVar;
            this.f23132b = str;
            this.f23133c = formTriggerType;
            this.f23134d = j10;
            this.f23135e = formViewType;
            this.f23136f = j11;
            this.f23137g = str2;
            this.f23138h = str3;
            this.f23139i = mDAppearanceMode;
            this.f23140j = z10;
            this.f23141k = z11;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            Broadcasts.d.a aVar = this.f23131a;
            if (aVar == Broadcasts.d.a.formSubmitted) {
                AnalyticsBridge.getInstance().reportFormSubmittedEvent(this.f23132b, this.f23133c, this.f23134d, this.f23135e);
            } else if (aVar == Broadcasts.d.a.formDismissed) {
                AnalyticsBridge.getInstance().reportFormDismissedEvent(this.f23132b, this.f23133c, this.f23135e);
            } else if (aVar == Broadcasts.d.a.formClosed) {
                AnalyticsBridge.getInstance().reportFormClosedEvent(this.f23132b, this.f23133c, this.f23135e);
            } else if (aVar == Broadcasts.d.a.formDisplayed) {
                AnalyticsBridge.getInstance().reportFormDisplayedEvent(this.f23132b, this.f23133c, this.f23135e, this.f23136f, this.f23137g, this.f23138h, this.f23139i);
            } else if (aVar == Broadcasts.d.a.formThankYouPrompt) {
                AnalyticsBridge.getInstance().reportFormThankYouPromptEvent(this.f23132b, this.f23133c, this.f23135e, this.f23140j, this.f23141k, this.f23139i);
            }
            if (c4.this.f23128a != null) {
                AnalyticsBridge.getInstance().reportSetFormCallbackEvent(this.f23131a.name(), this.f23132b, this.f23133c);
            }
        }
    }

    c4() {
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected Object b() {
        return this.f23128a;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected BroadcastReceiver c() {
        return this.f23129b;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected String a() {
        return "com.medallia.digital.mobilesdk.form_action";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Broadcasts.d.a aVar, String str, FormTriggerType formTriggerType, FormViewType formViewType, long j10, long j11, String str2, String str3, boolean z10, boolean z11, MDAppearanceMode mDAppearanceMode) {
        v7.b().a().execute(new b(aVar, str, formTriggerType, j10, formViewType, j11, str2, str3, mDAppearanceMode, z10, z11));
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected void a(Object obj) {
        if (this.f23128a != null && obj == null) {
            e();
            this.f23128a = null;
        }
        if (obj instanceof MDFormListener) {
            this.f23128a = (MDFormListener) obj;
        }
        d();
    }
}
