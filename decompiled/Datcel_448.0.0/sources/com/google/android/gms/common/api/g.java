package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.InterfaceC0569d;
import com.google.android.gms.common.internal.InterfaceC0570e;
import com.google.android.gms.common.internal.InterfaceC0578m;
import java.util.Set;
import u3.C1285d;

/* loaded from: classes.dex */
public interface g extends b {
    void connect(InterfaceC0569d interfaceC0569d);

    void disconnect(String str);

    C1285d[] getAvailableFeatures();

    String getEndpointPackageName();

    String getLastDisconnectMessage();

    int getMinApkVersion();

    void getRemoteService(InterfaceC0578m interfaceC0578m, Set set);

    Set getScopesForConnectionlessNonSignIn();

    boolean isConnected();

    boolean isConnecting();

    void onUserSignOut(InterfaceC0570e interfaceC0570e);

    boolean requiresGooglePlayServices();

    boolean requiresSignIn();
}
