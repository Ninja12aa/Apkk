package com.google.firebase.sessions;

import a5.o;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SessionGenerator {
    private final TimeProvider timeProvider;
    private final UuidGenerator uuidGenerator;

    public SessionGenerator(TimeProvider timeProvider, UuidGenerator uuidGenerator) {
        l.f(timeProvider, "timeProvider");
        l.f(uuidGenerator, "uuidGenerator");
        this.timeProvider = timeProvider;
        this.uuidGenerator = uuidGenerator;
    }

    private final String generateSessionId() {
        String uuid = this.uuidGenerator.next().toString();
        l.e(uuid, "toString(...)");
        String lowerCase = o.k(uuid, "-", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING).toLowerCase(Locale.ROOT);
        l.e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final SessionDetails generateNewSession(SessionDetails sessionDetails) {
        String str;
        String generateSessionId = generateSessionId();
        if (sessionDetails == null || (str = sessionDetails.getFirstSessionId()) == null) {
            str = generateSessionId;
        }
        return new SessionDetails(generateSessionId, str, sessionDetails != null ? sessionDetails.getSessionIndex() + 1 : 0, this.timeProvider.currentTime().getUs());
    }
}
