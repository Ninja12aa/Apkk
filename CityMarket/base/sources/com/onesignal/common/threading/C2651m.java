package com.onesignal.common.threading;

import io.flutter.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: com.onesignal.common.threading.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InFlightResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.common.threading.InFlightResult", f = "InFlightResult.kt", l = {58, 31, Build.API_LEVELS.API_34, 39, 39}, m = "share")
public final class C2651m extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f25688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f25689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f25690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ce.d f25691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f25692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2653o<Object> f25693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25694g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2651m(C2653o<Object> c2653o, p045cd.b<? super C2651m> bVar) {
        super(bVar);
        this.f25693f = c2653o;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25692e = obj;
        this.f25694g |= Integer.MIN_VALUE;
        return this.f25693f.a(null, null, this);
    }
}
