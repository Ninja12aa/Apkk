package Ea;

import Ca.t;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogCrashUploader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.crash.LogCrashUploader", f = "LogCrashUploader.kt", l = {77, 94, 104}, m = "sendReports")
public final class h extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f1720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f1721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f1722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f1723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f1725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f1726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1727h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, p045cd.b<? super h> bVar) {
        super(bVar);
        this.f1726g = kVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1725f = obj;
        this.f1727h |= Integer.MIN_VALUE;
        return this.f1726g.c(this);
    }
}
