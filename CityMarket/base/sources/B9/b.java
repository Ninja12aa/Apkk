package B9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.http.impl.HttpClient", f = "HttpClient.kt", l = {96, 99}, m = "makeRequest")
public final class b extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f576i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f575h = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f574g = obj;
        this.f576i |= Integer.MIN_VALUE;
        int i10 = a.f560h;
        return this.f575h.i(null, null, null, 0, null, this);
    }
}
