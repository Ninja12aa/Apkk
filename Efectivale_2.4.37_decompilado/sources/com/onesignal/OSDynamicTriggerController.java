package com.onesignal;

import com.onesignal.OSTrigger;
import com.onesignal.OneSignal;
import java.util.ArrayList;
import java.util.Date;
import java.util.TimerTask;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSDynamicTriggerController {
    private static final long DEFAULT_LAST_IN_APP_TIME_AGO = 999999;
    private static final double REQUIRED_ACCURACY = 0.3d;
    private static Date sessionLaunchTime = new Date();
    private final OSDynamicTriggerControllerObserver observer;
    private final ArrayList<String> scheduledMessages = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.onesignal.OSDynamicTriggerController$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$onesignal$OSTrigger$OSTriggerKind;
        static final /* synthetic */ int[] $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator;

        static {
            int[] iArr = new int[OSTrigger.OSTriggerOperator.values().length];
            $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator = iArr;
            try {
                iArr[OSTrigger.OSTriggerOperator.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.LESS_THAN_OR_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.GREATER_THAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.EQUAL_TO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.NOT_EQUAL_TO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[OSTrigger.OSTriggerKind.values().length];
            $SwitchMap$com$onesignal$OSTrigger$OSTriggerKind = iArr2;
            try {
                iArr2[OSTrigger.OSTriggerKind.SESSION_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerKind[OSTrigger.OSTriggerKind.TIME_SINCE_LAST_IN_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OSDynamicTriggerControllerObserver {
        void messageDynamicTriggerCompleted(String str);

        void messageTriggerConditionChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OSDynamicTriggerController(OSDynamicTriggerControllerObserver oSDynamicTriggerControllerObserver) {
        this.observer = oSDynamicTriggerControllerObserver;
    }

    private static boolean evaluateTimeIntervalWithOperator(double d6, double d7, OSTrigger.OSTriggerOperator oSTriggerOperator) {
        switch (AnonymousClass2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[oSTriggerOperator.ordinal()]) {
            case 1:
                if (d7 < d6) {
                    return true;
                }
                return false;
            case 2:
                if (d7 <= d6 || roughlyEqual(d6, d7)) {
                    return true;
                }
                return false;
            case 3:
                if (d7 >= d6) {
                    return true;
                }
                return false;
            case 4:
                if (d7 >= d6 || roughlyEqual(d6, d7)) {
                    return true;
                }
                return false;
            case 5:
                return roughlyEqual(d6, d7);
            case 6:
                return !roughlyEqual(d6, d7);
            default:
                OneSignal.onesignalLog(OneSignal.LOG_LEVEL.ERROR, "Attempted to apply an invalid operator on a time-based in-app-message trigger: " + oSTriggerOperator.toString());
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void resetSessionLaunchTime() {
        sessionLaunchTime = new Date();
    }

    private static boolean roughlyEqual(double d6, double d7) {
        if (Math.abs(d6 - d7) < REQUIRED_ACCURACY) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:8:0x0009, B:10:0x000f, B:12:0x0014, B:17:0x005f, B:19:0x007a, B:20:0x007f, B:22:0x0081, B:24:0x0086, B:26:0x0088, B:28:0x0090, B:30:0x0092, B:31:0x009f, B:33:0x0028, B:35:0x0032, B:37:0x0034, B:40:0x0040, B:41:0x004d, B:42:0x004f), top: B:7:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:8:0x0009, B:10:0x000f, B:12:0x0014, B:17:0x005f, B:19:0x007a, B:20:0x007f, B:22:0x0081, B:24:0x0086, B:26:0x0088, B:28:0x0090, B:30:0x0092, B:31:0x009f, B:33:0x0028, B:35:0x0032, B:37:0x0034, B:40:0x0040, B:41:0x004d, B:42:0x004f), top: B:7:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dynamicTriggerShouldFire(OSTrigger oSTrigger) {
        long time;
        long time2;
        long j6;
        long doubleValue;
        if (oSTrigger.value == null) {
            return false;
        }
        synchronized (this.scheduledMessages) {
            try {
                if (!(oSTrigger.value instanceof Number)) {
                    return false;
                }
                int i6 = AnonymousClass2.$SwitchMap$com$onesignal$OSTrigger$OSTriggerKind[oSTrigger.kind.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        j6 = 0;
                    } else {
                        if (OneSignal.getInAppMessageController().isInAppMessageShowing()) {
                            return false;
                        }
                        Date date = OneSignal.getInAppMessageController().lastTimeInAppDismissed;
                        if (date == null) {
                            j6 = DEFAULT_LAST_IN_APP_TIME_AGO;
                        } else {
                            time = new Date().getTime();
                            time2 = date.getTime();
                        }
                    }
                    final String str = oSTrigger.triggerId;
                    doubleValue = (long) (((Number) oSTrigger.value).doubleValue() * 1000.0d);
                    if (!evaluateTimeIntervalWithOperator(doubleValue, j6, oSTrigger.operatorType)) {
                        this.observer.messageDynamicTriggerCompleted(str);
                        return true;
                    }
                    long j7 = doubleValue - j6;
                    if (j7 <= 0) {
                        return false;
                    }
                    if (this.scheduledMessages.contains(str)) {
                        return false;
                    }
                    OSDynamicTriggerTimer.scheduleTrigger(new TimerTask() { // from class: com.onesignal.OSDynamicTriggerController.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            OSDynamicTriggerController.this.scheduledMessages.remove(str);
                            OSDynamicTriggerController.this.observer.messageTriggerConditionChanged();
                        }
                    }, str, j7);
                    this.scheduledMessages.add(str);
                    return false;
                }
                time = new Date().getTime();
                time2 = sessionLaunchTime.getTime();
                j6 = time - time2;
                final String str2 = oSTrigger.triggerId;
                doubleValue = (long) (((Number) oSTrigger.value).doubleValue() * 1000.0d);
                if (!evaluateTimeIntervalWithOperator(doubleValue, j6, oSTrigger.operatorType)) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
