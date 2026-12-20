package O4;

import B.r;
import Je.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f5464a = a.f5465a;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/CustomTabsApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lcom/github/droibit/flutter/plugins/customtabs/CustomTabsApi;", "messageChannelSuffix", "", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5465a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final SynchronizedLazyImpl f5466b = m.b(new l(1));

        private a() {
        }

        public static void a(a aVar, BinaryMessenger binaryMessenger, final c cVar) {
            aVar.getClass();
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter("", "messageChannelSuffix");
            String strConcat = "".length() > 0 ? ".".concat("") : "";
            String strK = B.l.k("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.launch", strConcat);
            SynchronizedLazyImpl synchronizedLazyImpl = f5466b;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, strK, (MessageCodec) synchronizedLazyImpl.getValue());
            if (cVar != null) {
                final int i10 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: O4.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        List listA;
                        List listA2;
                        c cVar2 = cVar;
                        switch (i10) {
                            case 0:
                                c.a aVar2 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                List list = (List) obj;
                                Object obj2 = list.get(0);
                                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj2;
                                Object obj3 = list.get(1);
                                Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                                try {
                                    cVar2.d(str, (Map) list.get(2), ((Boolean) obj3).booleanValue());
                                    listA = C2979o.c(null);
                                } catch (Throwable th) {
                                    h.f5477a.getClass();
                                    listA = h.a(th);
                                }
                                reply.reply(listA);
                                break;
                            default:
                                c.a aVar3 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                List list2 = (List) obj;
                                Object obj4 = list2.get(0);
                                Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                List list3 = (List) obj4;
                                Object obj5 = list2.get(1);
                                Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.String");
                                try {
                                    cVar2.c((String) obj5, list3);
                                    listA2 = C2979o.c(null);
                                } catch (Throwable th2) {
                                    h.f5477a.getClass();
                                    listA2 = h.a(th2);
                                }
                                reply.reply(listA2);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.closeAllIfPossible", strConcat), (MessageCodec) synchronizedLazyImpl.getValue());
            if (cVar != null) {
                final int i11 = 0;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: O4.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        List listA;
                        List listA2;
                        c cVar2 = cVar;
                        switch (i11) {
                            case 0:
                                c.a aVar2 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                try {
                                    cVar2.e();
                                    listA = C2979o.c(null);
                                } catch (Throwable th) {
                                    h.f5477a.getClass();
                                    listA = h.a(th);
                                }
                                reply.reply(listA);
                                break;
                            default:
                                c.a aVar3 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                Object obj2 = ((List) obj).get(0);
                                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                try {
                                    cVar2.a((String) obj2);
                                    listA2 = C2979o.c(null);
                                } catch (Throwable th2) {
                                    h.f5477a.getClass();
                                    listA2 = h.a(th2);
                                }
                                reply.reply(listA2);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.warmup", strConcat), (MessageCodec) synchronizedLazyImpl.getValue());
            if (cVar != null) {
                basicMessageChannel3.setMessageHandler(new r(cVar, 5));
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.mayLaunch", strConcat), (MessageCodec) synchronizedLazyImpl.getValue());
            if (cVar != null) {
                final int i12 = 1;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: O4.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        List listA;
                        List listA2;
                        c cVar2 = cVar;
                        switch (i12) {
                            case 0:
                                c.a aVar2 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                List list = (List) obj;
                                Object obj2 = list.get(0);
                                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj2;
                                Object obj3 = list.get(1);
                                Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                                try {
                                    cVar2.d(str, (Map) list.get(2), ((Boolean) obj3).booleanValue());
                                    listA = C2979o.c(null);
                                } catch (Throwable th) {
                                    h.f5477a.getClass();
                                    listA = h.a(th);
                                }
                                reply.reply(listA);
                                break;
                            default:
                                c.a aVar3 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                List list2 = (List) obj;
                                Object obj4 = list2.get(0);
                                Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                List list3 = (List) obj4;
                                Object obj5 = list2.get(1);
                                Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.String");
                                try {
                                    cVar2.c((String) obj5, list3);
                                    listA2 = C2979o.c(null);
                                } catch (Throwable th2) {
                                    h.f5477a.getClass();
                                    listA2 = h.a(th2);
                                }
                                reply.reply(listA2);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.invalidate", strConcat), (MessageCodec) synchronizedLazyImpl.getValue());
            if (cVar == null) {
                basicMessageChannel5.setMessageHandler(null);
            } else {
                final int i13 = 1;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: O4.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        List listA;
                        List listA2;
                        c cVar2 = cVar;
                        switch (i13) {
                            case 0:
                                c.a aVar2 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                try {
                                    cVar2.e();
                                    listA = C2979o.c(null);
                                } catch (Throwable th) {
                                    h.f5477a.getClass();
                                    listA = h.a(th);
                                }
                                reply.reply(listA);
                                break;
                            default:
                                c.a aVar3 = c.a.f5465a;
                                Intrinsics.checkNotNullParameter(reply, "reply");
                                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                                Object obj2 = ((List) obj).get(0);
                                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                try {
                                    cVar2.a((String) obj2);
                                    listA2 = C2979o.c(null);
                                } catch (Throwable th2) {
                                    h.f5477a.getClass();
                                    listA2 = h.a(th2);
                                }
                                reply.reply(listA2);
                                break;
                        }
                    }
                });
            }
        }
    }

    void a(@NotNull String str);

    @Nullable
    String b(@Nullable Map<String, ? extends Object> map);

    void c(@NotNull String str, @NotNull List list);

    void d(@NotNull String str, @Nullable Map map, boolean z10);

    void e();
}
