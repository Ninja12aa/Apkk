package com.onesignal.notifications.internal.receivereceipt.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ReceiveReceiptWorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager$ReceiveReceiptWorker", f = "ReceiveReceiptWorkManager.kt", l = {76, 86}, m = "doWork")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ReceiveReceiptWorkManager.ReceiveReceiptWorker f25973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ReceiveReceiptWorkManager.ReceiveReceiptWorker f25975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ReceiveReceiptWorkManager.ReceiveReceiptWorker receiveReceiptWorker, b<? super a> bVar) {
        super(bVar);
        this.f25975c = receiveReceiptWorker;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25974b = obj;
        this.f25976d |= Integer.MIN_VALUE;
        return this.f25975c.a(this);
    }
}
