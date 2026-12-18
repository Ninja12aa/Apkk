package com.dynatrace.android.agent.cookie;

import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.data.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class CookieHandler {
    private AgentMode agentMode;
    private CookieWriter cookieWriter;
    private Map cookies;
    private Set domains;
    private final boolean fileDomainCookiesEnabled;
    private Set httpsDomains;
    private CookieProducer producer = new CookieProducer();

    public CookieHandler(Set<String> set, Set<String> set2, boolean z, AgentMode agentMode) {
        this.domains = set;
        this.httpsDomains = set2;
        this.agentMode = agentMode;
        this.fileDomainCookiesEnabled = z;
    }

    public void onAgentStart() {
        this.cookieWriter = new CookieWriter(this.fileDomainCookiesEnabled);
    }

    public synchronized void onSessionStart(Session session, String str) {
        try {
            HashMap hashMap = new HashMap();
            this.cookies = hashMap;
            if (this.agentMode == AgentMode.SAAS) {
                hashMap.put("dtAdkSettings", "dtAdkSettings=" + this.producer.createAdkSettingsCookie(session));
            }
            if (session.getPrivacyRules().allowUserRelatedCookies()) {
                this.cookies.put("dtAdk", "dtAdk=" + this.producer.createAdkCookie(session, str));
                if (this.agentMode == AgentMode.APP_MON) {
                    this.cookies.put("dtCookie", "dtCookie=" + this.producer.createDtCookie(session.visitorId, session.sessionId));
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add("dtAdk");
                if (this.agentMode == AgentMode.APP_MON) {
                    arrayList.add("dtCookie");
                }
                this.cookieWriter.removeCookies(this.domains, arrayList);
                this.cookieWriter.removeCookies(this.httpsDomains, arrayList);
            }
            if (!this.cookies.isEmpty()) {
                this.cookieWriter.writeCookies(this.domains, this.cookies.values(), false);
                this.cookieWriter.writeCookies(this.httpsDomains, this.cookies.values(), true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onTrafficControlUpdate(Session session) {
        if (this.agentMode == AgentMode.SAAS) {
            String str = "dtAdkSettings=" + this.producer.createAdkSettingsCookie(session);
            this.cookies.put("dtAdkSettings", str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            this.cookieWriter.writeCookies(this.domains, arrayList, false);
            this.cookieWriter.writeCookies(this.httpsDomains, arrayList, true);
        }
    }

    public synchronized void restoreCookies() {
        Map map = this.cookies;
        if (map != null && !map.isEmpty()) {
            this.cookieWriter.writeCookies(this.domains, this.cookies.values(), false);
            this.cookieWriter.writeCookies(this.httpsDomains, this.cookies.values(), true);
        }
    }
}
