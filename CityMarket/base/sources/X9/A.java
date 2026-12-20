package X9;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {970, 984}, m = "showMultiplePrompts")
public final class A extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f9618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f9619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f9620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f9622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9623g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(u uVar, p045cd.b<? super A> bVar) {
        super(bVar);
        this.f9622f = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9621e = obj;
        this.f9623g |= Integer.MIN_VALUE;
        return this.f9622f.U(null, null, this);
    }
}
