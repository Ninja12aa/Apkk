package Ea;

import com.appsflyer.attribution.RequestError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogCrashUploader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.crash.LogCrashUploader", f = "LogCrashUploader.kt", l = {31, RequestError.NO_DEV_KEY, 43, 43}, m = "start")
public final class j extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, p045cd.b<? super j> bVar) {
        super(bVar);
        this.f1731c = kVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1730b = obj;
        this.f1732d |= Integer.MIN_VALUE;
        return this.f1731c.d(this);
    }
}
