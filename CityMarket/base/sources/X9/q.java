package X9;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {935, 937, 939}, m = "fireOutcomesForClick")
public final class q extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f9700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f9702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, p045cd.b<? super q> bVar) {
        super(bVar);
        this.f9702d = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9701c = obj;
        this.f9703e |= Integer.MIN_VALUE;
        return u.H(this.f9702d, null, null, this);
    }
}
