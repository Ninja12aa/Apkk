package com.google.firebase.sessions.settings;

import F4.p;
import I4.f;
import b5.C0704a;

/* loaded from: classes.dex */
public interface SettingsProvider {

    public static final class DefaultImpls {
        public static boolean isSettingsStale(SettingsProvider settingsProvider) {
            return false;
        }

        public static Object updateSettings(SettingsProvider settingsProvider, f fVar) {
            return p.f1660a;
        }
    }

    Double getSamplingRate();

    Boolean getSessionEnabled();

    /* renamed from: getSessionRestartTimeout-FghU774 */
    C0704a mo9getSessionRestartTimeoutFghU774();

    boolean isSettingsStale();

    Object updateSettings(f fVar);
}
