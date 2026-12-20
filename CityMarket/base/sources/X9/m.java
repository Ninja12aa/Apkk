package X9;

import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {StatusLine.HTTP_MISDIRECTED_REQUEST}, m = "fetchIvOrSaveRetry")
public final class m extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f9686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9687f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(u uVar, p045cd.b<? super m> bVar) {
        super(bVar);
        this.f9686e = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9685d = obj;
        this.f9687f |= Integer.MIN_VALUE;
        return this.f9686e.O(null, null, null, null, this);
    }
}
