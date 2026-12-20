package com.medallia.digital.mobilesdk;

import java.io.Serializable;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2566m1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25091d;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m1$a */
    public enum a {
        swipeUp,
        swipeDown,
        swipeLeft,
        swipeRight,
        buttonClicked
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m1$b */
    public enum b {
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

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.m1$c */
    public enum c {
        No,
        StickyByConfiguration,
        StickyByGesture
    }

    public C2566m1(c cVar, a aVar, boolean z10) {
        this.f25089b = aVar.toString();
        this.f25088a = cVar != null ? cVar.toString() : null;
        this.f25090c = z10;
    }

    public C2566m1(c cVar, b bVar, boolean z10) {
        this.f25089b = bVar.toString();
        this.f25088a = cVar != null ? cVar.toString() : null;
        this.f25090c = z10;
        this.f25091d = true;
    }

    public C2566m1(c cVar, boolean z10) {
        this.f25088a = cVar != null ? cVar.toString() : null;
        this.f25090c = z10;
    }

    public String a() {
        return this.f25089b;
    }

    public String b() {
        return this.f25088a;
    }

    public boolean c() {
        return this.f25090c;
    }

    public boolean d() {
        return this.f25091d;
    }

    public String toString() {
        return "InvitationReason{stickyMode='" + this.f25088a + "', reason='" + this.f25089b + "', actionButtonsEnabled='" + this.f25090c + "', isDeferred='" + this.f25091d + "'}";
    }
}
