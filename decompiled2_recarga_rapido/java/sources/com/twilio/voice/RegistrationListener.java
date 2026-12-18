package com.twilio.voice;

/* loaded from: classes3.dex */
public interface RegistrationListener {
    void onError(RegistrationException registrationException, String str, String str2);

    void onRegistered(String str, String str2);
}
