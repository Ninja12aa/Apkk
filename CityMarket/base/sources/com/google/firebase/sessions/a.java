package com.google.firebase.sessions;

import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SharedSessionRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl", f = "SharedSessionRepository.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR}, m = "notifySubscribers", v = 1)
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedSessionRepositoryImpl.NotificationType f22438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f22439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedSessionRepositoryImpl f22440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22441e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, b<? super a> bVar) {
        super(bVar);
        this.f22440d = sharedSessionRepositoryImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f22439c = obj;
        this.f22441e |= Integer.MIN_VALUE;
        return SharedSessionRepositoryImpl.d(this.f22440d, null, null, this);
    }
}
