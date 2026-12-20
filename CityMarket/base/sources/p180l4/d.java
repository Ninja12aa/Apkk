package p180l4;

import J2.a;
import L7.h;
import N3.k;
import U2.b;
import com.emarsys.core.request.model.RequestMethod;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultMessageInboxInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016H\u0016J\"\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\"\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J4\u0010 \u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J \u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J \u0010)\u001a\u00020#2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001c\u0010*\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006+"}, d2 = {"Lcom/emarsys/mobileengage/inbox/DefaultMessageInboxInternal;", "Lcom/emarsys/mobileengage/inbox/MessageInboxInternal;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "mobileEngageRequestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "messageInboxResponseMapper", "Lcom/emarsys/mobileengage/inbox/MessageInboxResponseMapper;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/mobileengage/inbox/MessageInboxResponseMapper;)V", "messages", "", "Lcom/emarsys/mobileengage/api/inbox/Message;", "getMessages", "()Ljava/util/List;", "setMessages", "(Ljava/util/List;)V", "fetchMessages", "", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/mobileengage/api/inbox/InboxResult;", "addTag", "tag", "", "messageId", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "removeTag", "updateTag", "predicate", "Lkotlin/Function1;", "", "updateRequest", "Lkotlin/Function0;", "Lcom/emarsys/core/request/model/RequestModel;", "shouldAdd", "message", "shouldRemove", "handleFetchRequest", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f33038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f33039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p242p4.a f33040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final g f33041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public List<R3.b> f33042e;

    public d(@NotNull a concurrentHandlerHolder, @NotNull b requestManager, @NotNull p242p4.a mobileEngageRequestModelFactory, @NotNull g messageInboxResponseMapper) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(mobileEngageRequestModelFactory, "mobileEngageRequestModelFactory");
        Intrinsics.checkNotNullParameter(messageInboxResponseMapper, "messageInboxResponseMapper");
        this.f33038a = concurrentHandlerHolder;
        this.f33039b = requestManager;
        this.f33040c = mobileEngageRequestModelFactory;
        this.f33041d = messageInboxResponseMapper;
    }

    @Override // p180l4.f
    public final void a(@NotNull L3.a resultListener) {
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        p242p4.a aVar = this.f33040c;
        String applicationCode = aVar.f();
        k kVar = aVar.f34399a;
        W2.b.a aVar2 = new W2.b.a(kVar.f4997e, kVar.f4998f);
        aVar2.c(RequestMethod.GET);
        String strA = aVar.f34402d.a();
        X3.a.f9333a.getClass();
        Intrinsics.checkNotNullParameter(applicationCode, "applicationCode");
        aVar2.e(strA + ("/apps/" + applicationCode + "/inbox"));
        this.f33039b.d(aVar2.a(), new c(this, resultListener), this.f33038a.f3394d);
    }

    @Override // p180l4.f
    public final void b(@NotNull String tag, @NotNull String messageId, @Nullable p321u3.b bVar) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        d(bVar, new b(0, this, messageId, tag), new p051d3.d(messageId, tag, this));
    }

    @Override // p180l4.f
    public final void c(@NotNull final String tag, @NotNull final String messageId, @Nullable p305t3.a aVar) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        d(aVar, new h(messageId, tag, this), new Function0() { // from class: l4.a
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair = new Pair("messageId", messageId);
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = tag.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return this.f33040c.c("inbox:tag:add", I.h(pair, new Pair("tag", lowerCase)));
            }
        });
    }

    public final void d(p304t2.a aVar, Function1<? super R3.b, Boolean> function1, Function0<? extends W2.b> function0) {
        List<R3.b> list = this.f33042e;
        if (list != null) {
            List<R3.b> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!function1.invoke((R3.b) it.next()).booleanValue());
            }
            aVar.a(null);
            return;
        }
        try {
            this.f33039b.a(function0.invoke(), aVar);
            Unit unit = Unit.f31176a;
        } catch (IllegalArgumentException e10) {
            aVar.a(e10);
            Unit unit2 = Unit.f31176a;
        }
    }
}
