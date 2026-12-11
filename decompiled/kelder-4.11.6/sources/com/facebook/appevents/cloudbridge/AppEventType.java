package com.facebook.appevents.cloudbridge;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public enum AppEventType {
    MOBILE_APP_INSTALL,
    CUSTOM,
    OTHER;

    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final AppEventType invoke(String rawValue) {
            l.f(rawValue, "rawValue");
            return rawValue.equals("MOBILE_APP_INSTALL") ? AppEventType.MOBILE_APP_INSTALL : rawValue.equals("CUSTOM_APP_EVENTS") ? AppEventType.CUSTOM : AppEventType.OTHER;
        }

        private Companion() {
        }
    }
}
