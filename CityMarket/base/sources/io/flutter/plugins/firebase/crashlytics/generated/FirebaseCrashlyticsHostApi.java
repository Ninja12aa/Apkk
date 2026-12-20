package io.flutter.plugins.firebase.crashlytics.generated;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.medallia.digital.medallia_digital.f;
import com.medallia.digital.medallia_digital.g;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedAndroidFirebaseCrashlytics.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\b\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\t\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\n\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J*\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J*\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\u0011\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J*\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00072\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J*\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00102\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J2\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/generated/FirebaseCrashlyticsHostApi;", "", "checkForUnsentReports", "", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "", CrashHianalyticsData.EVENT_ID_CRASH, "deleteUnsentReports", Constants.DID_CRASH_ON_PREVIOUS_EXECUTION, "recordError", "request", "Lio/flutter/plugins/firebase/crashlytics/generated/RecordErrorRequest;", "log", "message", "", "sendUnsentReports", "setCrashlyticsCollectionEnabled", "enabled", "setUserIdentifier", Constants.IDENTIFIER, "setCustomKey", Constants.KEY, "value", "Companion", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FirebaseCrashlyticsHostApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: GeneratedAndroidFirebaseCrashlytics.g.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/generated/FirebaseCrashlyticsHostApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lio/flutter/plugins/firebase/crashlytics/generated/FirebaseCrashlyticsHostApi;", "messageChannelSuffix", "", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final l<GeneratedAndroidFirebaseCrashlyticsPigeonCodec> codec$delegate = m.b(new Je.l(9));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseCrashlyticsPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseCrashlyticsPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseCrashlyticsHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            firebaseCrashlyticsHostApi.checkForUnsentReports(new f(reply, 9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            firebaseCrashlyticsHostApi.crash(new g(reply, 7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            firebaseCrashlyticsHostApi.deleteUnsentReports(new com.medallia.digital.medallia_digital.b(reply, 12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            firebaseCrashlyticsHostApi.didCrashOnPreviousExecution(new com.medallia.digital.medallia_digital.b(reply, 11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.crashlytics.generated.RecordErrorRequest");
            firebaseCrashlyticsHostApi.recordError((RecordErrorRequest) obj2, new f(reply, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$4$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            firebaseCrashlyticsHostApi.log((String) obj2, new g(reply, 6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$5$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            firebaseCrashlyticsHostApi.sendUnsentReports(new f(reply, 8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$6$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            firebaseCrashlyticsHostApi.setCrashlyticsCollectionEnabled(((Boolean) obj2).booleanValue(), new f(reply, 11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$7$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            firebaseCrashlyticsHostApi.setUserIdentifier((String) obj2, new com.medallia.digital.medallia_digital.b(reply, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$8$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            firebaseCrashlyticsHostApi.setCustomKey((String) obj2, (String) obj3, new com.medallia.digital.medallia_digital.b(reply, 13));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$9$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return codec$delegate.getValue();
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, firebaseCrashlyticsHostApi, null, 4, null);
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable final FirebaseCrashlyticsHostApi api, @NotNull String messageChannelSuffix) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.checkForUnsentReports", strConcat), getCodec());
            if (api != null) {
                final int i10 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.crash", strConcat), getCodec());
            if (api != null) {
                final int i11 = 0;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.deleteUnsentReports", strConcat), getCodec());
            if (api != null) {
                final int i12 = 0;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.didCrashOnPreviousExecution", strConcat), getCodec());
            if (api != null) {
                final int i13 = 1;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.recordError", strConcat), getCodec());
            if (api != null) {
                final int i14 = 1;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.log", strConcat), getCodec());
            if (api != null) {
                final int i15 = 1;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.sendUnsentReports", strConcat), getCodec());
            if (api != null) {
                final int i16 = 2;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.setCrashlyticsCollectionEnabled", strConcat), getCodec());
            if (api != null) {
                final int i17 = 2;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.setUserIdentifier", strConcat), getCodec());
            if (api != null) {
                final int i18 = 2;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.setCustomKey", strConcat), getCodec());
            if (api == null) {
                basicMessageChannel10.setMessageHandler(null);
            } else {
                final int i19 = 3;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.crashlytics.generated.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void checkForUnsentReports(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void crash(@NotNull Function1<? super Result<Unit>, Unit> callback);

    void deleteUnsentReports(@NotNull Function1<? super Result<Unit>, Unit> callback);

    void didCrashOnPreviousExecution(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void log(@NotNull String message, @NotNull Function1<? super Result<Unit>, Unit> callback);

    void recordError(@NotNull RecordErrorRequest request, @NotNull Function1<? super Result<Unit>, Unit> callback);

    void sendUnsentReports(@NotNull Function1<? super Result<Unit>, Unit> callback);

    void setCrashlyticsCollectionEnabled(boolean enabled, @NotNull Function1<? super Result<Boolean>, Unit> callback);

    void setCustomKey(@NotNull String key, @NotNull String value, @NotNull Function1<? super Result<Unit>, Unit> callback);

    void setUserIdentifier(@NotNull String identifier, @NotNull Function1<? super Result<Unit>, Unit> callback);
}
