package p043cb;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;
import p238p0.w;

/* JADX INFO: compiled from: NotificationDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.display.impl.NotificationDisplayer", f = "NotificationDisplayer.kt", l = {123, 138, 145}, m = "showNotification")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f16659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f16663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f16664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b.a f16665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w f16666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f16669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16670l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, b<? super c> bVar) {
        super(bVar);
        this.f16669k = dVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16668j = obj;
        this.f16670l |= Integer.MIN_VALUE;
        return this.f16669k.f(null, this);
    }
}
