package io.flutter.plugins.imagepicker;

import F4.i;
import F4.j;
import F4.p;
import X2.AbstractC0317s;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.imagepicker.ImagePickerApi;
import java.util.List;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface ImagePickerApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final F4.d codec$delegate = AbstractC0317s.b(new com.google.firebase.crashlytics.internal.concurrency.b(7));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, ImagePickerApi imagePickerApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, imagePickerApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$lambda$10(ImagePickerApi imagePickerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            l.f(reply, "reply");
            try {
                wrapError = G4.l.e(imagePickerApi.retrieveLostResults());
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(ImagePickerApi imagePickerApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
            Object obj4 = list.get(2);
            l.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
            imagePickerApi.pickImages((SourceSpecification) obj2, (ImageSelectionOptions) obj3, (GeneralOptions) obj4, new a(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$3$lambda$2$lambda$1(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof i) {
                    obj = null;
                }
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult((List) obj));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(ImagePickerApi imagePickerApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
            Object obj4 = list.get(2);
            l.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
            imagePickerApi.pickVideos((SourceSpecification) obj2, (VideoSelectionOptions) obj3, (GeneralOptions) obj4, new a(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$6$lambda$5$lambda$4(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof i) {
                    obj = null;
                }
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult((List) obj));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$lambda$8(ImagePickerApi imagePickerApi, Object obj, BasicMessageChannel.Reply reply) {
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
            imagePickerApi.pickMedia((MediaSelectionOptions) obj2, (GeneralOptions) obj3, new a(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$9$lambda$8$lambda$7(BasicMessageChannel.Reply reply, j jVar) {
            Throwable a3 = j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof i) {
                    obj = null;
                }
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult((List) obj));
            }
            return p.f1660a;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, ImagePickerApi imagePickerApi) {
            l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, imagePickerApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, final ImagePickerApi imagePickerApi, String messageChannelSuffix) {
            l.f(binaryMessenger, "binaryMessenger");
            l.f(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            BinaryMessenger.TaskQueue makeBackgroundTaskQueue = binaryMessenger.makeBackgroundTaskQueue();
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", concat), getCodec(), makeBackgroundTaskQueue);
            if (imagePickerApi != null) {
                final int i5 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.imagepicker.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                ImagePickerApi.Companion.setUp$lambda$3$lambda$2(imagePickerApi, obj, reply);
                                break;
                            case 1:
                                ImagePickerApi.Companion.setUp$lambda$6$lambda$5(imagePickerApi, obj, reply);
                                break;
                            case 2:
                                ImagePickerApi.Companion.setUp$lambda$9$lambda$8(imagePickerApi, obj, reply);
                                break;
                            default:
                                ImagePickerApi.Companion.setUp$lambda$11$lambda$10(imagePickerApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", concat), getCodec(), makeBackgroundTaskQueue);
            if (imagePickerApi != null) {
                final int i6 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.imagepicker.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                ImagePickerApi.Companion.setUp$lambda$3$lambda$2(imagePickerApi, obj, reply);
                                break;
                            case 1:
                                ImagePickerApi.Companion.setUp$lambda$6$lambda$5(imagePickerApi, obj, reply);
                                break;
                            case 2:
                                ImagePickerApi.Companion.setUp$lambda$9$lambda$8(imagePickerApi, obj, reply);
                                break;
                            default:
                                ImagePickerApi.Companion.setUp$lambda$11$lambda$10(imagePickerApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", concat), getCodec());
            if (imagePickerApi != null) {
                final int i7 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.imagepicker.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i7) {
                            case 0:
                                ImagePickerApi.Companion.setUp$lambda$3$lambda$2(imagePickerApi, obj, reply);
                                break;
                            case 1:
                                ImagePickerApi.Companion.setUp$lambda$6$lambda$5(imagePickerApi, obj, reply);
                                break;
                            case 2:
                                ImagePickerApi.Companion.setUp$lambda$9$lambda$8(imagePickerApi, obj, reply);
                                break;
                            default:
                                ImagePickerApi.Companion.setUp$lambda$11$lambda$10(imagePickerApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", concat), getCodec(), makeBackgroundTaskQueue);
            if (imagePickerApi == null) {
                basicMessageChannel4.setMessageHandler(null);
            } else {
                final int i8 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.imagepicker.b
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i8) {
                            case 0:
                                ImagePickerApi.Companion.setUp$lambda$3$lambda$2(imagePickerApi, obj, reply);
                                break;
                            case 1:
                                ImagePickerApi.Companion.setUp$lambda$6$lambda$5(imagePickerApi, obj, reply);
                                break;
                            case 2:
                                ImagePickerApi.Companion.setUp$lambda$9$lambda$8(imagePickerApi, obj, reply);
                                break;
                            default:
                                ImagePickerApi.Companion.setUp$lambda$11$lambda$10(imagePickerApi, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void pickImages(SourceSpecification sourceSpecification, ImageSelectionOptions imageSelectionOptions, GeneralOptions generalOptions, R4.l lVar);

    void pickMedia(MediaSelectionOptions mediaSelectionOptions, GeneralOptions generalOptions, R4.l lVar);

    void pickVideos(SourceSpecification sourceSpecification, VideoSelectionOptions videoSelectionOptions, GeneralOptions generalOptions, R4.l lVar);

    CacheRetrievalResult retrieveLostResults();
}
