package p180l4;

import L3.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p083f3.d;
import p098g3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p321u3.b;

/* JADX INFO: compiled from: LoggingMessageInboxInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\"\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/emarsys/mobileengage/inbox/LoggingMessageInboxInternal;", "Lcom/emarsys/mobileengage/inbox/MessageInboxInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getKlass", "()Ljava/lang/Class;", "fetchMessages", "", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/mobileengage/api/inbox/InboxResult;", "addTag", "tag", "", "messageId", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "removeTag", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f33043a;

    public e(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f33043a = klass;
    }

    @Override // p180l4.f
    public final void a(@NotNull a resultListener) {
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33043a, strA, I.f());
        aVar.getClass();
        d.a.a(gVar, false);
    }

    @Override // p180l4.f
    public final void b(@NotNull String tag, @NotNull String messageId, @Nullable b bVar) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33043a, strA, I.h(new Pair("tag", tag), new Pair("message_id", messageId), new Pair("completion_listener", true)));
        aVar.getClass();
        d.a.a(gVar, false);
    }

    @Override // p180l4.f
    public final void c(@NotNull String tag, @NotNull String messageId, @Nullable p305t3.a aVar) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33043a, strA, I.h(new Pair("tag", tag), new Pair("message_id", messageId), new Pair("completion_listener", true)));
        aVar2.getClass();
        d.a.a(gVar, false);
    }
}
