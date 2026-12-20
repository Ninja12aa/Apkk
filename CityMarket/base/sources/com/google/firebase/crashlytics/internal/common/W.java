package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import android.system.OsConstants;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
        return (applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM")) || (applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL);
    }
}
