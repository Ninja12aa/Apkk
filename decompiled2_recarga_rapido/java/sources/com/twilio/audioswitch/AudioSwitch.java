package com.twilio.audioswitch;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Process;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.twilio.audioswitch.AudioDevice;
import com.twilio.audioswitch.android.Logger;
import com.twilio.audioswitch.android.PermissionsCheckStrategy;
import com.twilio.audioswitch.android.ProductionLogger;
import com.twilio.audioswitch.bluetooth.BluetoothHeadsetConnectionListener;
import com.twilio.audioswitch.bluetooth.BluetoothHeadsetManager;
import com.twilio.audioswitch.wired.WiredDeviceConnectionListener;
import com.twilio.audioswitch.wired.WiredHeadsetReceiver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioSwitch.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 W2\u00020\u0001:\u0004VWXYBG\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b¢\u0006\u0002\u0010\u000eBi\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019J\u0006\u0010D\u001a\u00020 J\u0010\u0010D\u001a\u00020 2\u0006\u0010E\u001a\u00020\rH\u0002J\u0012\u0010F\u001a\u00020 2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\b\u0010I\u001a\u00020 H\u0002J\u0006\u0010J\u001a\u00020 J\u0014\u0010K\u001a\u00020 2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0002J,\u0010L\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b2\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000bH\u0002J\u001e\u0010M\u001a\u00020\u00072\u0014\u0010N\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000bH\u0002J\r\u0010O\u001a\u00020\u0007H\u0000¢\u0006\u0002\bPJ\u0010\u0010Q\u001a\u00020 2\b\u0010E\u001a\u0004\u0018\u00010\rJJ\u0010R\u001a\u00020 2B\u0010S\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001bj\u0002`!J\u0006\u0010T\u001a\u00020 J\u0016\u0010U\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u000bH\u0002RZ\u0010\u001a\u001aB\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001bj\u0004\u0018\u0001`!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0012\u0012\u0004\u0012\u00020\r02j\b\u0012\u0004\u0012\u00020\r`3X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0010\u00107\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\u000209X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0010\u0010>\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010?\u001a\u00020@X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u000e\u0010C\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/twilio/audioswitch/AudioSwitch;", "", "context", "Landroid/content/Context;", "bluetoothHeadsetConnectionListener", "Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetConnectionListener;", "loggingEnabled", "", "audioFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "preferredDeviceList", "", "Ljava/lang/Class;", "Lcom/twilio/audioswitch/AudioDevice;", "(Landroid/content/Context;Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetConnectionListener;ZLandroid/media/AudioManager$OnAudioFocusChangeListener;Ljava/util/List;)V", "logger", "Lcom/twilio/audioswitch/android/Logger;", "audioDeviceManager", "Lcom/twilio/audioswitch/AudioDeviceManager;", "wiredHeadsetReceiver", "Lcom/twilio/audioswitch/wired/WiredHeadsetReceiver;", "permissionsCheckStrategy", "Lcom/twilio/audioswitch/android/PermissionsCheckStrategy;", "bluetoothHeadsetManager", "Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetManager;", "(Landroid/content/Context;Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetConnectionListener;Lcom/twilio/audioswitch/android/Logger;Landroid/media/AudioManager$OnAudioFocusChangeListener;Ljava/util/List;Lcom/twilio/audioswitch/AudioDeviceManager;Lcom/twilio/audioswitch/wired/WiredHeadsetReceiver;Lcom/twilio/audioswitch/android/PermissionsCheckStrategy;Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetManager;)V", "audioDeviceChangeListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "audioDevices", "selectedAudioDevice", "", "Lcom/twilio/audioswitch/AudioDeviceChangeListener;", "getAudioDeviceChangeListener$audioswitch_release", "()Lkotlin/jvm/functions/Function2;", "setAudioDeviceChangeListener$audioswitch_release", "(Lkotlin/jvm/functions/Function2;)V", "availableAudioDevices", "getAvailableAudioDevices", "()Ljava/util/List;", "bluetoothDeviceConnectionListener", "getBluetoothDeviceConnectionListener$audioswitch_release", "()Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetConnectionListener;", "value", "getLoggingEnabled", "()Z", "setLoggingEnabled", "(Z)V", "mutableAudioDevices", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "permissionsRequestStrategy", "getSelectedAudioDevice", "()Lcom/twilio/audioswitch/AudioDevice;", "selectedDevice", "state", "Lcom/twilio/audioswitch/AudioSwitch$State;", "getState$audioswitch_release", "()Lcom/twilio/audioswitch/AudioSwitch$State;", "setState$audioswitch_release", "(Lcom/twilio/audioswitch/AudioSwitch$State;)V", "userSelectedDevice", "wiredDeviceConnectionListener", "Lcom/twilio/audioswitch/wired/WiredDeviceConnectionListener;", "getWiredDeviceConnectionListener$audioswitch_release", "()Lcom/twilio/audioswitch/wired/WiredDeviceConnectionListener;", "wiredHeadsetAvailable", "activate", "audioDevice", "addAvailableAudioDevices", "bluetoothHeadsetName", "", "closeListeners", "deactivate", "enumerateDevices", "getPreferredDeviceList", "hasNoDuplicates", "list", "hasPermissions", "hasPermissions$audioswitch_release", "selectDevice", "start", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "stop", "userSelectedDevicePresent", "AudioDeviceState", "Companion", "DefaultPermissionsCheckStrategy", "State", "audioswitch_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class AudioSwitch {
    public static final String VERSION = "1.2.0";
    private Function2<? super List<? extends AudioDevice>, ? super AudioDevice, Unit> audioDeviceChangeListener;
    private final AudioDeviceManager audioDeviceManager;
    private final List<AudioDevice> availableAudioDevices;
    private final BluetoothHeadsetConnectionListener bluetoothDeviceConnectionListener;
    private BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener;
    private BluetoothHeadsetManager bluetoothHeadsetManager;
    private Logger logger;
    private final ArrayList<AudioDevice> mutableAudioDevices;
    private final PermissionsCheckStrategy permissionsRequestStrategy;
    private final List<Class<? extends AudioDevice>> preferredDeviceList;
    private AudioDevice selectedDevice;
    private State state;
    private AudioDevice userSelectedDevice;
    private final WiredDeviceConnectionListener wiredDeviceConnectionListener;
    private boolean wiredHeadsetAvailable;
    private final WiredHeadsetReceiver wiredHeadsetReceiver;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<List<Class<? extends AudioDevice>>> defaultPreferredDeviceList$delegate = LazyKt.lazy(new Function0<List<? extends Class<? extends AudioDevice>>>() { // from class: com.twilio.audioswitch.AudioSwitch$Companion$defaultPreferredDeviceList$2
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends Class<? extends AudioDevice>> invoke() {
            return CollectionsKt.listOf((Object[]) new Class[]{AudioDevice.BluetoothHeadset.class, AudioDevice.WiredHeadset.class, AudioDevice.Earpiece.class, AudioDevice.Speakerphone.class});
        }
    });

    /* compiled from: AudioSwitch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/twilio/audioswitch/AudioSwitch$State;", "", "(Ljava/lang/String;I)V", "STARTED", "ACTIVATED", "STOPPED", "audioswitch_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public enum State {
        STARTED,
        ACTIVATED,
        STOPPED
    }

    /* compiled from: AudioSwitch.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            iArr[State.STOPPED.ordinal()] = 1;
            iArr[State.ACTIVATED.ordinal()] = 2;
            iArr[State.STARTED.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioSwitch(Context context) {
        this(context, null, false, null, null, 30, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener) {
        this(context, bluetoothHeadsetConnectionListener, false, null, null, 28, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, boolean z) {
        this(context, bluetoothHeadsetConnectionListener, z, null, null, 24, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, boolean z, AudioManager.OnAudioFocusChangeListener audioFocusChangeListener) {
        this(context, bluetoothHeadsetConnectionListener, z, audioFocusChangeListener, null, 16, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioFocusChangeListener, "audioFocusChangeListener");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m665_init_$lambda0(int i) {
    }

    public final Function2<List<? extends AudioDevice>, AudioDevice, Unit> getAudioDeviceChangeListener$audioswitch_release() {
        return this.audioDeviceChangeListener;
    }

    public final void setAudioDeviceChangeListener$audioswitch_release(Function2<? super List<? extends AudioDevice>, ? super AudioDevice, Unit> function2) {
        this.audioDeviceChangeListener = function2;
    }

    /* renamed from: getState$audioswitch_release, reason: from getter */
    public final State getState() {
        return this.state;
    }

    public final void setState$audioswitch_release(State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.state = state;
    }

    /* renamed from: getBluetoothDeviceConnectionListener$audioswitch_release, reason: from getter */
    public final BluetoothHeadsetConnectionListener getBluetoothDeviceConnectionListener() {
        return this.bluetoothDeviceConnectionListener;
    }

    /* renamed from: getWiredDeviceConnectionListener$audioswitch_release, reason: from getter */
    public final WiredDeviceConnectionListener getWiredDeviceConnectionListener() {
        return this.wiredDeviceConnectionListener;
    }

    public final boolean getLoggingEnabled() {
        return this.logger.getLoggingEnabled();
    }

    public final void setLoggingEnabled(boolean z) {
        this.logger.setLoggingEnabled(z);
    }

    /* renamed from: getSelectedAudioDevice, reason: from getter */
    public final AudioDevice getSelectedDevice() {
        return this.selectedDevice;
    }

    public final List<AudioDevice> getAvailableAudioDevices() {
        return this.availableAudioDevices;
    }

    public /* synthetic */ AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, boolean z, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : bluetoothHeadsetConnectionListener, (i & 4) != 0 ? false : z, (i & 8) != 0 ? new AudioManager.OnAudioFocusChangeListener() { // from class: com.twilio.audioswitch.AudioSwitch$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i2) {
                AudioSwitch.m665_init_$lambda0(i2);
            }
        } : onAudioFocusChangeListener, (i & 16) != 0 ? INSTANCE.getDefaultPreferredDeviceList() : list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, boolean z, AudioManager.OnAudioFocusChangeListener audioFocusChangeListener, List<? extends Class<? extends AudioDevice>> preferredDeviceList) {
        this(r2, bluetoothHeadsetConnectionListener, new ProductionLogger(z), audioFocusChangeListener, preferredDeviceList, null, null, null, null, 480, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioFocusChangeListener, "audioFocusChangeListener");
        Intrinsics.checkNotNullParameter(preferredDeviceList, "preferredDeviceList");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, Logger logger, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, List list, AudioDeviceManager audioDeviceManager, WiredHeadsetReceiver wiredHeadsetReceiver, PermissionsCheckStrategy permissionsCheckStrategy, BluetoothHeadsetManager bluetoothHeadsetManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, bluetoothHeadsetConnectionListener, logger, onAudioFocusChangeListener, list, r6, (i & 64) != 0 ? new WiredHeadsetReceiver(context, logger) : wiredHeadsetReceiver, (i & 128) != 0 ? new DefaultPermissionsCheckStrategy(context) : permissionsCheckStrategy, (i & 256) != 0 ? BluetoothHeadsetManager.INSTANCE.newInstance$audioswitch_release(context, logger, BluetoothAdapter.getDefaultAdapter(), r6) : bluetoothHeadsetManager);
        AudioDeviceManager audioDeviceManager2;
        if ((i & 32) != 0) {
            Object systemService = context.getSystemService("audio");
            if (systemService != null) {
                audioDeviceManager2 = new AudioDeviceManager(context, logger, (AudioManager) systemService, null, null, onAudioFocusChangeListener, 24, null);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
            }
        } else {
            audioDeviceManager2 = audioDeviceManager;
        }
    }

    public AudioSwitch(Context context, BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, Logger logger, AudioManager.OnAudioFocusChangeListener audioFocusChangeListener, List<? extends Class<? extends AudioDevice>> preferredDeviceList, AudioDeviceManager audioDeviceManager, WiredHeadsetReceiver wiredHeadsetReceiver, PermissionsCheckStrategy permissionsCheckStrategy, BluetoothHeadsetManager bluetoothHeadsetManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(audioFocusChangeListener, "audioFocusChangeListener");
        Intrinsics.checkNotNullParameter(preferredDeviceList, "preferredDeviceList");
        Intrinsics.checkNotNullParameter(audioDeviceManager, "audioDeviceManager");
        Intrinsics.checkNotNullParameter(wiredHeadsetReceiver, "wiredHeadsetReceiver");
        Intrinsics.checkNotNullParameter(permissionsCheckStrategy, "permissionsCheckStrategy");
        this.logger = new ProductionLogger(false, 1, null);
        ArrayList<AudioDevice> arrayList = new ArrayList<>();
        this.mutableAudioDevices = arrayList;
        this.state = State.STOPPED;
        this.bluetoothDeviceConnectionListener = new BluetoothHeadsetConnectionListener() { // from class: com.twilio.audioswitch.AudioSwitch$bluetoothDeviceConnectionListener$1
            @Override // com.twilio.audioswitch.bluetooth.BluetoothHeadsetConnectionListener
            public void onBluetoothHeadsetStateChanged(String headsetName, int state) {
                BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener2;
                AudioSwitch.this.enumerateDevices(headsetName);
                bluetoothHeadsetConnectionListener2 = AudioSwitch.this.bluetoothHeadsetConnectionListener;
                if (bluetoothHeadsetConnectionListener2 != null) {
                    bluetoothHeadsetConnectionListener2.onBluetoothHeadsetStateChanged(headsetName, state);
                }
            }

            @Override // com.twilio.audioswitch.bluetooth.BluetoothHeadsetConnectionListener
            public void onBluetoothScoStateChanged(int state) {
                BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener2;
                bluetoothHeadsetConnectionListener2 = AudioSwitch.this.bluetoothHeadsetConnectionListener;
                if (bluetoothHeadsetConnectionListener2 != null) {
                    bluetoothHeadsetConnectionListener2.onBluetoothScoStateChanged(state);
                }
            }

            @Override // com.twilio.audioswitch.bluetooth.BluetoothHeadsetConnectionListener
            public void onBluetoothHeadsetActivationError() {
                AudioDevice audioDevice;
                BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener2;
                audioDevice = AudioSwitch.this.userSelectedDevice;
                if (audioDevice instanceof AudioDevice.BluetoothHeadset) {
                    AudioSwitch.this.userSelectedDevice = null;
                }
                AudioSwitch.enumerateDevices$default(AudioSwitch.this, null, 1, null);
                bluetoothHeadsetConnectionListener2 = AudioSwitch.this.bluetoothHeadsetConnectionListener;
                if (bluetoothHeadsetConnectionListener2 != null) {
                    bluetoothHeadsetConnectionListener2.onBluetoothHeadsetActivationError();
                }
            }
        };
        this.wiredDeviceConnectionListener = new WiredDeviceConnectionListener() { // from class: com.twilio.audioswitch.AudioSwitch$wiredDeviceConnectionListener$1
            @Override // com.twilio.audioswitch.wired.WiredDeviceConnectionListener
            public void onDeviceConnected() {
                AudioSwitch.this.wiredHeadsetAvailable = true;
                AudioSwitch.enumerateDevices$default(AudioSwitch.this, null, 1, null);
            }

            @Override // com.twilio.audioswitch.wired.WiredDeviceConnectionListener
            public void onDeviceDisconnected() {
                AudioSwitch.this.wiredHeadsetAvailable = false;
                AudioSwitch.enumerateDevices$default(AudioSwitch.this, null, 1, null);
            }
        };
        this.availableAudioDevices = arrayList;
        this.logger = logger;
        this.bluetoothHeadsetConnectionListener = bluetoothHeadsetConnectionListener;
        this.audioDeviceManager = audioDeviceManager;
        this.wiredHeadsetReceiver = wiredHeadsetReceiver;
        List<Class<? extends AudioDevice>> preferredDeviceList2 = getPreferredDeviceList(preferredDeviceList);
        this.preferredDeviceList = preferredDeviceList2;
        this.permissionsRequestStrategy = permissionsCheckStrategy;
        if (!hasPermissions$audioswitch_release()) {
            logger.w("AudioSwitch", "Bluetooth unsupported, permissions not granted");
            bluetoothHeadsetManager = null;
        }
        this.bluetoothHeadsetManager = bluetoothHeadsetManager;
        logger.d("AudioSwitch", "AudioSwitch(1.2.0)");
        List<Class<? extends AudioDevice>> list = preferredDeviceList2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Class) it.next()).getSimpleName());
        }
        logger.d("AudioSwitch", "Preferred device list = " + arrayList2);
    }

    private final List<Class<? extends AudioDevice>> getPreferredDeviceList(List<? extends Class<? extends AudioDevice>> preferredDeviceList) {
        if (!hasNoDuplicates(preferredDeviceList)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!preferredDeviceList.isEmpty()) {
            Companion companion = INSTANCE;
            if (!Intrinsics.areEqual(preferredDeviceList, companion.getDefaultPreferredDeviceList())) {
                List<Class<? extends AudioDevice>> mutableList = CollectionsKt.toMutableList((Collection) companion.getDefaultPreferredDeviceList());
                mutableList.removeAll(preferredDeviceList);
                int i = 0;
                for (Object obj : preferredDeviceList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    mutableList.add(i, (Class) obj);
                    i = i2;
                }
                return mutableList;
            }
        }
        return INSTANCE.getDefaultPreferredDeviceList();
    }

    public final void start(Function2<? super List<? extends AudioDevice>, ? super AudioDevice, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.audioDeviceChangeListener = listener;
        if (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()] == 1) {
            this.state = State.STARTED;
            enumerateDevices$default(this, null, 1, null);
            BluetoothHeadsetManager bluetoothHeadsetManager = this.bluetoothHeadsetManager;
            if (bluetoothHeadsetManager != null) {
                bluetoothHeadsetManager.start(this.bluetoothDeviceConnectionListener);
            }
            this.wiredHeadsetReceiver.start(this.wiredDeviceConnectionListener);
            return;
        }
        this.logger.d("AudioSwitch", "Redundant start() invocation while already in the started or activated state");
    }

    public final void stop() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 1) {
            this.logger.d("AudioSwitch", "Redundant stop() invocation while already in the stopped state");
            return;
        }
        if (i == 2) {
            deactivate();
            closeListeners();
        } else {
            if (i != 3) {
                return;
            }
            closeListeners();
        }
    }

    public final void activate() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 1) {
            throw new IllegalStateException();
        }
        if (i == 2) {
            AudioDevice audioDevice = this.selectedDevice;
            if (audioDevice != null) {
                activate(audioDevice);
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        this.state = State.ACTIVATED;
        this.audioDeviceManager.cacheAudioState();
        this.audioDeviceManager.mute(false);
        this.audioDeviceManager.setAudioFocus();
        AudioDevice audioDevice2 = this.selectedDevice;
        if (audioDevice2 != null) {
            activate(audioDevice2);
        }
    }

    public final void deactivate() {
        if (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()] != 2) {
            return;
        }
        this.state = State.STARTED;
        BluetoothHeadsetManager bluetoothHeadsetManager = this.bluetoothHeadsetManager;
        if (bluetoothHeadsetManager != null) {
            bluetoothHeadsetManager.deactivate();
        }
        this.audioDeviceManager.restoreAudioState();
    }

    public final void selectDevice(AudioDevice audioDevice) {
        if (Intrinsics.areEqual(this.selectedDevice, audioDevice)) {
            return;
        }
        this.logger.d("AudioSwitch", "Selected AudioDevice = " + audioDevice);
        this.userSelectedDevice = audioDevice;
        enumerateDevices$default(this, null, 1, null);
    }

    private final boolean hasNoDuplicates(List<? extends Class<? extends AudioDevice>> list) {
        final List<? extends Class<? extends AudioDevice>> list2 = list;
        Map eachCount = GroupingKt.eachCount(new Grouping<Class<? extends AudioDevice>, Class<? extends AudioDevice>>() { // from class: com.twilio.audioswitch.AudioSwitch$hasNoDuplicates$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<Class<? extends AudioDevice>> sourceIterator() {
                return list2.iterator();
            }

            @Override // kotlin.collections.Grouping
            public Class<? extends AudioDevice> keyOf(Class<? extends AudioDevice> element) {
                return element;
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : eachCount.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.isEmpty();
    }

    private final void activate(AudioDevice audioDevice) {
        if (audioDevice instanceof AudioDevice.BluetoothHeadset) {
            this.audioDeviceManager.enableSpeakerphone(false);
            BluetoothHeadsetManager bluetoothHeadsetManager = this.bluetoothHeadsetManager;
            if (bluetoothHeadsetManager != null) {
                bluetoothHeadsetManager.activate();
                return;
            }
            return;
        }
        if (audioDevice instanceof AudioDevice.Earpiece ? true : audioDevice instanceof AudioDevice.WiredHeadset) {
            this.audioDeviceManager.enableSpeakerphone(false);
            BluetoothHeadsetManager bluetoothHeadsetManager2 = this.bluetoothHeadsetManager;
            if (bluetoothHeadsetManager2 != null) {
                bluetoothHeadsetManager2.deactivate();
                return;
            }
            return;
        }
        if (audioDevice instanceof AudioDevice.Speakerphone) {
            this.audioDeviceManager.enableSpeakerphone(true);
            BluetoothHeadsetManager bluetoothHeadsetManager3 = this.bluetoothHeadsetManager;
            if (bluetoothHeadsetManager3 != null) {
                bluetoothHeadsetManager3.deactivate();
            }
        }
    }

    /* compiled from: AudioSwitch.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/twilio/audioswitch/AudioSwitch$AudioDeviceState;", "", "audioDeviceList", "", "Lcom/twilio/audioswitch/AudioDevice;", "selectedAudioDevice", "(Ljava/util/List;Lcom/twilio/audioswitch/AudioDevice;)V", "getAudioDeviceList", "()Ljava/util/List;", "getSelectedAudioDevice", "()Lcom/twilio/audioswitch/AudioDevice;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "audioswitch_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final /* data */ class AudioDeviceState {
        private final List<AudioDevice> audioDeviceList;
        private final AudioDevice selectedAudioDevice;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AudioDeviceState copy$default(AudioDeviceState audioDeviceState, List list, AudioDevice audioDevice, int i, Object obj) {
            if ((i & 1) != 0) {
                list = audioDeviceState.audioDeviceList;
            }
            if ((i & 2) != 0) {
                audioDevice = audioDeviceState.selectedAudioDevice;
            }
            return audioDeviceState.copy(list, audioDevice);
        }

        public final List<AudioDevice> component1() {
            return this.audioDeviceList;
        }

        /* renamed from: component2, reason: from getter */
        public final AudioDevice getSelectedAudioDevice() {
            return this.selectedAudioDevice;
        }

        public final AudioDeviceState copy(List<? extends AudioDevice> audioDeviceList, AudioDevice selectedAudioDevice) {
            Intrinsics.checkNotNullParameter(audioDeviceList, "audioDeviceList");
            return new AudioDeviceState(audioDeviceList, selectedAudioDevice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioDeviceState)) {
                return false;
            }
            AudioDeviceState audioDeviceState = (AudioDeviceState) other;
            return Intrinsics.areEqual(this.audioDeviceList, audioDeviceState.audioDeviceList) && Intrinsics.areEqual(this.selectedAudioDevice, audioDeviceState.selectedAudioDevice);
        }

        public int hashCode() {
            int hashCode = this.audioDeviceList.hashCode() * 31;
            AudioDevice audioDevice = this.selectedAudioDevice;
            return hashCode + (audioDevice == null ? 0 : audioDevice.hashCode());
        }

        public String toString() {
            return "AudioDeviceState(audioDeviceList=" + this.audioDeviceList + ", selectedAudioDevice=" + this.selectedAudioDevice + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AudioDeviceState(List<? extends AudioDevice> audioDeviceList, AudioDevice audioDevice) {
            Intrinsics.checkNotNullParameter(audioDeviceList, "audioDeviceList");
            this.audioDeviceList = audioDeviceList;
            this.selectedAudioDevice = audioDevice;
        }

        public final List<AudioDevice> getAudioDeviceList() {
            return this.audioDeviceList;
        }

        public final AudioDevice getSelectedAudioDevice() {
            return this.selectedAudioDevice;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void enumerateDevices$default(AudioSwitch audioSwitch, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        audioSwitch.enumerateDevices(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enumerateDevices(String bluetoothHeadsetName) {
        BluetoothHeadsetManager bluetoothHeadsetManager;
        Function2<? super List<? extends AudioDevice>, ? super AudioDevice, Unit> function2;
        ArrayList<AudioDevice> arrayList = this.mutableAudioDevices;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((AudioDevice) it.next());
        }
        AudioDeviceState audioDeviceState = new AudioDeviceState(arrayList2, this.selectedDevice);
        addAvailableAudioDevices(bluetoothHeadsetName);
        AudioDevice audioDevice = null;
        if (!userSelectedDevicePresent(this.mutableAudioDevices)) {
            this.userSelectedDevice = null;
        }
        this.logger.d("AudioSwitch", "Current user selected AudioDevice = " + this.userSelectedDevice);
        AudioDevice audioDevice2 = this.userSelectedDevice;
        if (audioDevice2 != null) {
            audioDevice = audioDevice2;
        } else if (this.mutableAudioDevices.size() > 0) {
            AudioDevice audioDevice3 = this.mutableAudioDevices.get(0);
            Intrinsics.checkNotNullExpressionValue(audioDevice3, "mutableAudioDevices[0]");
            audioDevice = audioDevice3;
            if ((audioDevice instanceof AudioDevice.BluetoothHeadset) && (bluetoothHeadsetManager = this.bluetoothHeadsetManager) != null && bluetoothHeadsetManager.hasActivationError()) {
                audioDevice = this.mutableAudioDevices.get(1);
            }
        }
        this.selectedDevice = audioDevice;
        if (this.state == State.ACTIVATED) {
            activate();
        }
        if (Intrinsics.areEqual(new AudioDeviceState(this.mutableAudioDevices, this.selectedDevice), audioDeviceState) || (function2 = this.audioDeviceChangeListener) == null) {
            return;
        }
        function2.invoke(this.mutableAudioDevices, this.selectedDevice);
    }

    private final void addAvailableAudioDevices(String bluetoothHeadsetName) {
        AudioDevice.BluetoothHeadset headset;
        this.mutableAudioDevices.clear();
        Iterator<T> it = this.preferredDeviceList.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            if (Intrinsics.areEqual(cls, AudioDevice.BluetoothHeadset.class)) {
                BluetoothHeadsetManager bluetoothHeadsetManager = this.bluetoothHeadsetManager;
                if (bluetoothHeadsetManager != null && (headset = bluetoothHeadsetManager.getHeadset(bluetoothHeadsetName)) != null) {
                    this.mutableAudioDevices.add(headset);
                }
            } else if (Intrinsics.areEqual(cls, AudioDevice.WiredHeadset.class)) {
                if (this.wiredHeadsetAvailable) {
                    this.mutableAudioDevices.add(new AudioDevice.WiredHeadset(null, 1, null));
                }
            } else if (Intrinsics.areEqual(cls, AudioDevice.Earpiece.class)) {
                if (this.audioDeviceManager.hasEarpiece() && !this.wiredHeadsetAvailable) {
                    this.mutableAudioDevices.add(new AudioDevice.Earpiece(null, 1, null));
                }
            } else if (Intrinsics.areEqual(cls, AudioDevice.Speakerphone.class) && this.audioDeviceManager.hasSpeakerphone()) {
                this.mutableAudioDevices.add(new AudioDevice.Speakerphone(null, 1, null));
            }
        }
        this.logger.d("AudioSwitch", "Available AudioDevice list updated: " + this.availableAudioDevices);
    }

    private final boolean userSelectedDevicePresent(List<? extends AudioDevice> audioDevices) {
        boolean contains;
        Object obj;
        AudioDevice audioDevice = this.userSelectedDevice;
        if (audioDevice == null) {
            return false;
        }
        if (audioDevice instanceof AudioDevice.BluetoothHeadset) {
            Iterator<T> it = audioDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((AudioDevice) obj) instanceof AudioDevice.BluetoothHeadset) {
                    break;
                }
            }
            AudioDevice audioDevice2 = (AudioDevice) obj;
            if (audioDevice2 == null) {
                return false;
            }
            this.userSelectedDevice = audioDevice2;
            contains = true;
        } else {
            contains = audioDevices.contains(audioDevice);
        }
        return contains;
    }

    private final void closeListeners() {
        this.state = State.STOPPED;
        BluetoothHeadsetManager bluetoothHeadsetManager = this.bluetoothHeadsetManager;
        if (bluetoothHeadsetManager != null) {
            bluetoothHeadsetManager.stop();
        }
        this.wiredHeadsetReceiver.stop();
        this.audioDeviceChangeListener = null;
    }

    public final boolean hasPermissions$audioswitch_release() {
        return this.permissionsRequestStrategy.hasPermissions();
    }

    /* compiled from: AudioSwitch.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/twilio/audioswitch/AudioSwitch$DefaultPermissionsCheckStrategy;", "Lcom/twilio/audioswitch/android/PermissionsCheckStrategy;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "hasPermissions", "", "audioswitch_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final class DefaultPermissionsCheckStrategy implements PermissionsCheckStrategy {
        private final Context context;

        public DefaultPermissionsCheckStrategy(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        @Override // com.twilio.audioswitch.android.PermissionsCheckStrategy
        public boolean hasPermissions() {
            if (this.context.getApplicationInfo().targetSdkVersion <= 30 || Build.VERSION.SDK_INT <= 30) {
                if (this.context.checkPermission("android.permission.BLUETOOTH", Process.myPid(), Process.myUid()) == 0) {
                    return true;
                }
            } else if (this.context.checkPermission("android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: AudioSwitch.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R)\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/twilio/audioswitch/AudioSwitch$Companion;", "", "()V", "VERSION", "", "defaultPreferredDeviceList", "", "Ljava/lang/Class;", "Lcom/twilio/audioswitch/AudioDevice;", "getDefaultPreferredDeviceList", "()Ljava/util/List;", "defaultPreferredDeviceList$delegate", "Lkotlin/Lazy;", "audioswitch_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Class<? extends AudioDevice>> getDefaultPreferredDeviceList() {
            return (List) AudioSwitch.defaultPreferredDeviceList$delegate.getValue();
        }
    }
}
