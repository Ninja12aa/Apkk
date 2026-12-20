package com.onesignal.core.services;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SyncJobService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.services.SyncJobService", f = "SyncJobService.kt", l = {82, 87}, m = "executeRun")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SyncJobService f25807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SyncJobService.a f25808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p279r9.a f25809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f25811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SyncJobService f25812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25813g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SyncJobService syncJobService, b<? super a> bVar) {
        super(bVar);
        this.f25812f = syncJobService;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25811e = obj;
        this.f25813g |= Integer.MIN_VALUE;
        return SyncJobService.a(this.f25812f, null, this);
    }
}
