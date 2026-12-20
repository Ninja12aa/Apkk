package L3;

import org.jetbrains.annotations.NotNull;
import p155jc.i;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: MessageInbox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0016J\"\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u00070\fH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J \u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00070\fH\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J \u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00070\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/emarsys/inbox/MessageInbox;", "Lcom/emarsys/inbox/MessageInboxApi;", "loggingInstance", "", "<init>", "(Z)V", "fetchMessages", "", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/mobileengage/api/inbox/InboxResult;", "Lkotlin/Function1;", "addTag", "tag", "", "messageId", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "", "removeTag", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4540a;

    public b() {
        this(false, 1, null);
    }

    public b(boolean z10) {
        this.f4540a = z10;
    }

    public /* synthetic */ b(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // L3.c
    public final void a(@NotNull String tag, @NotNull String messageId, @NotNull D7.b completionListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(completionListener, "completionListener");
        (this.f4540a ? ((j) W3.b.a()).t() : ((j) W3.b.a()).x()).c(tag, messageId, new p305t3.a(completionListener, 2));
    }

    @Override // L3.c
    public final void b(@NotNull String tag, @NotNull String messageId, @NotNull D7.a completionListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(completionListener, "completionListener");
        (this.f4540a ? ((j) W3.b.a()).t() : ((j) W3.b.a()).x()).b(tag, messageId, new p321u3.b(completionListener, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [L3.a] */
    @Override // L3.c
    public final void c(@NotNull final i resultListener) {
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        (this.f4540a ? ((j) W3.b.a()).t() : ((j) W3.b.a()).x()).a(new p304t2.b() { // from class: L3.a
            @Override // p304t2.b
            public final void a(p304t2.c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                resultListener.invoke(it);
            }
        });
    }
}
