package com.dynatrace.android.agent.cookie;

import android.webkit.CookieManager;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
class CookieWriter {
    private static final String LOG_TAG = Global.LOG_PREFIX + "CookieWriter";
    private CookieManager cookieManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CookieWriter(boolean z) {
        init(z);
    }

    private void init(boolean z) {
        if (z) {
            try {
                CookieManager.setAcceptFileSchemeCookies(true);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(LOG_TAG, "unable to access CookieManager", e);
                    return;
                }
                return;
            }
        }
        if (!CookieManager.getInstance().acceptCookie()) {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        this.cookieManager = CookieManager.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeCookies(Set set, Collection collection, boolean z) {
        if (this.cookieManager == null) {
            return;
        }
        if (Global.DEBUG) {
            String str = LOG_TAG;
            Utility.zlogD(str, "domains: " + set.toString());
            Utility.zlogD(str, "cookies: " + collection.toString());
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                CookieManager cookieManager = this.cookieManager;
                if (z) {
                    str3 = str3 + "; secure";
                }
                cookieManager.setCookie(str2, str3);
            }
        }
        this.cookieManager.flush();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeCookies(Set set, Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add(((String) it2.next()) + "=; Max-Age=-1");
            }
        }
        this.cookieManager.flush();
        writeCookies(set, arrayList, false);
    }
}
