package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f23090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23091c;

    public /* synthetic */ a(Function1 function1, String str, int i10) {
        this.f23089a = i10;
        this.f23090b = function1;
        this.f23091c = str;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f23089a) {
            case 0:
                MedalliaCustomInterceptCallback.targetEvaluationDidSuccess$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            case 1:
                MedalliaFeedbackCallback.feedbackDidSubmit$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            case 2:
                MedalliaFormCallback.formDidClose$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            case 3:
                MedalliaFormCallback.formDidSubmit$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            case 4:
                MedalliaFormCallback.formDidDisplay$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            case 5:
                MedalliaInterceptCallback.interceptDidDefer$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            case 6:
                MedalliaInterceptCallback.interceptDidTriggerSKStoreReviewController$lambda$0(this.f23090b, this.f23091c, obj);
                break;
            default:
                MedalliaTouchEventCallback.touchEvent$lambda$0(this.f23090b, this.f23091c, obj);
                break;
        }
    }
}
