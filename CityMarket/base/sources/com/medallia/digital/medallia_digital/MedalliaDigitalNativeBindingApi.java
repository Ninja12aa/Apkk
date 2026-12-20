package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0017\bf\u0018\u0000 /2\u00020\u0001:\u0001/J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&J,\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&J,\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0001H&J\u001c\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H&J4\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0005H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0019H&J$\u0010\"\u001a\u00020\u00032\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&J.\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u00052\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0004\u0012\u00020\u00030\u0007H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0005H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u0003H&J\b\u0010-\u001a\u00020\u0003H&J\b\u0010.\u001a\u00020\u0003H&¨\u00060À\u0006\u0003"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaDigitalNativeBindingApi;", "", "sdkInit", "", "token", "", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/medallia/digital/medallia_digital/MedalliaError;", "showForm", "id", "handleNotification", "setCustomParameter", Constants.NAME, "value", "setCustomParameters", Constants.PARAMETERS, "", "enableIntercept", "disableIntercept", "setLogLevel", "logLevel", "stopSDK", "clearData", "", "revertStopSDK", "customInterceptTrigger", "engagementId", "actionType", "setCustomAppearance", "appearanceMode", "setDebugForm", "debug", "closeEngagement", "updateCustomLocale", "locale", "setUserId", Constants.USER_ID, "setFormMixin", "resetFormMixin", "setInterceptMixin", "resetInterceptMixin", "setFeedbackMixin", "resetFeedbackMixin", "setCustomInterceptMixin", "setTouchEventMixin", "Companion", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MedalliaDigitalNativeBindingApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: platform_channels.g.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaDigitalNativeBindingApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lcom/medallia/digital/medallia_digital/MedalliaDigitalNativeBindingApi;", "messageChannelSuffix", "", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final l<platform_channelsPigeonCodec> codec$delegate = m.b(new Je.l(5));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final platform_channelsPigeonCodec codec_delegate$lambda$0() {
            return new platform_channelsPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, medalliaDigitalNativeBindingApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            medalliaDigitalNativeBindingApi.sdkInit((String) obj2, new g(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(Platform_channels_gKt.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(Platform_channels_gKt.wrapResult((MedalliaError) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            medalliaDigitalNativeBindingApi.showForm((String) obj2, new b(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(Platform_channels_gKt.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(Platform_channels_gKt.wrapResult((MedalliaError) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            medalliaDigitalNativeBindingApi.customInterceptTrigger((String) obj2, (String) obj3, new f(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$10$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(Platform_channels_gKt.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(Platform_channels_gKt.wrapResult((MedalliaError) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                medalliaDigitalNativeBindingApi.setCustomAppearance((String) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                medalliaDigitalNativeBindingApi.setDebugForm(((Boolean) obj2).booleanValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            medalliaDigitalNativeBindingApi.closeEngagement(new b(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$13$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(Platform_channels_gKt.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(Platform_channels_gKt.wrapResult((MedalliaError) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$14$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            medalliaDigitalNativeBindingApi.updateCustomLocale((String) ((List) obj).get(0), new b(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$14$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(Platform_channels_gKt.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(Platform_channels_gKt.wrapResult((MedalliaError) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                medalliaDigitalNativeBindingApi.setUserId((String) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$16$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.setFormMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$17$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.resetFormMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$18$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.setInterceptMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$19$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.resetInterceptMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            medalliaDigitalNativeBindingApi.handleNotification((String) obj2, new f(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(Platform_channels_gKt.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(Platform_channels_gKt.wrapResult((MedalliaError) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$20$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.setFeedbackMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$21$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.resetFeedbackMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$22$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.setCustomInterceptMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$23$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.setTouchEventMixin();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Any");
            try {
                medalliaDigitalNativeBindingApi.setCustomParameter(str, obj3);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            try {
                medalliaDigitalNativeBindingApi.setCustomParameters((Map) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.enableIntercept();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.disableIntercept();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                medalliaDigitalNativeBindingApi.setLogLevel((String) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                medalliaDigitalNativeBindingApi.stopSDK(((Boolean) obj2).booleanValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi, Object obj, BasicMessageChannel.Reply reply) {
            List listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                medalliaDigitalNativeBindingApi.revertStopSDK();
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = Platform_channels_gKt.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return codec$delegate.getValue();
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable MedalliaDigitalNativeBindingApi medalliaDigitalNativeBindingApi) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, medalliaDigitalNativeBindingApi, null, 4, null);
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable final MedalliaDigitalNativeBindingApi api, @NotNull String messageChannelSuffix) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.sdkInit", strConcat), getCodec());
            if (api != null) {
                final int i10 = 6;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.showForm", strConcat), getCodec());
            if (api != null) {
                final int i11 = 2;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.handleNotification", strConcat), getCodec());
            if (api != null) {
                final int i12 = 4;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setCustomParameter", strConcat), getCodec());
            if (api != null) {
                final int i13 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setCustomParameters", strConcat), getCodec());
            if (api != null) {
                final int i14 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.enableIntercept", strConcat), getCodec());
            if (api != null) {
                final int i15 = 5;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.disableIntercept", strConcat), getCodec());
            if (api != null) {
                final int i16 = 4;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setLogLevel", strConcat), getCodec());
            if (api != null) {
                final int i17 = 5;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.stopSDK", strConcat), getCodec());
            if (api != null) {
                final int i18 = 6;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.revertStopSDK", strConcat), getCodec());
            if (api != null) {
                final int i19 = 5;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.customInterceptTrigger", strConcat), getCodec());
            if (api != null) {
                final int i20 = 6;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i20) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setCustomAppearance", strConcat), getCodec());
            if (api != null) {
                final int i21 = 7;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i21) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setDebugForm", strConcat), getCodec());
            if (api != null) {
                final int i22 = 7;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i22) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.closeEngagement", strConcat), getCodec());
            if (api != null) {
                final int i23 = 7;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i23) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.updateCustomLocale", strConcat), getCodec());
            if (api != null) {
                final int i24 = 0;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i24) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setUserId", strConcat), getCodec());
            if (api != null) {
                final int i25 = 0;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i25) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setFormMixin", strConcat), getCodec());
            if (api != null) {
                final int i26 = 0;
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i26) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.resetFormMixin", strConcat), getCodec());
            if (api != null) {
                final int i27 = 1;
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i27) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setInterceptMixin", strConcat), getCodec());
            if (api != null) {
                final int i28 = 1;
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i28) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.resetInterceptMixin", strConcat), getCodec());
            if (api != null) {
                final int i29 = 1;
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i29) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setFeedbackMixin", strConcat), getCodec());
            if (api != null) {
                final int i30 = 2;
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.d
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i30) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.resetFeedbackMixin", strConcat), getCodec());
            if (api != null) {
                final int i31 = 2;
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i31) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setCustomInterceptMixin", strConcat), getCodec());
            if (api != null) {
                final int i32 = 3;
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.c
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i32) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaDigitalNativeBindingApi.setTouchEventMixin", strConcat), getCodec());
            if (api == null) {
                basicMessageChannel24.setMessageHandler(null);
            } else {
                final int i33 = 3;
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.medallia.digital.medallia_digital.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i33) {
                            case 0:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 4:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MedalliaDigitalNativeBindingApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void closeEngagement(@NotNull Function1<? super Result<MedalliaError>, Unit> callback);

    void customInterceptTrigger(@NotNull String engagementId, @NotNull String actionType, @NotNull Function1<? super Result<MedalliaError>, Unit> callback);

    void disableIntercept();

    void enableIntercept();

    void handleNotification(@NotNull String id2, @NotNull Function1<? super Result<MedalliaError>, Unit> callback);

    void resetFeedbackMixin();

    void resetFormMixin();

    void resetInterceptMixin();

    void revertStopSDK();

    void sdkInit(@NotNull String token, @NotNull Function1<? super Result<MedalliaError>, Unit> callback);

    void setCustomAppearance(@NotNull String appearanceMode);

    void setCustomInterceptMixin();

    void setCustomParameter(@NotNull String name, @NotNull Object value);

    void setCustomParameters(@NotNull Map<String, ? extends Object> parameters);

    void setDebugForm(boolean debug);

    void setFeedbackMixin();

    void setFormMixin();

    void setInterceptMixin();

    void setLogLevel(@NotNull String logLevel);

    void setTouchEventMixin();

    void setUserId(@NotNull String userId);

    void showForm(@NotNull String id2, @NotNull Function1<? super Result<MedalliaError>, Unit> callback);

    void stopSDK(boolean clearData);

    void updateCustomLocale(@Nullable String locale, @NotNull Function1<? super Result<MedalliaError>, Unit> callback);
}
