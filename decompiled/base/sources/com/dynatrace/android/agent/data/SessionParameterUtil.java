package com.dynatrace.android.agent.data;

import java.security.SecureRandom;

/* compiled from: SessionParameterUtil.kt */
/* loaded from: classes.dex */
public final class SessionParameterUtil {
    public static final SessionParameterUtil INSTANCE = new SessionParameterUtil();
    private static final SecureRandom random = new SecureRandom();

    private SessionParameterUtil() {
    }

    public static final long generateVisitorId() {
        SecureRandom secureRandom = random;
        return secureRandom.nextInt(65536) + (secureRandom.nextInt(65536) << 8) + (secureRandom.nextInt(65536) << 16);
    }
}
