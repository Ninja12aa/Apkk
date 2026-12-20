package com.medallia.digital.mobilesdk;

import java.io.Serializable;

/* loaded from: classes3.dex */
class c3 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f23104a;

    /* renamed from: b, reason: collision with root package name */
    private String f23105b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f23106c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f23107d;

    enum a {
        swipeUp,
        swipeDown,
        swipeLeft,
        swipeRight,
        buttonClicked
    }

    enum b {
        maybeLater,
        androidBackButton,
        timeoutPassed,
        refreshSession,
        disableIntercept,
        stopApi,
        showForm,
        handleNotification,
        closed
    }

    enum c {
        No,
        StickyByConfiguration,
        StickyByGesture
    }

    c3(c cVar, a aVar, boolean z10) {
        this.f23105b = aVar.toString();
        this.f23104a = cVar != null ? cVar.toString() : null;
        this.f23106c = z10;
    }

    String a() {
        return this.f23105b;
    }

    String b() {
        return this.f23104a;
    }

    boolean c() {
        return this.f23106c;
    }

    boolean d() {
        return this.f23107d;
    }

    public String toString() {
        return "InvitationReason{stickyMode='" + this.f23104a + "', reason='" + this.f23105b + "', actionButtonsEnabled='" + this.f23106c + "', isDeferred='" + this.f23107d + "'}";
    }

    c3(c cVar, b bVar, boolean z10) {
        this.f23105b = bVar.toString();
        this.f23104a = cVar != null ? cVar.toString() : null;
        this.f23106c = z10;
        this.f23107d = true;
    }

    c3(c cVar, boolean z10) {
        this.f23104a = cVar != null ? cVar.toString() : null;
        this.f23106c = z10;
    }
}
