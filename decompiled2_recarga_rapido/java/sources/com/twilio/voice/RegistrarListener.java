package com.twilio.voice;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public interface RegistrarListener {
    void onError(RegistrationException registrationException);

    void onSuccess(String str);
}
