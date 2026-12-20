package com.onesignal.inAppMessages.internal.display.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppMessageView", f = "InAppMessageView.kt", l = {333}, m = "showDraggableView")
public final class e extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f25891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25892c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, p045cd.b<? super e> bVar) {
        super(bVar);
        this.f25891b = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25890a = obj;
        this.f25892c |= Integer.MIN_VALUE;
        int i10 = c.f25861w;
        return this.f25891b.j(null, null, null, null, null, this);
    }
}
