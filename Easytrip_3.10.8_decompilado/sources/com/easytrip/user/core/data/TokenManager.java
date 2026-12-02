package com.easytrip.user.core.data;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.util.PersistData;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TokenManager.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eJ\u0016\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/easytrip/user/core/data/TokenManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "persistData", "Lcom/easytrip/user/core/util/PersistData;", "clearAuthenticatedToken", "", "getDataIntOfPreferencesByKey", "", "keyOfStringOfPreferences", "", "getTokenAuthenticated", "getUserName", "getValueStringByKey", "keyPreferencesValue", "isTokenAuthenticated", "", "persistCurrentWeekOfYearActivateTag", "currentWeekOfYear", "persistCurrentWeekOfYearRecharge", "persistTokenData", "tokenValue", HintConstants.AUTOFILL_HINT_USERNAME, "saveStringDataInPreferences", "data", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TokenManager {
    private final Context context;
    private final PersistData persistData;

    public TokenManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.persistData = new PersistData(context);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void persistTokenData(String tokenValue, String username) {
        Intrinsics.checkNotNullParameter(tokenValue, "tokenValue");
        Intrinsics.checkNotNullParameter(username, "username");
        this.persistData.setPreferenceBooleanByKey("isAuthenticated", true);
        this.persistData.setPreferenceStringByKey(SDKConstants.PARAM_ACCESS_TOKEN, tokenValue);
        this.persistData.setPreferenceStringByKey("userNameKey", username);
    }

    public final boolean isTokenAuthenticated() {
        return this.persistData.getPreferenceBooleanByKey("isAuthenticated");
    }

    public final String getTokenAuthenticated() {
        return this.persistData.getPreferenceStringByKey(SDKConstants.PARAM_ACCESS_TOKEN);
    }

    public final String getUserName() {
        return this.persistData.getPreferenceStringByKey("userNameKey");
    }

    public final void clearAuthenticatedToken() {
        String preferenceStringByKey = this.persistData.getPreferenceStringByKey("userNameKey");
        String preferenceStringByKey2 = this.persistData.getPreferenceStringByKey(Constants.KEY_VALUE_ID_MAGNES);
        this.persistData.clearPreferences();
        this.persistData.setPreferenceStringByKey("userNameKey", preferenceStringByKey);
        this.persistData.setPreferenceStringByKey(Constants.KEY_VALUE_ID_MAGNES, preferenceStringByKey2);
    }

    public final void persistCurrentWeekOfYearActivateTag(int currentWeekOfYear) {
        this.persistData.setPreferenceIntByKey(Constants.CURRENT_WEEK_OF_YEAR_ACTIVATE_TAG, currentWeekOfYear);
    }

    public final void persistCurrentWeekOfYearRecharge(int currentWeekOfYear) {
        this.persistData.setPreferenceIntByKey(Constants.CURRENT_WEEK_OF_YEAR_RECHARGE, currentWeekOfYear);
    }

    public final int getDataIntOfPreferencesByKey(String keyOfStringOfPreferences) {
        Intrinsics.checkNotNullParameter(keyOfStringOfPreferences, "keyOfStringOfPreferences");
        return this.persistData.getPreferenceIntByKey(keyOfStringOfPreferences);
    }

    public final void saveStringDataInPreferences(String keyPreferencesValue, String data) {
        Intrinsics.checkNotNullParameter(keyPreferencesValue, "keyPreferencesValue");
        Intrinsics.checkNotNullParameter(data, "data");
        this.persistData.setPreferenceStringByKey(keyPreferencesValue, data);
    }

    public final String getValueStringByKey(String keyPreferencesValue) {
        Intrinsics.checkNotNullParameter(keyPreferencesValue, "keyPreferencesValue");
        return this.persistData.getPreferenceStringByKey(keyPreferencesValue);
    }
}
