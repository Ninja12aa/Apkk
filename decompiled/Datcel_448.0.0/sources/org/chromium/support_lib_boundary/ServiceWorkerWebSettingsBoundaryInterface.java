package org.chromium.support_lib_boundary;

import java.util.Set;

/* loaded from: classes.dex */
public interface ServiceWorkerWebSettingsBoundaryInterface {
    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkLoads();

    int getCacheMode();

    boolean getIncludeCookiesOnIntercept();

    Set<String> getRequestedWithHeaderOriginAllowList();

    void setAllowContentAccess(boolean z8);

    void setAllowFileAccess(boolean z8);

    void setBlockNetworkLoads(boolean z8);

    void setCacheMode(int i9);

    void setIncludeCookiesOnIntercept(boolean z8);

    void setRequestedWithHeaderOriginAllowList(Set<String> set);
}
