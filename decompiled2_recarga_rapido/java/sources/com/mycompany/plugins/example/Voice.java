package com.mycompany.plugins.example;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.facebook.AuthenticationTokenClaims;
import com.getcapacitor.Bridge$$ExternalSyntheticApiModelOutline0;
import com.google.common.net.HttpHeaders;
import com.twilio.audioswitch.AudioSwitch;
import com.twilio.voice.Call;
import com.twilio.voice.CallException;
import com.twilio.voice.ConnectOptions;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public class Voice {
    public static Call activeCall;
    public static AudioSwitch audioSwitch;
    private static MediaPlayer disconnectedSound;
    private static MediaPlayer keyPressSoundPlayer;
    private static OnCallQualityWarningsChangedListener onCallQualityWarningsChangedListener;
    private static OnConnectFailureListener onConnectFailureListener;
    private static OnConnectedListener onConnectedListener;
    private static OnDisconnectedListener onDisconnectedListener;
    private static OnReconnectedListener onReconnectedListener;
    private static OnReconnectingListener onReconnectingListener;
    private static OnRingingListener onRingingListener;
    private static Sensor proximitySensor;
    private static SensorEventListener proximitySensorListener;
    private static MediaPlayer reconnectingSound;
    private static String reportActivityUrlParam;
    private static SensorManager sensorManager;
    private static PowerManager.WakeLock wakeLock;
    private static Handler reconnectingHandler = new Handler();
    private static Handler handler = new Handler(Looper.getMainLooper());
    private static Runnable runnableCode = new Runnable() { // from class: com.mycompany.plugins.example.Voice.1
        @Override // java.lang.Runnable
        public void run() {
            if (Voice.reportActivityUrlParam != null) {
                Voice.sendAjaxRequestToServer(Voice.reportActivityUrlParam);
            }
            Voice.handler.postDelayed(this, 5000L);
        }
    };
    private static ExecutorService executorService = Executors.newSingleThreadExecutor();

    /* loaded from: classes3.dex */
    public interface OnCallQualityWarningsChangedListener {
        void onCallQualityWarningsChanged();
    }

    /* loaded from: classes3.dex */
    public interface OnConnectFailureListener {
        void onConnectFailure();
    }

    /* loaded from: classes3.dex */
    public interface OnConnectedListener {
        void onConnected();
    }

    /* loaded from: classes3.dex */
    public interface OnDisconnectedListener {
        void onDisconnected();
    }

    /* loaded from: classes3.dex */
    public interface OnReconnectedListener {
        void onReconnected();
    }

    /* loaded from: classes3.dex */
    public interface OnReconnectingListener {
        void onReconnecting();
    }

    /* loaded from: classes3.dex */
    public interface OnRingingListener {
        void onRinging();
    }

    public static void startPeriodicTask() {
        handler.post(runnableCode);
    }

    public static void stopPeriodicTask() {
        handler.removeCallbacks(runnableCode);
    }

    public static void sendAjaxRequestToServer(final String str) {
        executorService.execute(new Runnable() { // from class: com.mycompany.plugins.example.Voice.2
            /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                HttpURLConnection httpURLConnection;
                Throwable th;
                IOException e;
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        try {
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setReadTimeout(5000);
                            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, com.twilio.voice.Constants.APP_JSON_PAYLOAD_TYPE);
                            httpURLConnection.getResponseCode();
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (httpURLConnection == null) {
                                return;
                            }
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    httpURLConnection = null;
                    e = e3;
                } catch (Throwable th3) {
                    httpURLConnection = null;
                    th = th3;
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
                httpURLConnection.disconnect();
            }
        });
    }

    public static void initProximitySensor(Context context) {
        wakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(32, "MyApp::MyWakelockTag");
        SensorManager sensorManager2 = (SensorManager) context.getSystemService("sensor");
        sensorManager = sensorManager2;
        proximitySensor = sensorManager2.getDefaultSensor(8);
        SensorEventListener sensorEventListener = new SensorEventListener() { // from class: com.mycompany.plugins.example.Voice.3
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int i) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent sensorEvent) {
                if (sensorEvent.values[0] < Voice.proximitySensor.getMaximumRange()) {
                    if (Voice.wakeLock.isHeld()) {
                        return;
                    }
                    Voice.wakeLock.acquire(AuthenticationTokenClaims.MAX_TIME_SINCE_TOKEN_ISSUED);
                } else if (Voice.wakeLock.isHeld()) {
                    Voice.wakeLock.release();
                }
            }
        };
        proximitySensorListener = sensorEventListener;
        sensorManager.registerListener(sensorEventListener, proximitySensor, 3);
    }

    public static void cleanupProximitySensor() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager2 = sensorManager;
        if (sensorManager2 != null && (sensorEventListener = proximitySensorListener) != null) {
            sensorManager2.unregisterListener(sensorEventListener);
        }
        PowerManager.WakeLock wakeLock2 = wakeLock;
        if (wakeLock2 == null || !wakeLock2.isHeld()) {
            return;
        }
        wakeLock.release();
    }

    public static void setOnRingingListener(OnRingingListener onRingingListener2) {
        onRingingListener = onRingingListener2;
    }

    public static void setOnConnectFailureListener(OnConnectFailureListener onConnectFailureListener2) {
        onConnectFailureListener = onConnectFailureListener2;
    }

    public static void setOnConnectedListener(OnConnectedListener onConnectedListener2) {
        onConnectedListener = onConnectedListener2;
    }

    public static void setOnReconnectingListener(OnReconnectingListener onReconnectingListener2) {
        onReconnectingListener = onReconnectingListener2;
    }

    public static void setOnReconnectedListener(OnReconnectedListener onReconnectedListener2) {
        onReconnectedListener = onReconnectedListener2;
    }

    public static void setOnDisconnectedListener(OnDisconnectedListener onDisconnectedListener2) {
        onDisconnectedListener = onDisconnectedListener2;
    }

    public static void setOnCallQualityWarningsChangedListener(OnCallQualityWarningsChangedListener onCallQualityWarningsChangedListener2) {
        onCallQualityWarningsChangedListener = onCallQualityWarningsChangedListener2;
    }

    public static void call(Context context, String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        callListener(context);
        hashMap.put("to", str2);
        hashMap.put("from", str);
        ConnectOptions build = new ConnectOptions.Builder(str3).params(hashMap).build();
        reportActivityUrlParam = str4;
        activeCall = com.twilio.voice.Voice.connect(context, build, callListener(context));
        if (Build.VERSION.SDK_INT >= 26) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0) {
                try {
                    ContextCompat.startForegroundService(context, new Intent(context.getApplicationContext(), (Class<?>) CallForegroundService.class));
                } catch (SecurityException e) {
                    Log.e("Voice", "startForegroundService denied", e);
                }
            } else {
                Log.w("Voice", "RECORD_AUDIO not granted; skipping foreground service");
            }
        }
        reconnectingSound = MediaPlayer.create(context, R.raw.reconnecting);
        disconnectedSound = MediaPlayer.create(context, R.raw.disconnected);
        reconnectingSound.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mycompany.plugins.example.Voice.4
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                Voice.reconnectingHandler.postDelayed(new Runnable() { // from class: com.mycompany.plugins.example.Voice.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Voice.reconnectingSound != null) {
                            Voice.reconnectingSound.start();
                        }
                    }
                }, 5000L);
            }
        });
        AudioSwitch audioSwitch2 = new AudioSwitch(context);
        audioSwitch = audioSwitch2;
        audioSwitch2.start(new Function2() { // from class: com.mycompany.plugins.example.Voice$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        });
    }

    public static void cancel(Context context) {
        disconnectCall(context);
    }

    public static void disconnectCall(Context context) {
        MediaPlayer mediaPlayer = reconnectingSound;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            reconnectingSound = null;
        }
        MediaPlayer mediaPlayer2 = disconnectedSound;
        if (mediaPlayer2 != null) {
            mediaPlayer2.start();
            disconnectedSound = null;
        }
        Call call = activeCall;
        if (call != null) {
            call.disconnect();
            activeCall = null;
        }
        audioSwitch.deactivate();
        cleanupProximitySensor();
        if (Build.VERSION.SDK_INT >= 26) {
            context.stopService(new Intent(context.getApplicationContext(), (Class<?>) CallForegroundService.class));
        }
        ((NotificationManager) context.getSystemService("notification")).cancel(1);
    }

    public static void microphone(Context context) {
        if (activeCall != null) {
            activeCall.mute(!r1.isMuted());
        }
    }

    public static void speaker(Context context) {
        AudioSwitch audioSwitch2 = audioSwitch;
        if (audioSwitch2 != null) {
            audioSwitch.selectDevice(audioSwitch2.getAvailableAudioDevices().get(1));
        }
    }

    public static void earpiece(Context context) {
        AudioSwitch audioSwitch2 = audioSwitch;
        if (audioSwitch2 != null) {
            audioSwitch.selectDevice(audioSwitch2.getAvailableAudioDevices().get(0));
        }
    }

    public static void sendDigit(Context context, String str) {
        Call call = activeCall;
        if (call != null) {
            call.sendDigits(str);
            MediaPlayer mediaPlayer = keyPressSoundPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            MediaPlayer create = MediaPlayer.create(context, R.raw.senddigit);
            keyPressSoundPlayer = create;
            if (create != null) {
                create.start();
            }
        }
    }

    private static Call.Listener callListener(final Context context) {
        return new Call.Listener() { // from class: com.mycompany.plugins.example.Voice.5
            @Override // com.twilio.voice.Call.Listener
            public void onRinging(Call call) {
                if (Voice.onRingingListener != null) {
                    Voice.onRingingListener.onRinging();
                }
            }

            @Override // com.twilio.voice.Call.Listener
            public void onConnectFailure(Call call, CallException callException) {
                if (Voice.onConnectFailureListener != null) {
                    Voice.onConnectFailureListener.onConnectFailure();
                }
            }

            @Override // com.twilio.voice.Call.Listener
            public void onConnected(Call call) {
                Voice.activeCall = call;
                Voice.audioSwitch.activate();
                Voice.initProximitySensor(context);
                if (Voice.onConnectedListener != null) {
                    Voice.onConnectedListener.onConnected();
                }
            }

            @Override // com.twilio.voice.Call.Listener
            public void onReconnecting(Call call, CallException callException) {
                if (Voice.onReconnectingListener != null) {
                    Voice.onReconnectingListener.onReconnecting();
                }
                if (Voice.reconnectingSound != null) {
                    Voice.reconnectingSound.start();
                }
            }

            @Override // com.twilio.voice.Call.Listener
            public void onReconnected(Call call) {
                if (Voice.onReconnectedListener != null) {
                    Voice.onReconnectedListener.onReconnected();
                }
                if (Voice.reconnectingSound != null) {
                    Voice.reconnectingSound.pause();
                    Voice.reconnectingSound = null;
                }
            }

            @Override // com.twilio.voice.Call.Listener
            public void onDisconnected(Call call, CallException callException) {
                Voice.disconnectCall(context);
                if (Voice.onDisconnectedListener != null) {
                    Voice.onDisconnectedListener.onDisconnected();
                }
            }

            @Override // com.twilio.voice.Call.Listener
            public void onCallQualityWarningsChanged(Call call, Set<Call.CallQualityWarning> set, Set<Call.CallQualityWarning> set2) {
                if (set2.size() > 1) {
                    HashSet hashSet = new HashSet(set);
                    set.removeAll(set2);
                    hashSet.retainAll(set2);
                    set2.removeAll(hashSet);
                    if (Voice.onCallQualityWarningsChangedListener != null) {
                        Voice.onCallQualityWarningsChangedListener.onCallQualityWarningsChanged();
                    }
                }
            }
        };
    }

    /* loaded from: classes3.dex */
    public static class CallForegroundService extends Service {
        private static final String CHANNEL_ID = "CallChannel";
        private static final int NOTIFICATION_ID = 1;
        private static final String TAG = "CallForegroundService";

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
            Voice.startPeriodicTask();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            createNotificationChannel();
            if (Build.VERSION.SDK_INT >= 26) {
                Notification buildForegroundNotification = buildForegroundNotification();
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        startForeground(1, buildForegroundNotification, 128);
                    } else {
                        startForeground(1, buildForegroundNotification);
                    }
                } catch (SecurityException e) {
                    Log.e(TAG, "startForeground denied; stopping service", e);
                    stopSelf();
                    return 2;
                }
            }
            return 1;
        }

        @Override // android.app.Service
        public void onTaskRemoved(Intent intent) {
            super.onTaskRemoved(intent);
            Voice.disconnectCall(getApplicationContext());
            stopSelf();
        }

        @Override // android.app.Service
        public void onDestroy() {
            super.onDestroy();
            Voice.stopPeriodicTask();
            stopForeground(true);
            ((NotificationManager) getSystemService("notification")).cancel(1);
        }

        private void createNotificationChannel() {
            if (Build.VERSION.SDK_INT >= 26) {
                ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(Bridge$$ExternalSyntheticApiModelOutline0.m(CHANNEL_ID, "Call Service", 3));
            }
        }

        private Notification buildForegroundNotification() {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(335544320);
            return new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("Call in progress").setSmallIcon(android.R.drawable.ic_menu_call).setContentIntent(PendingIntent.getActivity(this, 0, intent, 201326592)).setPriority(1).setCategory(NotificationCompat.CATEGORY_CALL).build();
        }
    }
}
