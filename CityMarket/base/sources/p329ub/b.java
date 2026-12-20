package p329ub;

import io.flutter.Build;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationRestoreProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.restoration.impl.NotificationRestoreProcessor", f = "NotificationRestoreProcessor.kt", l = {28, Build.API_LEVELS.API_33}, m = "process")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f36563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f36564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f36566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f36567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36568f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f36567e = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36566d = obj;
        this.f36568f |= Integer.MIN_VALUE;
        return this.f36567e.b(this);
    }
}
