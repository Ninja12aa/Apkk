package p097g2;

import F.E;
import F6.m;
import android.annotation.TargetApi;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.AppsFlyerProperties;
import com.csdcorp.speech_to_text.ListenMode;
import com.csdcorp.speech_to_text.ResultType;
import com.google.firebase.crashlytics.internal.common.A;
import com.huawei.hms.android.SystemUtils;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p009a9.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p183l7.i;
import p238p0.C3144a;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0011\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010E\u001a\u00020F2\b\b\u0001\u0010G\u001a\u00020HH\u0016J\u0018\u0010E\u001a\u00020F2\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020KH\u0002J\u0012\u0010L\u001a\u00020F2\b\b\u0001\u0010M\u001a\u00020HH\u0016J\b\u0010N\u001a\u00020FH\u0016J\u0010\u0010O\u001a\u00020F2\u0006\u0010M\u001a\u00020PH\u0016J\u0010\u0010Q\u001a\u00020F2\u0006\u0010M\u001a\u00020PH\u0016J\b\u0010R\u001a\u00020FH\u0016J\u001c\u0010S\u001a\u00020F2\b\b\u0001\u0010T\u001a\u00020U2\b\b\u0001\u0010V\u001a\u00020\u001bH\u0016J\u0010\u0010W\u001a\u00020F2\u0006\u0010X\u001a\u00020\u001bH\u0002J\u0010\u0010Y\u001a\u00020F2\u0006\u0010X\u001a\u00020\u001bH\u0002J\b\u0010Z\u001a\u00020\u0017H\u0002J\b\u0010[\u001a\u00020\u0017H\u0002J\b\u0010\\\u001a\u00020\u0017H\u0002J\b\u0010]\u001a\u00020\u0017H\u0002J?\u0010^\u001a\u00020F2\u0006\u0010X\u001a\u00020\u001b2\u0006\u0010_\u001a\u00020\u00152\u0006\u0010`\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\r2\u0006\u0010b\u001a\u00020\u00172\b\u0010c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010dJ\b\u0010e\u001a\u00020FH\u0002J\u0010\u0010f\u001a\u00020F2\u0006\u0010X\u001a\u00020\u001bH\u0002J\u0010\u0010g\u001a\u00020F2\u0006\u0010X\u001a\u00020\u001bH\u0002J\u0010\u0010h\u001a\u00020F2\u0006\u0010X\u001a\u00020\u001bH\u0002J\u0010\u0010i\u001a\u00020F2\u0006\u0010j\u001a\u00020\u0017H\u0002J\b\u0010k\u001a\u00020FH\u0002J\u001a\u0010l\u001a\u00020F2\b\u0010m\u001a\u0004\u0018\u00010n2\u0006\u0010o\u001a\u00020\u0017H\u0002J\u0010\u0010p\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u0017H\u0002J\u0012\u0010q\u001a\u00020F2\b\u0010r\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010s\u001a\u00020FH\u0002J\b\u0010t\u001a\u00020FH\u0002J\u000e\u0010u\u001a\u0004\u0018\u00010v*\u00020\tH\u0002J'\u0010w\u001a\u00020F2\u0006\u0010b\u001a\u00020\u00172\u0006\u0010x\u001a\u0002052\b\u0010c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010yJ7\u0010z\u001a\u00020F2\u0006\u0010_\u001a\u00020\u00152\u0006\u0010`\u001a\u00020\u00172\u0006\u0010x\u001a\u0002052\u0006\u0010b\u001a\u00020\u00172\b\u0010c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010{J\b\u0010|\u001a\u00020FH\u0002J1\u0010}\u001a\u00020\u00172\u0006\u0010~\u001a\u00020\r2\u000f\u0010\u007f\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00150\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0003\u0010\u0083\u0001J\u0014\u0010\u0084\u0001\u001a\u00020F2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010nH\u0016J\u0014\u0010\u0086\u0001\u001a\u00020F2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010nH\u0016J\t\u0010\u0087\u0001\u001a\u00020FH\u0016J\t\u0010\u0088\u0001\u001a\u00020FH\u0016J\u0012\u0010\u0089\u0001\u001a\u00020F2\u0007\u0010\u008a\u0001\u001a\u00020\rH\u0016J\u0012\u0010\u008b\u0001\u001a\u00020F2\u0007\u0010\u008c\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u008d\u0001\u001a\u00020F2\u0007\u0010\u008e\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u008f\u0001\u001a\u00020F2\u0007\u0010\u0090\u0001\u001a\u00020<H\u0016J\u0014\u0010\u0091\u0001\u001a\u00020F2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010nH\u0016J\u0015\u0010\u0093\u0001\u001a\u00020F2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016J\u001d\u0010\u0095\u0001\u001a\u00020F2\u0007\u0010\u0092\u0001\u001a\u00020\r2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010nH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010,\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u00107R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0097\u0001"}, d2 = {"Lcom/csdcorp/speech_to_text/SpeechToTextPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Landroid/speech/RecognitionListener;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "pluginContext", "Landroid/content/Context;", AppsFlyerProperties.CHANNEL, "Lio/flutter/plugin/common/MethodChannel;", "minSdkForSpeechSupport", "", "brokenStopSdk", "minSdkForOnDeviceSpeechSupport", "speechToTextPermissionCode", "missingConfidence", "", "speechThresholdRms", "logTag", "", "recognizerStops", "", "currentActivity", "Landroid/app/Activity;", "activeResult", "Lio/flutter/plugin/common/MethodChannel$Result;", "initializedSuccessfully", "permissionToRecordAudio", "listening", "debugLogging", "alwaysUseStop", "intentLookup", "noBluetoothOpt", "bluetoothDisabled", "resultSent", "lastOnDevice", "speechRecognizer", "Landroid/speech/SpeechRecognizer;", "recognizerIntent", "Landroid/content/Intent;", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "pairedDevices", "", "Landroid/bluetooth/BluetoothDevice;", "activeBluetooth", "bluetoothHeadset", "Landroid/bluetooth/BluetoothHeadset;", "previousRecognizerLang", "previousPartialResults", "previousListenMode", "Lcom/csdcorp/speech_to_text/ListenMode;", "previousPauseFor", "Ljava/lang/Integer;", "lastFinalTime", "", "speechStartTime", "minRms", "", "maxRms", "handler", "Landroid/os/Handler;", "defaultLanguageTag", "timer", "Ljava/util/Timer;", "timerTask", "Ljava/util/TimerTask;", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "applicationContext", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "onDetachedFromEngine", "binding", "onDetachedFromActivity", "onReattachedToActivityForConfigChanges", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToActivity", "onDetachedFromActivityForConfigChanges", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "rawrResult", "hasPermission", "result", "initialize", "sdkVersionTooLow", "isNotInitialized", "isListening", "isNotListening", "startListening", "languageTag", "partialResults", "listenModeIndex", "onDevice", "pauseFor", "(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;ZIZLjava/lang/Integer;)V", "optionallyStartBluetooth", "stopListening", "cancelListening", "locales", "notifyListening", "isRecording", "optionallyStopBluetooth", "updateResults", "speechBundle", "Landroid/os/Bundle;", "isFinal", "isDuplicateFinal", "initializeIfPermitted", "context", "completeInitialize", "setupBluetooth", "findComponentName", "Landroid/content/ComponentName;", "createRecognizer", "listenMode", "(ZLcom/csdcorp/speech_to_text/ListenMode;Ljava/lang/Integer;)V", "setupRecognizerIntent", "(Ljava/lang/String;ZLcom/csdcorp/speech_to_text/ListenMode;ZLjava/lang/Integer;)V", "destroyRecognizer", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)Z", "onPartialResults", "results", "onResults", "onBeginningOfSpeech", "onEndOfSpeech", "onError", "errorCode", "debugLog", "msg", "sendError", "errorMsg", "onRmsChanged", "rmsdB", "onReadyForSpeech", "p0", "onBufferReceived", "", "onEvent", "p1", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@TargetApi(8)
public final class g implements MethodChannel.MethodCallHandler, RecognitionListener, PluginRegistry.RequestPermissionsResultListener, FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f27454A;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public final String f27458E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @Nullable
    public Timer f27459F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public a f27460G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Context f27461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public MethodChannel f27462b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Activity f27464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public p097g2.a f27465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f27469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f27471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f27472l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f27474n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f27475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public SpeechRecognizer f27476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public Intent f27477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public BluetoothAdapter f27478r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public Set<BluetoothDevice> f27479s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public BluetoothDevice f27480t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public BluetoothHeadset f27481u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public String f27482v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public Integer f27485y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f27486z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27463c = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f27473m = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f27483w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public ListenMode f27484x = ListenMode.deviceDefault;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f27455B = 1000.0f;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f27456C = -100.0f;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public final Handler f27457D = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: SpeechToTextPlugin.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/csdcorp/speech_to_text/SpeechToTextPlugin$onEndOfSpeech$1$1", "Ljava/util/TimerTask;", "run", "", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TimerTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f27487b = 0;

        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            gVar.f27459F = null;
            gVar.f27457D.post(new c(this, gVar));
        }
    }

    public g() {
        String languageTag = Locale.getDefault().toLanguageTag();
        Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
        this.f27458E = languageTag;
    }

    public final void a(p097g2.a aVar) {
        if (!this.f27466f || !this.f27468h) {
            aVar.success(Boolean.FALSE);
            return;
        }
        c("Cancel listening");
        Handler handler = this.f27457D;
        handler.post(new m(this, 27));
        if (!this.f27463c) {
            handler.postDelayed(new c(this, 0), 50L);
        }
        f(false);
        aVar.success(Boolean.TRUE);
        c("Cancel listening done");
    }

    public final void b() {
        c("completeInitialize");
        if (this.f27467g) {
            c("Testing recognition availability");
            Context context = this.f27461a;
            if (context == null) {
                c("null context during initialization");
                p097g2.a aVar = this.f27465e;
                if (aVar != null) {
                    aVar.success(Boolean.FALSE);
                }
                p097g2.a aVar2 = this.f27465e;
                if (aVar2 != null) {
                    aVar2.error("missingContext", "context unexpectedly null, initialization failed", "");
                }
                this.f27465e = null;
                return;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                if (!SpeechRecognizer.isRecognitionAvailable(context) && !SpeechRecognizer.isOnDeviceRecognitionAvailable(context)) {
                    Log.e("SpeechToTextPlugin", "Speech recognition not available on this device");
                    p097g2.a aVar3 = this.f27465e;
                    if (aVar3 != null) {
                        aVar3.error("recognizerNotAvailable", "Speech recognition not available on this device", "");
                    }
                    this.f27465e = null;
                    return;
                }
            } else if (!SpeechRecognizer.isRecognitionAvailable(context)) {
                Log.e("SpeechToTextPlugin", "Speech recognition not available on this device");
                p097g2.a aVar4 = this.f27465e;
                if (aVar4 != null) {
                    aVar4.error("recognizerNotAvailable", "Speech recognition not available on this device", "");
                }
                this.f27465e = null;
                return;
            }
            if (!this.f27473m) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                this.f27478r = defaultAdapter;
                this.f27479s = defaultAdapter != null ? defaultAdapter.getBondedDevices() : null;
                h hVar = new h(this);
                BluetoothAdapter bluetoothAdapter = this.f27478r;
                if (bluetoothAdapter != null) {
                    bluetoothAdapter.getProfileProxy(this.f27461a, hVar, 1);
                }
            }
        }
        this.f27466f = this.f27467g;
        c("sending result");
        p097g2.a aVar5 = this.f27465e;
        if (aVar5 != null) {
            aVar5.success(Boolean.valueOf(this.f27467g));
        }
        c("leaving complete");
        this.f27465e = null;
    }

    public final void c(String str) {
        if (this.f27469i) {
            Log.d("SpeechToTextPlugin", str);
        }
    }

    public final void d(p097g2.a aVar) {
        this.f27463c = Build.VERSION.SDK_INT != 29 || this.f27470j;
        c("Start initialize");
        if (this.f27465e != null) {
            aVar.error("multipleRequests", "Only one initialize at a time", null);
            return;
        }
        this.f27465e = aVar;
        Context context = this.f27461a;
        if (context == null) {
            b();
            return;
        }
        this.f27467g = p270r0.a.a(context, "android.permission.RECORD_AUDIO") == 0;
        this.f27473m = p270r0.a.a(context, "android.permission.BLUETOOTH_CONNECT") != 0 || this.f27472l;
        c("Checked permission");
        if (this.f27467g) {
            c("has permission, completing");
            b();
        } else {
            Activity activity = this.f27464d;
            if (activity != null) {
                c("Requesting permission");
                String[] strArr = {"android.permission.RECORD_AUDIO"};
                if (!this.f27472l) {
                    Intrinsics.checkNotNullParameter(strArr, "<this>");
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, 2);
                    objArrCopyOf[1] = "android.permission.BLUETOOTH_CONNECT";
                    strArr = (String[]) objArrCopyOf;
                }
                C3144a.e(activity, strArr, 28521);
            } else {
                c("no permission, no activity, completing");
                b();
            }
        }
        c("leaving initializeIfPermitted");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, android.speech.SpeechRecognizer, java.lang.Object] */
    public final void e(p097g2.a aVar) {
        Context context = this.f27461a;
        Intrinsics.c(context);
        boolean z10 = p270r0.a.a(context, "android.permission.RECORD_AUDIO") == 0;
        if (Build.VERSION.SDK_INT < 33 || !z10) {
            Intent voiceDetailsIntent = RecognizerIntent.getVoiceDetailsIntent(this.f27461a);
            if (voiceDetailsIntent == null) {
                voiceDetailsIntent = new Intent("android.speech.action.GET_LANGUAGE_DETAILS");
                voiceDetailsIntent.setPackage("com.google.android.googlequicksearchbox");
            }
            Intent intent = voiceDetailsIntent;
            Context context2 = this.f27461a;
            if (context2 != null) {
                context2.sendOrderedBroadcast(intent, null, new b(aVar, this.f27469i), null, -1, null, null);
                return;
            }
            return;
        }
        Context context3 = this.f27461a;
        Intrinsics.c(context3);
        if (SpeechRecognizer.isOnDeviceRecognitionAvailable(context3)) {
            I i10 = new I();
            Context context4 = this.f27461a;
            Intrinsics.c(context4);
            ?? CreateOnDeviceSpeechRecognizer = SpeechRecognizer.createOnDeviceSpeechRecognizer(context4);
            Intrinsics.checkNotNullExpressionValue(CreateOnDeviceSpeechRecognizer, "createOnDeviceSpeechRecognizer(...)");
            i10.f31220a = CreateOnDeviceSpeechRecognizer;
            Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            SpeechRecognizer speechRecognizer = (SpeechRecognizer) i10.f31220a;
            if (speechRecognizer != null) {
                speechRecognizer.checkRecognitionSupport(intent2, Executors.newSingleThreadExecutor(), new f(aVar, this, i10));
            }
        }
    }

    public final void f(boolean z10) {
        String str;
        if (this.f27468h == z10) {
            return;
        }
        this.f27468h = z10;
        if (z10) {
            str = "listening";
        } else {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            str = "notListening";
        }
        c("Notify status:".concat(str));
        MethodChannel methodChannel = this.f27462b;
        if (methodChannel != null) {
            methodChannel.invokeMethod("notifyStatus", str);
        }
        if (z10) {
            return;
        }
        Timer timer = this.f27459F;
        if (timer != null) {
            timer.cancel();
            this.f27459F = null;
        }
        String str2 = !this.f27474n ? "doneNoResult" : "done";
        c("Notify status:".concat(str2));
        if (!this.f27473m) {
            BluetoothDevice bluetoothDevice = this.f27480t;
            BluetoothHeadset bluetoothHeadset = this.f27481u;
            if (bluetoothDevice != null && bluetoothHeadset != null) {
                c("Stopping bluetooth voice recognition");
                bluetoothHeadset.stopVoiceRecognition(bluetoothDevice);
                this.f27480t = null;
            }
        }
        MethodChannel methodChannel2 = this.f27462b;
        if (methodChannel2 != null) {
            methodChannel2.invokeMethod("notifyStatus", str2);
        }
    }

    public final void g(final String str, final boolean z10, final ListenMode listenMode, final boolean z11, final Integer num) {
        c("setupRecognizerIntent");
        String str2 = this.f27482v;
        if (str2 != null && str2.equals(str) && z10 == this.f27483w && this.f27484x == listenMode && Intrinsics.a(this.f27485y, num)) {
            return;
        }
        this.f27482v = str;
        this.f27483w = z10;
        this.f27484x = listenMode;
        this.f27485y = num;
        this.f27457D.post(new Runnable() { // from class: g2.e
            @Override // java.lang.Runnable
            public final void run() {
                Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
                g gVar = this.f27445a;
                gVar.c("In RecognizerIntent apply");
                if (listenMode == ListenMode.search) {
                    intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
                } else {
                    intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                }
                gVar.c("put model");
                Context context = gVar.f27461a;
                if (context != null) {
                    intent.putExtra("calling_package", context.getApplicationInfo().packageName);
                }
                gVar.c("put package");
                intent.putExtra("android.speech.extra.PARTIAL_RESULTS", z10);
                gVar.c("put partial");
                String languageTag = Locale.getDefault().toLanguageTag();
                String str3 = str;
                if (!Intrinsics.a(str3, languageTag)) {
                    intent.putExtra("android.speech.extra.LANGUAGE", str3);
                    gVar.c("put languageTag");
                }
                boolean z12 = z11;
                if (z12) {
                    intent.putExtra("android.speech.extra.PREFER_OFFLINE", z12);
                }
                intent.putExtra("android.speech.extra.MAX_RESULTS", 10);
                Integer num2 = num;
                if (num2 != null) {
                    intent.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", num2.intValue());
                }
                gVar.f27477q = intent;
            }
        });
    }

    public final void h(p097g2.a aVar, String str, boolean z10, int i10, boolean z11, Integer num) {
        if (!this.f27466f || this.f27468h) {
            aVar.success(Boolean.FALSE);
            return;
        }
        ListenMode listenMode = ListenMode.values()[i10];
        this.f27474n = false;
        SpeechRecognizer speechRecognizer = this.f27476p;
        Handler handler = this.f27457D;
        if (speechRecognizer == null || z11 != this.f27475o) {
            this.f27475o = z11;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
            this.f27476p = null;
            handler.post(new b(this, z11, 1));
            c("before setup intent");
            g(this.f27458E, true, listenMode, false, num);
            c("after setup intent");
        }
        this.f27455B = 1000.0f;
        this.f27456C = -100.0f;
        c("Start listening");
        if (!this.f27473m) {
            BluetoothAdapter bluetoothAdapter = this.f27478r;
            Set<BluetoothDevice> set = this.f27479s;
            BluetoothHeadset bluetoothHeadset = this.f27481u;
            if (bluetoothAdapter != null && bluetoothHeadset != null && set != null && bluetoothAdapter.isEnabled()) {
                for (BluetoothDevice bluetoothDevice : set) {
                    if (bluetoothHeadset.startVoiceRecognition(bluetoothDevice)) {
                        c("Starting bluetooth voice recognition");
                        this.f27480t = bluetoothDevice;
                        break;
                    }
                }
            }
        }
        g(str, z10, listenMode, z11, num);
        handler.post(new c(this, 1));
        this.f27454A = System.currentTimeMillis();
        f(true);
        aVar.success(Boolean.TRUE);
        c("Start listening done");
    }

    public final void i(p097g2.a aVar) {
        if (!this.f27466f || !this.f27468h) {
            aVar.success(Boolean.FALSE);
            return;
        }
        c("Stop listening");
        Handler handler = this.f27457D;
        handler.post(new E(this, 27));
        if (!this.f27463c) {
            handler.postDelayed(new c(this, 0), 50L);
        }
        f(false);
        aVar.success(Boolean.TRUE);
        c("Stop listening done");
    }

    public final void j(Bundle bundle, boolean z10) throws JSONException {
        ResultType resultType;
        int i10;
        if (z10) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f27486z;
            this.f27486z = System.currentTimeMillis();
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis < 100) {
                c("Discarding duplicate final");
                return;
            }
        }
        ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList("results_recognition") : null;
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            c("Results null or empty");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        int i11 = 0;
        boolean z11 = bundle.getBoolean("final_result", false);
        if (z10) {
            resultType = ResultType.finalResult;
        } else {
            resultType = z11 ? ResultType.intermediate : ResultType.partial;
        }
        Intrinsics.checkNotNullParameter(resultType, "<this>");
        int i12 = i.f27490a[resultType.ordinal()];
        if (i12 != 1) {
            i10 = 2;
            if (i12 == 2) {
                i10 = 1;
            } else if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i10 = 0;
        }
        jSONObject.put("resultType", i10);
        float[] floatArray = bundle.getFloatArray("confidence_scores");
        JSONArray jSONArray = new JSONArray();
        int size = stringArrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("recognizedWords", stringArrayList.get(i11));
                if (floatArray == null || floatArray.length < stringArrayList.size()) {
                    jSONObject2.put("confidence", -1.0d);
                } else {
                    jSONObject2.put("confidence", Float.valueOf(floatArray[i11]));
                }
                jSONArray.put(jSONObject2);
                if (i11 == size) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        jSONObject.put("alternates", jSONArray);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c("Calling results callback");
        this.f27474n = true;
        MethodChannel methodChannel = this.f27462b;
        if (methodChannel != null) {
            methodChannel.invokeMethod("textRecognition", string);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f27464d = binding.getActivity();
        binding.addRequestPermissionsResultListener(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NonNull @NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        this.f27461a = applicationContext;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugin.csdcorp.com/speech_to_text");
        this.f27462b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
        Timer timer = this.f27459F;
        if (timer != null) {
            if (timer != null) {
                timer.cancel();
            }
            this.f27459F = null;
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(@Nullable byte[] p10) {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        this.f27464d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        this.f27464d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull @NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f27461a = null;
        MethodChannel methodChannel = this.f27462b;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f27462b = null;
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
        Integer num = this.f27485y;
        int iIntValue = num != null ? num.intValue() : 1000;
        this.f27460G = new a();
        Timer timer = new Timer();
        a aVar = this.f27460G;
        if (aVar == null) {
            Intrinsics.l("timerTask");
            throw null;
        }
        timer.schedule(aVar, iIntValue);
        this.f27459F = timer;
    }

    @Override // android.speech.RecognitionListener
    public final void onError(int errorCode) throws JSONException {
        String strH;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f27454A;
        int i10 = (7 != errorCode || this.f27456C >= ((float) 9)) ? errorCode : 6;
        c("Error " + errorCode + " after start at " + jCurrentTimeMillis + " " + this.f27455B + " / " + this.f27456C);
        switch (i10) {
            case 1:
                strH = "error_network_timeout";
                break;
            case 2:
                strH = "error_network";
                break;
            case 3:
                strH = "error_audio_error";
                break;
            case 4:
                strH = "error_server";
                break;
            case 5:
                strH = "error_client";
                break;
            case 6:
                strH = "error_speech_timeout";
                break;
            case 7:
                strH = "error_no_match";
                break;
            case 8:
                strH = "error_busy";
                break;
            case 9:
                strH = "error_permission";
                break;
            case 10:
                strH = "error_too_many_requests";
                break;
            case 11:
                strH = "error_server_disconnected";
                break;
            case 12:
                strH = "error_language_not_supported";
                break;
            case 13:
                strH = "error_language_unavailable";
                break;
            default:
                strH = i.h("error_unknown (", errorCode, ")");
                break;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMsg", strH);
        jSONObject.put("permanent", true);
        this.f27457D.post(new A(7, this, jSONObject));
        if (this.f27468h) {
            f(false);
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int p10, @Nullable Bundle p11) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NonNull @NotNull MethodCall call, @NonNull @NotNull MethodChannel.Result rawrResult) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(rawrResult, "rawrResult");
        p097g2.a aVar = new p097g2.a(rawrResult);
        try {
            String str = call.method;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1367724422:
                        if (str.equals("cancel")) {
                            a(aVar);
                            return;
                        }
                        break;
                    case -1198472044:
                        if (str.equals("has_permission")) {
                            c("Start has_permission");
                            Context context = this.f27461a;
                            if (context != null) {
                                aVar.success(Boolean.valueOf(p270r0.a.a(context, "android.permission.RECORD_AUDIO") == 0));
                                return;
                            }
                            return;
                        }
                        break;
                    case -1102508601:
                        if (str.equals("listen")) {
                            String str2 = (String) call.argument("localeId");
                            if (str2 == null) {
                                str2 = this.f27458E;
                            }
                            String strN = n.n(str2, '_', '-');
                            Boolean bool = (Boolean) call.argument("partialResults");
                            if (bool == null) {
                                bool = Boolean.TRUE;
                            }
                            Boolean bool2 = (Boolean) call.argument("onDevice");
                            if (bool2 == null) {
                                bool2 = Boolean.FALSE;
                            }
                            Integer num = (Integer) call.argument("listenMode");
                            if (num == null) {
                                aVar.error("missingOrInvalidArg", "listenMode is required", null);
                                return;
                            } else {
                                h(aVar, strN, bool.booleanValue(), num.intValue(), bool2.booleanValue(), (Integer) call.argument("pauseFor"));
                                return;
                            }
                        }
                        break;
                        break;
                    case 3540994:
                        if (str.equals("stop")) {
                            i(aVar);
                            return;
                        }
                        break;
                    case 338410841:
                        if (str.equals("locales")) {
                            e(aVar);
                            return;
                        }
                        break;
                    case 871091088:
                        if (str.equals("initialize")) {
                            Boolean bool3 = (Boolean) call.argument("debugLogging");
                            if (bool3 != null) {
                                this.f27469i = bool3.booleanValue();
                            }
                            Boolean bool4 = (Boolean) call.argument("alwaysUseStop");
                            if (bool4 != null) {
                                this.f27470j = bool4.equals(Boolean.TRUE);
                            }
                            Boolean bool5 = (Boolean) call.argument("intentLookup");
                            if (bool5 != null) {
                                this.f27471k = bool5.equals(Boolean.TRUE);
                            }
                            Boolean bool6 = (Boolean) call.argument("noBluetooth");
                            if (bool6 != null) {
                                this.f27472l = bool6.equals(Boolean.TRUE);
                            }
                            d(aVar);
                            return;
                        }
                        break;
                }
            }
            aVar.notImplemented();
        } catch (Exception e10) {
            Log.e("SpeechToTextPlugin", "Unexpected exception", e10);
            aVar.error(SystemUtils.UNKNOWN, "Unexpected exception", e10.getLocalizedMessage());
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(@Nullable Bundle results) throws JSONException {
        j(results, false);
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(@Nullable Bundle p10) {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f27464d = binding.getActivity();
        binding.addRequestPermissionsResultListener(this);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode != 28521) {
            return false;
        }
        this.f27467g = grantResults.length != 0 && grantResults[0] == 0;
        this.f27473m = grantResults.length == 0 || grantResults.length == 1 || grantResults[1] != 0 || this.f27472l;
        b();
        return true;
    }

    @Override // android.speech.RecognitionListener
    public final void onResults(@Nullable Bundle results) throws JSONException {
        j(results, true);
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(final float rmsdB) {
        if (rmsdB < this.f27455B) {
            this.f27455B = rmsdB;
        }
        if (rmsdB > this.f27456C) {
            this.f27456C = rmsdB;
        }
        c("rmsDB " + this.f27455B + " / " + this.f27456C);
        this.f27457D.post(new Runnable() { // from class: g2.d
            @Override // java.lang.Runnable
            public final void run() {
                MethodChannel methodChannel = this.f27443a.f27462b;
                if (methodChannel != null) {
                    methodChannel.invokeMethod("soundLevelChange", Float.valueOf(rmsdB));
                }
            }
        });
    }
}
