package Z7;

import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FirebaseSessionsDependencies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", f = "FirebaseSessionsDependencies.kt", l = {76}, m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions", v = 1)
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f10244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f10245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SessionSubscriber.Name f10246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f10247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.sessions.api.a f10250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10251h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.google.firebase.sessions.api.a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f10250g = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10249f = obj;
        this.f10251h |= Integer.MIN_VALUE;
        return this.f10250g.b(this);
    }
}
