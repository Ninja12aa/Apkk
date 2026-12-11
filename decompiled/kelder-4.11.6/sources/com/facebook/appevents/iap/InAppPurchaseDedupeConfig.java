package com.facebook.appevents.iap;

import F4.h;
import G4.l;
import N1.C0178t;
import N1.w;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.OperationalData;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.internal.Constants;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class InAppPurchaseDedupeConfig {
    public static final InAppPurchaseDedupeConfig INSTANCE = new InAppPurchaseDedupeConfig();
    private static final List<String> defaultCurrencyParameterEquivalents = l.e(AppEventsConstants.EVENT_PARAM_CURRENCY);
    private static final List<String> defaultValueParameterEquivalents = l.e(AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);
    private static final long defaultDedupeWindow = TimeUnit.MINUTES.toMillis(1);
    private static final List<h> defaultDedupeParameters = l.f(new h(Constants.IAP_PRODUCT_ID, l.e(Constants.IAP_PRODUCT_ID)), new h(Constants.IAP_PRODUCT_DESCRIPTION, l.e(Constants.IAP_PRODUCT_DESCRIPTION)), new h(Constants.IAP_PRODUCT_TITLE, l.e(Constants.IAP_PRODUCT_TITLE)), new h(Constants.IAP_PURCHASE_TOKEN, l.e(Constants.IAP_PURCHASE_TOKEN)));

    private InAppPurchaseDedupeConfig() {
    }

    public final h addDedupeParameters(Bundle bundle, Bundle bundle2, OperationalData operationalData) {
        Bundle bundle3;
        OperationalData operationalData2;
        if (bundle == null) {
            return new h(bundle2, operationalData);
        }
        try {
            bundle3 = bundle2;
            operationalData2 = operationalData;
            for (String key : bundle.keySet()) {
                try {
                    String string = bundle.getString(key);
                    if (string != null) {
                        OperationalData.Companion companion = OperationalData.Companion;
                        OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                        kotlin.jvm.internal.l.e(key, "key");
                        h addParameterAndReturn = companion.addParameterAndReturn(operationalDataEnum, key, string, bundle3, operationalData2);
                        Bundle bundle4 = (Bundle) addParameterAndReturn.f1646S;
                        operationalData2 = (OperationalData) addParameterAndReturn.f1647T;
                        bundle3 = bundle4;
                    }
                } catch (Exception unused) {
                    bundle2 = bundle3;
                    operationalData = operationalData2;
                    bundle3 = bundle2;
                    operationalData2 = operationalData;
                    return new h(bundle3, operationalData2);
                }
            }
        } catch (Exception unused2) {
        }
        return new h(bundle3, operationalData2);
    }

    public final Currency getCurrencyOfManualEvent(Bundle bundle) {
        Iterator<String> it = getCurrencyParameterEquivalents().iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                return null;
            }
            String next = it.next();
            if (bundle != null) {
                try {
                    str = bundle.getString(next);
                } catch (Exception unused) {
                    continue;
                }
            }
            if (str != null && str.length() != 0) {
                return Currency.getInstance(str);
            }
        }
    }

    public final List<String> getCurrencyParameterEquivalents() {
        C0178t b2 = w.b(H1.w.b());
        return ((b2 != null ? b2.f2730u : null) == null || b2.f2730u.isEmpty()) ? defaultCurrencyParameterEquivalents : b2.f2730u;
    }

    public final List<h> getDedupeParameters(boolean z2) {
        C0178t b2 = w.b(H1.w.b());
        if ((b2 != null ? b2.f2732w : null) == null || b2.f2732w.isEmpty()) {
            return defaultDedupeParameters;
        }
        ArrayList<h> arrayList = b2.f2732w;
        if (!z2) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (h hVar : arrayList) {
            Iterator it = ((List) hVar.f1647T).iterator();
            while (it.hasNext()) {
                arrayList2.add(new h((String) it.next(), l.e(hVar.f1646S)));
            }
        }
        return arrayList2;
    }

    public final long getDedupeWindow() {
        Long l6;
        C0178t b2 = w.b(H1.w.b());
        return ((b2 != null ? b2.f2734y : null) == null || ((l6 = b2.f2734y) != null && l6.longValue() == 0)) ? defaultDedupeWindow : b2.f2734y.longValue();
    }

    public final List<h> getTestDedupeParameters(boolean z2) {
        ArrayList<h> arrayList;
        C0178t b2 = w.b(H1.w.b());
        if (b2 == null || (arrayList = b2.f2733x) == null || arrayList.isEmpty()) {
            return null;
        }
        if (!z2) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (h hVar : arrayList) {
            Iterator it = ((List) hVar.f1647T).iterator();
            while (it.hasNext()) {
                arrayList2.add(new h((String) it.next(), l.e(hVar.f1646S)));
            }
        }
        return arrayList2;
    }

    public final Double getValueOfManualEvent(Double d4, Bundle bundle) {
        if (d4 != null) {
            return d4;
        }
        Iterator<String> it = getValueParameterEquivalents().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(next));
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    public final List<String> getValueParameterEquivalents() {
        C0178t b2 = w.b(H1.w.b());
        return ((b2 != null ? b2.f2731v : null) == null || b2.f2731v.isEmpty()) ? defaultValueParameterEquivalents : b2.f2731v;
    }
}
