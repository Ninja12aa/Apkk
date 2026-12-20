package p042ca;

import X9.C1277a;
import X9.d;
import android.app.Activity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer", f = "InAppDisplayer.kt", l = {106, 108, 111, 112}, m = "showMessageContent")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1501a f16590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f16591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f16592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Activity f16593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1501a f16595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16596g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C1501a c1501a, b<? super g> bVar) {
        super(bVar);
        this.f16595f = c1501a;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16594e = obj;
        this.f16596g |= Integer.MIN_VALUE;
        int i10 = C1501a.f16558j;
        return this.f16595f.e(null, null, this);
    }
}
