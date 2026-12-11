package io.flutter.plugins.firebase.performance;

import F4.d;
import F4.i;
import F4.j;
import F4.p;
import X2.AbstractC0317s;
import com.google.firebase.crashlytics.internal.concurrency.b;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi;
import java.util.List;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface FirebasePerformanceHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final d codec$delegate = AbstractC0317s.b(new b(6));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebasePerformancePigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebasePerformancePigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebasePerformanceHostApi firebasePerformanceHostApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, firebasePerformanceHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$lambda$11(FirebasePerformanceHostApi firebasePerformanceHostApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.performance.TraceAttributes");
            firebasePerformanceHostApi.stopTrace(longValue, (TraceAttributes) obj3, new io.flutter.plugins.firebase.analytics.b(reply, 16));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$12$lambda$11$lambda$10(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapError(a3));
            } else {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapResult(null));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$lambda$14(FirebasePerformanceHostApi firebasePerformanceHostApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.performance.HttpMetricOptions");
            firebasePerformanceHostApi.startHttpMetric((HttpMetricOptions) obj2, new io.flutter.plugins.firebase.analytics.b(reply, 15));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$15$lambda$14$lambda$13(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof i) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapResult((Long) obj));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$18$lambda$17(FirebasePerformanceHostApi firebasePerformanceHostApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.performance.HttpMetricAttributes");
            firebasePerformanceHostApi.stopHttpMetric(longValue, (HttpMetricAttributes) obj3, new io.flutter.plugins.firebase.analytics.b(reply, 17));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$18$lambda$17$lambda$16(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapError(a3));
            } else {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapResult(null));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(FirebasePerformanceHostApi firebasePerformanceHostApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            firebasePerformanceHostApi.setPerformanceCollectionEnabled(((Boolean) obj2).booleanValue(), new io.flutter.plugins.firebase.analytics.b(reply, 12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$3$lambda$2$lambda$1(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapError(a3));
            } else {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapResult(null));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(FirebasePerformanceHostApi firebasePerformanceHostApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            firebasePerformanceHostApi.isPerformanceCollectionEnabled(new io.flutter.plugins.firebase.analytics.b(reply, 14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$6$lambda$5$lambda$4(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof i) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$lambda$8(FirebasePerformanceHostApi firebasePerformanceHostApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            firebasePerformanceHostApi.startTrace((String) obj2, new io.flutter.plugins.firebase.analytics.b(reply, 13));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$9$lambda$8$lambda$7(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof i) {
                    obj = null;
                }
                reply.reply(GeneratedAndroidFirebasePerformancePigeonUtils.INSTANCE.wrapResult((Long) obj));
            }
            return p.f1660a;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebasePerformanceHostApi firebasePerformanceHostApi) {
            l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, firebasePerformanceHostApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FirebasePerformanceHostApi firebasePerformanceHostApi, String messageChannelSuffix) {
            l.f(binaryMessenger, "binaryMessenger");
            l.f(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.firebase_performance_platform_interface.FirebasePerformanceHostApi.setPerformanceCollectionEnabled", concat), getCodec());
            if (firebasePerformanceHostApi != null) {
                final int i5 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.performance.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 1:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 2:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 3:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 4:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14(firebasePerformanceHostApi, obj, reply);
                                break;
                            default:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17(firebasePerformanceHostApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.firebase_performance_platform_interface.FirebasePerformanceHostApi.isPerformanceCollectionEnabled", concat), getCodec());
            if (firebasePerformanceHostApi != null) {
                final int i6 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.performance.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 1:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 2:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 3:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 4:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14(firebasePerformanceHostApi, obj, reply);
                                break;
                            default:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17(firebasePerformanceHostApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.firebase_performance_platform_interface.FirebasePerformanceHostApi.startTrace", concat), getCodec());
            if (firebasePerformanceHostApi != null) {
                final int i7 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.performance.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i7) {
                            case 0:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 1:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 2:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 3:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 4:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14(firebasePerformanceHostApi, obj, reply);
                                break;
                            default:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17(firebasePerformanceHostApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.firebase_performance_platform_interface.FirebasePerformanceHostApi.stopTrace", concat), getCodec());
            if (firebasePerformanceHostApi != null) {
                final int i8 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.performance.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i8) {
                            case 0:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 1:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 2:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 3:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 4:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14(firebasePerformanceHostApi, obj, reply);
                                break;
                            default:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17(firebasePerformanceHostApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.firebase_performance_platform_interface.FirebasePerformanceHostApi.startHttpMetric", concat), getCodec());
            if (firebasePerformanceHostApi != null) {
                final int i9 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.performance.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i9) {
                            case 0:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 1:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 2:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 3:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 4:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14(firebasePerformanceHostApi, obj, reply);
                                break;
                            default:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17(firebasePerformanceHostApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.firebase_performance_platform_interface.FirebasePerformanceHostApi.stopHttpMetric", concat), getCodec());
            if (firebasePerformanceHostApi == null) {
                basicMessageChannel6.setMessageHandler(null);
            } else {
                final int i10 = 5;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.firebase.performance.a
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$3$lambda$2(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 1:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$6$lambda$5(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 2:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$9$lambda$8(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 3:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$12$lambda$11(firebasePerformanceHostApi, obj, reply);
                                break;
                            case 4:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$15$lambda$14(firebasePerformanceHostApi, obj, reply);
                                break;
                            default:
                                FirebasePerformanceHostApi.Companion.setUp$lambda$18$lambda$17(firebasePerformanceHostApi, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void isPerformanceCollectionEnabled(R4.l lVar);

    void setPerformanceCollectionEnabled(boolean z2, R4.l lVar);

    void startHttpMetric(HttpMetricOptions httpMetricOptions, R4.l lVar);

    void startTrace(String str, R4.l lVar);

    void stopHttpMetric(long j, HttpMetricAttributes httpMetricAttributes, R4.l lVar);

    void stopTrace(long j, TraceAttributes traceAttributes, R4.l lVar);
}
