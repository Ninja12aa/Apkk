package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((ApplicationExitInfo) obj).getReason() == 6;
    }
}
