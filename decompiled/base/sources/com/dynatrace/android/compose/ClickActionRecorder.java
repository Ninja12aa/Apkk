package com.dynatrace.android.compose;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClickActionRecorder.kt */
/* loaded from: classes.dex */
public final class ClickActionRecorder {
    private final ClickableInfo clickableInfo;
    private final MeasurementProvider measurementProvider;
    private final String semanticsName;
    private final UserActionFactory userActionFactory;

    public ClickActionRecorder(MeasurementProvider measurementProvider, UserActionFactory userActionFactory, ClickableInfo clickableInfo, String str) {
        Intrinsics.checkNotNullParameter(measurementProvider, "measurementProvider");
        Intrinsics.checkNotNullParameter(userActionFactory, "userActionFactory");
        Intrinsics.checkNotNullParameter(clickableInfo, "clickableInfo");
        this.measurementProvider = measurementProvider;
        this.userActionFactory = userActionFactory;
        this.clickableInfo = clickableInfo;
        this.semanticsName = str;
    }

    public final Object recordAction(Function0 clickableFunction) {
        Intrinsics.checkNotNullParameter(clickableFunction, "clickableFunction");
        UserAction createUserAction = this.userActionFactory.createUserAction(ClassBasedActionNameGeneratorKt.generateActionName(this.clickableInfo, this.semanticsName), this.measurementProvider.measure());
        createUserAction.reportValue("role", String.valueOf(this.clickableInfo.m186getRoleRLKlGQI()));
        createUserAction.reportValue("function", this.clickableInfo.getFunction().getClass().getName());
        createUserAction.reportValue("type", this.clickableInfo.getInteractionType());
        Object invoke = clickableFunction.invoke();
        createUserAction.startTimer();
        return invoke;
    }
}
