package B9;

import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.http.impl.HttpClient", f = "HttpClient.kt", l = {StatusLine.HTTP_PERM_REDIRECT}, m = "makeRequestIODispatcher")
public final class d extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f587d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, p045cd.b<? super d> bVar) {
        super(bVar);
        this.f586c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f585b = obj;
        this.f587d |= Integer.MIN_VALUE;
        return a.g(this.f586c, null, null, null, 0, null, this);
    }
}
