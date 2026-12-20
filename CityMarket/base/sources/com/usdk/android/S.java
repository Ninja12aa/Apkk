package com.usdk.android;

import android.content.Context;
import org.emvco.threeds.core.ui.ButtonType;
import p107gc.B0;
import p107gc.G0;

/* JADX INFO: loaded from: classes3.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Te.f f26103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Te.c f26104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Te.d f26105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Te.e f26106d;

    public S(Context context, Te.f fVar) {
        if (fVar != null) {
            this.f26103a = fVar;
            this.f26104b = fVar.f8234b;
            this.f26105c = fVar.f8235c;
            this.f26106d = fVar.f8236d;
        }
    }

    public final void a(ChallengeActivity challengeActivity) {
        if (this.f26106d != null) {
        }
    }

    public final void b(ButtonType buttonType) {
        Te.f fVar = this.f26103a;
        if (fVar == null) {
            return;
        }
        if (buttonType == null) {
            throw new Se.a("'buttonType' can not be null!", null);
        }
        Te.a aVar = (Te.a) fVar.f8233a.get(buttonType);
        if (aVar == null || !(aVar instanceof B0)) {
            return;
        }
    }

    public final void c() {
        Te.c cVar = this.f26104b;
        if (cVar == null || !(cVar instanceof G0)) {
            return;
        }
    }
}
