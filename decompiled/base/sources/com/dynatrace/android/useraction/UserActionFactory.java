package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.measurement.MeasurementPoint;

/* loaded from: classes.dex */
public interface UserActionFactory {
    UserAction createUserAction(String str, MeasurementPoint measurementPoint);
}
