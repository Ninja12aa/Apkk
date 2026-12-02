package com.onesignal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onesignal.OSDynamicTriggerController;
import com.onesignal.OSTrigger;
import com.onesignal.OneSignal;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSTriggerController {
    OSDynamicTriggerController dynamicTriggerController;
    private final ConcurrentHashMap<String, Object> triggers = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.onesignal.OSTriggerController$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator;

        static {
            int[] iArr = new int[OSTrigger.OSTriggerOperator.values().length];
            $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator = iArr;
            try {
                iArr[OSTrigger.OSTriggerOperator.EQUAL_TO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.NOT_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.EXISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.CONTAINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.NOT_EXISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.LESS_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.GREATER_THAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.LESS_THAN_OR_EQUAL_TO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[OSTrigger.OSTriggerOperator.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OSTriggerController(OSDynamicTriggerController.OSDynamicTriggerControllerObserver oSDynamicTriggerControllerObserver) {
        this.dynamicTriggerController = new OSDynamicTriggerController(oSDynamicTriggerControllerObserver);
    }

    private boolean evaluateAndTriggers(@NonNull ArrayList<OSTrigger> arrayList) {
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            OSTrigger oSTrigger = arrayList.get(i6);
            i6++;
            if (!evaluateTrigger(oSTrigger)) {
                return false;
            }
        }
        return true;
    }

    private boolean evaluateTrigger(@NonNull OSTrigger oSTrigger) {
        OSTrigger.OSTriggerKind oSTriggerKind = oSTrigger.kind;
        if (oSTriggerKind == OSTrigger.OSTriggerKind.UNKNOWN) {
            return false;
        }
        if (oSTriggerKind != OSTrigger.OSTriggerKind.CUSTOM) {
            return this.dynamicTriggerController.dynamicTriggerShouldFire(oSTrigger);
        }
        OSTrigger.OSTriggerOperator oSTriggerOperator = oSTrigger.operatorType;
        Object obj = this.triggers.get(oSTrigger.property);
        if (obj == null) {
            if (oSTriggerOperator == OSTrigger.OSTriggerOperator.NOT_EXISTS) {
                return true;
            }
            if (oSTriggerOperator != OSTrigger.OSTriggerOperator.NOT_EQUAL_TO || oSTrigger.value == null) {
                return false;
            }
            return true;
        }
        if (oSTriggerOperator == OSTrigger.OSTriggerOperator.EXISTS) {
            return true;
        }
        if (oSTriggerOperator == OSTrigger.OSTriggerOperator.NOT_EXISTS) {
            return false;
        }
        if (oSTriggerOperator == OSTrigger.OSTriggerOperator.CONTAINS) {
            if (!(obj instanceof Collection) || !((Collection) obj).contains(oSTrigger.value)) {
                return false;
            }
            return true;
        }
        if (obj instanceof String) {
            Object obj2 = oSTrigger.value;
            if ((obj2 instanceof String) && triggerMatchesStringValue((String) obj2, (String) obj, oSTriggerOperator)) {
                return true;
            }
        }
        Object obj3 = oSTrigger.value;
        if ((!(obj3 instanceof Number) || !(obj instanceof Number) || !triggerMatchesNumericValue((Number) obj3, (Number) obj, oSTriggerOperator)) && !triggerMatchesFlex(oSTrigger.value, obj, oSTriggerOperator)) {
            return false;
        }
        return true;
    }

    private boolean triggerMatchesFlex(@Nullable Object obj, @NonNull Object obj2, @NonNull OSTrigger.OSTriggerOperator oSTriggerOperator) {
        if (obj == null) {
            return false;
        }
        if (oSTriggerOperator.checksEquality()) {
            String obj3 = obj.toString();
            String obj4 = obj2.toString();
            if (obj2 instanceof Number) {
                obj4 = new DecimalFormat("0.#").format(obj2);
            }
            return triggerMatchesStringValue(obj3, obj4, oSTriggerOperator);
        }
        if (!(obj2 instanceof String) || !(obj instanceof Number)) {
            return false;
        }
        return triggerMatchesNumericValueFlex((Number) obj, (String) obj2, oSTriggerOperator);
    }

    private boolean triggerMatchesNumericValue(@NonNull Number number, @NonNull Number number2, @NonNull OSTrigger.OSTriggerOperator oSTriggerOperator) {
        double doubleValue = number.doubleValue();
        double doubleValue2 = number2.doubleValue();
        switch (AnonymousClass1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[oSTriggerOperator.ordinal()]) {
            case 1:
                if (doubleValue2 == doubleValue) {
                    return true;
                }
                return false;
            case 2:
                if (doubleValue2 != doubleValue) {
                    return true;
                }
                return false;
            case 3:
            case 4:
            case 5:
                OneSignal.onesignalLog(OneSignal.LOG_LEVEL.ERROR, "Attempted to use an invalid operator with a numeric value: " + oSTriggerOperator.toString());
                return false;
            case 6:
                if (doubleValue2 < doubleValue) {
                    return true;
                }
                return false;
            case 7:
                if (doubleValue2 > doubleValue) {
                    return true;
                }
                return false;
            case 8:
                if (doubleValue2 < doubleValue || doubleValue2 == doubleValue) {
                    return true;
                }
                return false;
            case 9:
                if (doubleValue2 > doubleValue || doubleValue2 == doubleValue) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    private boolean triggerMatchesNumericValueFlex(@NonNull Number number, @NonNull String str, @NonNull OSTrigger.OSTriggerOperator oSTriggerOperator) {
        try {
            return triggerMatchesNumericValue(Double.valueOf(number.doubleValue()), Double.valueOf(Double.parseDouble(str)), oSTriggerOperator);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean triggerMatchesStringValue(@NonNull String str, @NonNull String str2, @NonNull OSTrigger.OSTriggerOperator oSTriggerOperator) {
        int i6 = AnonymousClass1.$SwitchMap$com$onesignal$OSTrigger$OSTriggerOperator[oSTriggerOperator.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                OneSignal.onesignalLog(OneSignal.LOG_LEVEL.ERROR, "Attempted to use an invalid operator for a string trigger comparison: " + oSTriggerOperator.toString());
                return false;
            }
            return !str.equals(str2);
        }
        return str.equals(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addTriggers(Map<String, Object> map) {
        synchronized (this.triggers) {
            try {
                for (String str : map.keySet()) {
                    this.triggers.put(str, map.get(str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean evaluateMessageTriggers(@NonNull OSInAppMessageInternal oSInAppMessageInternal) {
        if (oSInAppMessageInternal.triggers.size() == 0) {
            return true;
        }
        ArrayList<ArrayList<OSTrigger>> arrayList = oSInAppMessageInternal.triggers;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            ArrayList<OSTrigger> arrayList2 = arrayList.get(i6);
            i6++;
            if (evaluateAndTriggers(arrayList2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Object getTriggerValue(String str) {
        synchronized (this.triggers) {
            try {
                if (this.triggers.containsKey(str)) {
                    return this.triggers.get(str);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ConcurrentHashMap<String, Object> getTriggers() {
        return this.triggers;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isTriggerOnMessage(OSInAppMessageInternal oSInAppMessageInternal, Collection<String> collection) {
        if (oSInAppMessageInternal.triggers == null) {
            return false;
        }
        for (String str : collection) {
            ArrayList<ArrayList<OSTrigger>> arrayList = oSInAppMessageInternal.triggers;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                ArrayList<OSTrigger> arrayList2 = arrayList.get(i6);
                i6++;
                ArrayList<OSTrigger> arrayList3 = arrayList2;
                int size2 = arrayList3.size();
                int i7 = 0;
                while (i7 < size2) {
                    OSTrigger oSTrigger = arrayList3.get(i7);
                    i7++;
                    OSTrigger oSTrigger2 = oSTrigger;
                    if (str.equals(oSTrigger2.property) || str.equals(oSTrigger2.triggerId)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean messageHasOnlyDynamicTriggers(OSInAppMessageInternal oSInAppMessageInternal) {
        ArrayList<ArrayList<OSTrigger>> arrayList = oSInAppMessageInternal.triggers;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        ArrayList<ArrayList<OSTrigger>> arrayList2 = oSInAppMessageInternal.triggers;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            ArrayList<OSTrigger> arrayList3 = arrayList2.get(i6);
            i6++;
            ArrayList<OSTrigger> arrayList4 = arrayList3;
            int size2 = arrayList4.size();
            int i7 = 0;
            while (i7 < size2) {
                OSTrigger oSTrigger = arrayList4.get(i7);
                i7++;
                OSTrigger.OSTriggerKind oSTriggerKind = oSTrigger.kind;
                if (oSTriggerKind == OSTrigger.OSTriggerKind.CUSTOM || oSTriggerKind == OSTrigger.OSTriggerKind.UNKNOWN) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeTriggersForKeys(Collection<String> collection) {
        synchronized (this.triggers) {
            try {
                Iterator<String> it = collection.iterator();
                while (it.hasNext()) {
                    this.triggers.remove(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
