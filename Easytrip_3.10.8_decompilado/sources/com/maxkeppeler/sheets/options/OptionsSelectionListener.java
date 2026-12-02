package com.maxkeppeler.sheets.options;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* compiled from: OptionsSelectionListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/maxkeppeler/sheets/options/OptionsSelectionListener;", "", "deselectMultipleChoice", "", FirebaseAnalytics.Param.INDEX, "", "isMultipleChoiceSelectionAllowed", "", "isSelected", "select", "selectMultipleChoice", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public interface OptionsSelectionListener {
    void deselectMultipleChoice(int index);

    boolean isMultipleChoiceSelectionAllowed(int index);

    boolean isSelected(int index);

    void select(int index);

    void selectMultipleChoice(int index);
}
