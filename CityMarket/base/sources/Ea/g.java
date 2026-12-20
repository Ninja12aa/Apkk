package Ea;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogCrashUploader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.crash.LogCrashUploader", f = "LogCrashUploader.kt", l = {62}, m = "purgeUnrecognizedEntries")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f1716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1719d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, p045cd.b<? super g> bVar) {
        super(bVar);
        this.f1718c = kVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1717b = obj;
        this.f1719d |= Integer.MIN_VALUE;
        return this.f1718c.b(this);
    }
}
