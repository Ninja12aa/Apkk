package com.dynatrace.android.compose;

import com.dynatrace.android.agent.measurement.MeasurementProvider;
import com.dynatrace.android.useraction.UserAction;
import com.dynatrace.android.useraction.UserActionFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ToggleActionRecorder.kt */
/* loaded from: classes.dex */
public final class ToggleActionRecorder {
    private final MeasurementProvider measurementProvider;
    private final String semanticsName;
    private final ToggleableInfo toggleableInfo;
    private final UserActionFactory userActionFactory;

    public ToggleActionRecorder(MeasurementProvider measurementProvider, UserActionFactory userActionFactory, ToggleableInfo toggleableInfo, String str) {
        Intrinsics.checkNotNullParameter(measurementProvider, "measurementProvider");
        Intrinsics.checkNotNullParameter(userActionFactory, "userActionFactory");
        Intrinsics.checkNotNullParameter(toggleableInfo, "toggleableInfo");
        this.measurementProvider = measurementProvider;
        this.userActionFactory = userActionFactory;
        this.toggleableInfo = toggleableInfo;
        this.semanticsName = str;
    }

    public final Object recordAction(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        UserAction createUserAction = this.userActionFactory.createUserAction(ClassBasedActionNameGeneratorKt.generateActionName(this.toggleableInfo, this.semanticsName), this.measurementProvider.measure());
        createUserAction.reportValue("role", String.valueOf(this.toggleableInfo.m187getRoleRLKlGQI()));
        createUserAction.reportValue("function", this.toggleableInfo.getSourceName());
        createUserAction.reportValue("fromState", this.toggleableInfo.getState().name());
        createUserAction.reportValue("type", "toggle");
        Object invoke = function.invoke();
        createUserAction.startTimer();
        return invoke;
    }
}
