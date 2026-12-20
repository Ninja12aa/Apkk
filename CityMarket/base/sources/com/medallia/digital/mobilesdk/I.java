package com.medallia.digital.mobilesdk;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class I implements InterfaceC2533g4, A1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<a, C> f23812a;

    public enum a {
        Form,
        CustomForm,
        Intercept,
        UserJourneyAction,
        Feedback,
        Localization,
        CustomIntercept,
        TouchEvent
    }

    public I() {
        HashMap<a, C> map = new HashMap<>();
        this.f23812a = map;
        map.put(a.Form, new N1());
        map.put(a.CustomForm, new K1());
        map.put(a.Feedback, new M1());
        map.put(a.Intercept, new O1());
        map.put(a.UserJourneyAction, new Q1());
        map.put(a.Localization, new I1());
        map.put(a.CustomIntercept, new L1());
        map.put(a.TouchEvent, new P1());
    }

    private void a(a aVar) {
        C c10;
        HashMap<a, C> map = this.f23812a;
        if (map == null || (c10 = map.get(aVar)) == null) {
            return;
        }
        c10.d();
    }

    private void b(a aVar) {
        C c10;
        HashMap<a, C> map = this.f23812a;
        if (map == null || (c10 = map.get(aVar)) == null) {
            return;
        }
        c10.e();
    }

    public void a() {
        A1.b().a(this);
        a(a.Form);
        a(a.CustomForm);
        a(a.Feedback);
        a(a.Intercept);
        a(a.UserJourneyAction);
        a(a.Localization);
        a(a.CustomIntercept);
        a(a.TouchEvent);
    }

    public void a(a aVar, Object obj) {
        C c10;
        HashMap<a, C> map = this.f23812a;
        if (map == null || (c10 = map.get(aVar)) == null) {
            return;
        }
        c10.a(obj);
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        b(a.Form);
        b(a.CustomForm);
        b(a.Feedback);
        b(a.Intercept);
        b(a.UserJourneyAction);
        b(a.Localization);
        b(a.CustomIntercept);
        b(a.TouchEvent);
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        clearAndDisconnect();
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
        a();
    }
}
