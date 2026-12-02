package com.taskrabbit.zendesk;

import android.app.Activity;
import android.util.Log;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ZendeskCallback;
import java.util.ArrayList;
import zendesk.chat.Account;
import zendesk.chat.AccountStatus;
import zendesk.chat.Chat;
import zendesk.chat.ChatConfiguration;
import zendesk.chat.ChatEngine;
import zendesk.chat.ChatSessionStatus;
import zendesk.chat.ChatState;
import zendesk.chat.ObservationScope;
import zendesk.chat.Observer;
import zendesk.chat.PreChatFormFieldStatus;
import zendesk.chat.ProfileProvider;
import zendesk.chat.PushNotificationsProvider;
import zendesk.chat.VisitorInfo;
import zendesk.messaging.MessagingActivity;
import zendesk.messaging.MessagingConfiguration;

/* loaded from: classes2.dex */
public class RNZendeskChatModule extends ReactContextBaseJavaModule {
    private static final String TAG = "[RNZendeskChatModule]";
    private ArrayList<String> currentUserTags;
    private ReactContext mReactContext;
    private ObservationScope observationScope;
    private ReadableMap pendingVisitorInfo;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNZendeskChatModule";
    }

    public static ArrayList<String> getArrayListOfStrings(ReadableMap options, String key, String functionHint) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!options.hasKey(key)) {
            return arrayList;
        }
        if (options.getType(key) != ReadableType.Array) {
            Log.e(TAG, "wrong type for key '" + key + "' when processing " + functionHint + ", expected an Array of Strings.");
            return arrayList;
        }
        ReadableArray array = options.getArray(key);
        for (int i = 0; i < array.size(); i++) {
            if (!array.isNull(i)) {
                if (array.getType(i) != ReadableType.String) {
                    Log.e(TAG, "wrong type for key '" + key + "[" + i + "]' when processing " + functionHint + ", expected entry to be a String.");
                }
                arrayList.add(array.getString(i));
            }
        }
        return arrayList;
    }

    public static String getStringOrNull(ReadableMap options, String key, String functionHint) {
        if (!options.hasKey(key)) {
            return null;
        }
        if (options.getType(key) != ReadableType.String) {
            Log.e(TAG, "wrong type for key '" + key + "' when processing " + functionHint + ", expected a String.");
            return null;
        }
        return options.getString(key);
    }

    public static int getIntOrDefault(ReadableMap options, String key, String functionHint, int defaultValue) {
        if (!options.hasKey(key)) {
            return defaultValue;
        }
        if (options.getType(key) != ReadableType.String) {
            Log.e(TAG, "wrong type for key '" + key + "' when processing " + functionHint + ", expected an Integer.");
            return defaultValue;
        }
        return options.getInt(key);
    }

    public static boolean getBooleanOrDefault(ReadableMap options, String key, String functionHint, boolean defaultValue) {
        if (!options.hasKey(key)) {
            return defaultValue;
        }
        if (options.getType(key) != ReadableType.Boolean) {
            Log.e(TAG, "wrong type for key '" + key + "' when processing " + functionHint + ", expected a Boolean.");
            return defaultValue;
        }
        return options.getBoolean(key);
    }

    public static PreChatFormFieldStatus getFieldStatusOrDefault(ReadableMap options, String key, PreChatFormFieldStatus defaultValue) {
        if (!options.hasKey(key)) {
            return defaultValue;
        }
        if (options.getType(key) != ReadableType.String) {
            Log.e(TAG, "wrong type for key '" + key + "' when processing startChat(preChatFormOptions), expected one of ('required' | 'optional' | 'hidden').");
            return defaultValue;
        }
        String string = options.getString(key);
        string.hashCode();
        char c = 65535;
        switch (string.hashCode()) {
            case -1217487446:
                if (string.equals(ViewProps.HIDDEN)) {
                    c = 0;
                    break;
                }
                break;
            case -393139297:
                if (string.equals("required")) {
                    c = 1;
                    break;
                }
                break;
            case -79017120:
                if (string.equals("optional")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return PreChatFormFieldStatus.HIDDEN;
            case 1:
                return PreChatFormFieldStatus.REQUIRED;
            case 2:
                return PreChatFormFieldStatus.OPTIONAL;
            default:
                Log.e(TAG, "wrong type for key '" + key + "' when processing startChat(preChatFormOptions), expected one of ('required' | 'optional' | 'hidden').");
                return defaultValue;
        }
    }

    public static ReadableMap getReadableMap(ReadableMap options, String key, String functionHint) {
        if (!options.hasKey(key)) {
            return new WritableNativeMap();
        }
        if (options.getType(key) != ReadableType.Map) {
            Log.e(TAG, "wrong type for key '" + key + "' when processing " + functionHint + ", expected a config hash.");
            return new WritableNativeMap();
        }
        return options.getMap(key);
    }

    private void selectVisitorInfoFieldIfPreChatFormHidden(String key, WritableNativeMap output, ReadableMap input, ReadableMap shouldInclude) {
        if (input.hasKey(key) && input.getType(key) == ReadableType.String) {
            if (shouldInclude.hasKey(key) && shouldInclude.getType(key) == ReadableType.String && !ViewProps.HIDDEN.equals(shouldInclude.getString(key))) {
                return;
            }
            String string = input.getString(key);
            if ((this.mReactContext.getApplicationInfo().flags & 2) == 0) {
                string = "<stripped>";
            }
            Log.d(TAG, "selectVisitorInfo to set later " + key + " '" + string + "'");
            output.putString(key, input.getString(key));
        }
    }

    public RNZendeskChatModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.currentUserTags = new ArrayList<>();
        this.pendingVisitorInfo = null;
        this.observationScope = null;
        this.mReactContext = reactContext;
    }

    @ReactMethod
    public void setVisitorInfo(ReadableMap options) {
        _setVisitorInfo(options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean _setVisitorInfo(ReadableMap options) {
        boolean z;
        VisitorInfo.Builder builder = VisitorInfo.builder();
        String stringOrNull = getStringOrNull(options, AppMeasurementSdk.ConditionalUserProperty.NAME, "visitorInfo");
        boolean z2 = true;
        if (stringOrNull != null) {
            builder = builder.withName(stringOrNull);
            z = true;
        } else {
            z = false;
        }
        String stringOrNull2 = getStringOrNull(options, "email", "visitorInfo");
        if (stringOrNull2 != null) {
            builder = builder.withEmail(stringOrNull2);
            z = true;
        }
        String stringOrNull3 = getStringOrNull(options, "phone", "visitorInfo");
        if (stringOrNull3 != null) {
            builder = builder.withPhoneNumber(stringOrNull3);
        } else {
            z2 = z;
        }
        VisitorInfo build = builder.build();
        if (Chat.INSTANCE.providers() == null) {
            Log.e(TAG, "Zendesk Internals are undefined -- did you forget to call RNZendeskModule.init(<account_key>)?");
            return false;
        }
        Chat.INSTANCE.providers().profileProvider().setVisitorInfo(build, null);
        return z2;
    }

    @ReactMethod
    public void _initWith2Args(String key, String appId) {
        if (appId != null) {
            Chat.INSTANCE.init(this.mReactContext, key, appId);
        } else {
            Chat.INSTANCE.init(this.mReactContext, key);
        }
        Log.d(TAG, "Chat.INSTANCE was properly initialized from JS.");
    }

    private ChatConfiguration.Builder loadBehaviorFlags(ChatConfiguration.Builder b, ReadableMap options) {
        return b.withPreChatFormEnabled(getBooleanOrDefault(options, "showPreChatForm", "startChat(behaviorFlags)", true)).withTranscriptEnabled(getBooleanOrDefault(options, "showChatTranscriptPrompt", "startChat(behaviorFlags)", true)).withOfflineFormEnabled(getBooleanOrDefault(options, "showOfflineForm", "startChat(behaviorFlags)", true)).withAgentAvailabilityEnabled(getBooleanOrDefault(options, "showAgentAvailability", "startChat(behaviorFlags)", true));
    }

    private ChatConfiguration.Builder loadPreChatFormConfiguration(ChatConfiguration.Builder b, ReadableMap options) {
        PreChatFormFieldStatus preChatFormFieldStatus = PreChatFormFieldStatus.OPTIONAL;
        return b.withNameFieldStatus(getFieldStatusOrDefault(options, AppMeasurementSdk.ConditionalUserProperty.NAME, preChatFormFieldStatus)).withEmailFieldStatus(getFieldStatusOrDefault(options, "email", preChatFormFieldStatus)).withPhoneFieldStatus(getFieldStatusOrDefault(options, "phone", preChatFormFieldStatus)).withDepartmentFieldStatus(getFieldStatusOrDefault(options, "department", preChatFormFieldStatus));
    }

    private ReadableMap hiddenVisitorInfoData(ReadableMap allVisitorInfo, ReadableMap preChatFormOptions) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        selectVisitorInfoFieldIfPreChatFormHidden("email", writableNativeMap, allVisitorInfo, preChatFormOptions);
        selectVisitorInfoFieldIfPreChatFormHidden(AppMeasurementSdk.ConditionalUserProperty.NAME, writableNativeMap, allVisitorInfo, preChatFormOptions);
        selectVisitorInfoFieldIfPreChatFormHidden("phone", writableNativeMap, allVisitorInfo, preChatFormOptions);
        return writableNativeMap;
    }

    private void loadTags(ReadableMap options) {
        if (Chat.INSTANCE.providers() == null) {
            Log.e(TAG, "Zendesk Internals are undefined -- did you forget to call RNZendeskModule.init(<account_key>)?");
            return;
        }
        ProfileProvider profileProvider = Chat.INSTANCE.providers().profileProvider();
        ArrayList arrayList = (ArrayList) this.currentUserTags.clone();
        ArrayList<String> arrayListOfStrings = getArrayListOfStrings(options, "tags", "startChat");
        ArrayList arrayList2 = (ArrayList) arrayListOfStrings.clone();
        arrayList2.remove(arrayList);
        this.currentUserTags.removeAll(arrayListOfStrings);
        if (!this.currentUserTags.isEmpty()) {
            profileProvider.removeVisitorTags(this.currentUserTags, null);
        }
        if (!arrayList2.isEmpty()) {
            profileProvider.addVisitorTags(arrayList2, null);
        }
        this.currentUserTags = arrayListOfStrings;
    }

    private MessagingConfiguration.Builder loadBotSettings(ReadableMap options, MessagingConfiguration.Builder builder) {
        if (options == null) {
            return builder;
        }
        String stringOrNull = getStringOrNull(options, "botName", "loadBotSettings");
        if (stringOrNull != null) {
            builder = builder.withBotLabelString(stringOrNull);
        }
        int intOrDefault = getIntOrDefault(options, "botAvatarDrawableId", "loadBotSettings", -1);
        return intOrDefault != -1 ? builder.withBotAvatarDrawable(intOrDefault) : builder;
    }

    @ReactMethod
    public void startChat(ReadableMap options) {
        if (Chat.INSTANCE.providers() == null) {
            Log.e(TAG, "Zendesk Internals are undefined -- did you forget to call RNZendeskModule.init(<account_key>)?");
            return;
        }
        this.pendingVisitorInfo = null;
        boolean _setVisitorInfo = _setVisitorInfo(options);
        ReadableMap readableMap = getReadableMap(options, "behaviorFlags", "startChat");
        boolean booleanOrDefault = getBooleanOrDefault(readableMap, "showPreChatForm", "startChat(behaviorFlags)", true);
        boolean z = booleanOrDefault && _setVisitorInfo;
        ChatConfiguration.Builder loadBehaviorFlags = loadBehaviorFlags(ChatConfiguration.builder(), readableMap);
        if (booleanOrDefault) {
            ReadableMap readableMap2 = getReadableMap(options, "preChatFormOptions", "startChat");
            loadBehaviorFlags = loadPreChatFormConfiguration(loadBehaviorFlags, readableMap2);
            this.pendingVisitorInfo = hiddenVisitorInfoData(options, readableMap2);
        }
        ChatConfiguration build = loadBehaviorFlags.build();
        String stringOrNull = getStringOrNull(options, "department", "startChat");
        if (stringOrNull != null) {
            Chat.INSTANCE.providers().chatProvider().setDepartment(stringOrNull, (ZendeskCallback<Void>) null);
        }
        loadTags(options);
        MessagingConfiguration.Builder loadBotSettings = loadBotSettings(getReadableMap(options, "messagingOptions", "startChat"), MessagingActivity.builder());
        if (z) {
            setupChatStartObserverToSetVisitorInfo();
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            loadBotSettings.withEngines(ChatEngine.engine()).show(currentActivity, build);
        } else {
            Log.e(TAG, "Could not load getCurrentActivity -- no UI can be displayed without it.");
        }
    }

    @ReactMethod
    public void registerPushToken(String token) {
        PushNotificationsProvider pushNotificationsProvider = Chat.INSTANCE.providers().pushNotificationsProvider();
        if (pushNotificationsProvider != null) {
            pushNotificationsProvider.registerPushToken(token);
        }
    }

    public void setupChatStartObserverToSetVisitorInfo() {
        this.observationScope = new ObservationScope();
        Chat.INSTANCE.providers().chatProvider().observeChatState(this.observationScope, new Observer<ChatState>() { // from class: com.taskrabbit.zendesk.RNZendeskChatModule.1
            @Override // zendesk.chat.Observer
            public void update(ChatState chatState) {
                ChatSessionStatus chatSessionStatus = chatState.getChatSessionStatus();
                if (chatSessionStatus == ChatSessionStatus.STARTED) {
                    RNZendeskChatModule.this.observationScope.cancel();
                    RNZendeskChatModule.this.observationScope = null;
                    if (RNZendeskChatModule.this.pendingVisitorInfo == null) {
                        return;
                    }
                    RNZendeskChatModule rNZendeskChatModule = RNZendeskChatModule.this;
                    rNZendeskChatModule._setVisitorInfo(rNZendeskChatModule.pendingVisitorInfo);
                    RNZendeskChatModule.this.pendingVisitorInfo = null;
                    Log.d(RNZendeskChatModule.TAG, "Set the VisitorInfo after chat start");
                    return;
                }
                Log.d(RNZendeskChatModule.TAG, "[observerSetup] - ChatSessionUpdate -> (unused) status : " + chatSessionStatus.toString());
            }
        });
    }

    @ReactMethod
    public void areAgentsOnline(final Promise promise) {
        Chat.INSTANCE.providers().accountProvider().getAccount(new ZendeskCallback<Account>() { // from class: com.taskrabbit.zendesk.RNZendeskChatModule.2
            @Override // com.zendesk.service.ZendeskCallback
            public void onSuccess(Account account) {
                if (AnonymousClass3.$SwitchMap$zendesk$chat$AccountStatus[account.getStatus().ordinal()] == 1) {
                    promise.resolve(true);
                } else {
                    promise.resolve(false);
                }
            }

            @Override // com.zendesk.service.ZendeskCallback
            public void onError(ErrorResponse errorResponse) {
                promise.reject("no-available-zendesk-account", "DevError: Not connected to Zendesk or network issue");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taskrabbit.zendesk.RNZendeskChatModule$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$AccountStatus;

        static {
            int[] iArr = new int[AccountStatus.values().length];
            $SwitchMap$zendesk$chat$AccountStatus = iArr;
            try {
                iArr[AccountStatus.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
