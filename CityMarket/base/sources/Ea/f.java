package Ea;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogCrashUploader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.crash.LogCrashUploader", f = "LogCrashUploader.kt", l = {52, 53, 54}, m = "internalStart$kmp_release")
public final class f extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f1712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, p045cd.b<? super f> bVar) {
        super(bVar);
        this.f1714c = kVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1713b = obj;
        this.f1715d |= Integer.MIN_VALUE;
        return this.f1714c.a(this);
    }
}
