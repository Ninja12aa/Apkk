package Da;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Pair;

/* JADX INFO: compiled from: LogFields.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.logger.attributes.LogFieldsTopLevel", f = "LogFields.kt", l = {88}, m = "getAttributes")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f1192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pair[] f1193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Pair[] f1194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f1197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1198g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, p045cd.b<? super c> bVar) {
        super(bVar);
        this.f1197f = dVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1196e = obj;
        this.f1198g |= Integer.MIN_VALUE;
        return this.f1197f.a(this);
    }
}
