package io.flutter.plugins.sharedpreferences;

import B.l;
import android.util.Log;
import androidx.annotation.NonNull;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Messages {

    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(@NonNull String str, String str2, Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    public static class PigeonCodec extends StandardMessageCodec {
        public static final PigeonCodec INSTANCE = new PigeonCodec();

        private PigeonCodec() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public Object readValueOfType(byte b10, @NonNull ByteBuffer byteBuffer) {
            return super.readValueOfType(b10, byteBuffer);
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public void writeValue(@NonNull ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            super.writeValue(byteArrayOutputStream, obj);
        }
    }

    public interface SharedPreferencesApi {
        @NonNull
        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$0(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, sharedPreferencesApi.remove((String) ((ArrayList) obj).get(0)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$1(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.setBool((String) arrayList2.get(0), (Boolean) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$2(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.setString((String) arrayList2.get(0), (String) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$3(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.setInt((String) arrayList2.get(0), (Long) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$4(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.setDouble((String) arrayList2.get(0), (Double) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$5(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.setEncodedStringList((String) arrayList2.get(0), (String) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$6(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.setDeprecatedStringList((String) arrayList2.get(0), (List) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$7(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.clear((String) arrayList2.get(0), (List) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$8(SharedPreferencesApi sharedPreferencesApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) obj;
            try {
                arrayList.add(0, sharedPreferencesApi.getAll((String) arrayList2.get(0), (List) arrayList2.get(1)));
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static void setUp(@NonNull BinaryMessenger binaryMessenger, SharedPreferencesApi sharedPreferencesApi) {
            setUp(binaryMessenger, "", sharedPreferencesApi);
        }

        static void setUp(@NonNull BinaryMessenger binaryMessenger, @NonNull String str, final SharedPreferencesApi sharedPreferencesApi) {
            String strConcat = str.isEmpty() ? "" : ".".concat(str);
            BinaryMessenger.TaskQueue taskQueueMakeBackgroundTaskQueue = binaryMessenger.makeBackgroundTaskQueue();
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i10 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29064b;

                    {
                        this.f29064b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$0(this.f29064b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$3(this.f29064b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$6(this.f29064b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i11 = 0;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.b

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29066b;

                    {
                        this.f29066b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$1(this.f29066b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$4(this.f29066b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$7(this.f29066b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i12 = 0;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.c

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29068b;

                    {
                        this.f29068b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$2(this.f29068b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$5(this.f29068b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$8(this.f29068b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i13 = 1;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29064b;

                    {
                        this.f29064b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$0(this.f29064b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$3(this.f29064b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$6(this.f29064b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i14 = 1;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.b

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29066b;

                    {
                        this.f29066b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$1(this.f29066b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$4(this.f29066b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$7(this.f29066b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i15 = 1;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.c

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29068b;

                    {
                        this.f29068b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$2(this.f29068b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$5(this.f29068b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$8(this.f29068b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i16 = 2;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29064b;

                    {
                        this.f29064b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$0(this.f29064b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$3(this.f29064b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$6(this.f29064b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi != null) {
                final int i17 = 2;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.b

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29066b;

                    {
                        this.f29066b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$1(this.f29066b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$4(this.f29066b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$7(this.f29066b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", strConcat), getCodec(), taskQueueMakeBackgroundTaskQueue);
            if (sharedPreferencesApi == null) {
                basicMessageChannel9.setMessageHandler(null);
            } else {
                final int i18 = 2;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler(sharedPreferencesApi) { // from class: io.flutter.plugins.sharedpreferences.c

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.SharedPreferencesApi f29068b;

                    {
                        this.f29068b = sharedPreferencesApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                Messages.SharedPreferencesApi.lambda$setUp$2(this.f29068b, obj, reply);
                                break;
                            case 1:
                                Messages.SharedPreferencesApi.lambda$setUp$5(this.f29068b, obj, reply);
                                break;
                            default:
                                Messages.SharedPreferencesApi.lambda$setUp$8(this.f29068b, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        @NonNull
        Boolean clear(@NonNull String str, List<String> list);

        @NonNull
        Map<String, Object> getAll(@NonNull String str, List<String> list);

        @NonNull
        Boolean remove(@NonNull String str);

        @NonNull
        Boolean setBool(@NonNull String str, @NonNull Boolean bool);

        @NonNull
        Boolean setDeprecatedStringList(@NonNull String str, @NonNull List<String> list);

        @NonNull
        Boolean setDouble(@NonNull String str, @NonNull Double d10);

        @NonNull
        Boolean setEncodedStringList(@NonNull String str, @NonNull String str2);

        @NonNull
        Boolean setInt(@NonNull String str, @NonNull Long l9);

        @NonNull
        Boolean setString(@NonNull String str, @NonNull String str2);
    }

    @NonNull
    public static ArrayList<Object> wrapError(@NonNull Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }
}
