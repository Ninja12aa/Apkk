package com.onesignal.common.threading;

import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt", f = "ThreadUtils.kt", l = {MlKitException.CODE_SCANNER_UNAVAILABLE}, m = "catchSuspendifyFailure")
public final class D extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25635c;

    public D(p045cd.b<? super D> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f25634b = obj;
        this.f25635c |= Integer.MIN_VALUE;
        return F.a(null, null, this);
    }
}
