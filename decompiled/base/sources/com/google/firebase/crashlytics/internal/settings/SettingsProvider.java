package com.google.firebase.crashlytics.internal.settings;

import com.google.android.gms.tasks.Task;

/* loaded from: classes2.dex */
public interface SettingsProvider {
    Task getSettingsAsync();

    Settings getSettingsSync();
}
