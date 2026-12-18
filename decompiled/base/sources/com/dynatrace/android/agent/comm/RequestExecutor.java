package com.dynatrace.android.agent.comm;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.Version;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationParser;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* loaded from: classes.dex */
public class RequestExecutor {
    private static final String TAG = Global.LOG_PREFIX + "RequestExecutor";
    private CommHandler commHandler;
    private Configuration configuration;
    private AtomicInteger failedBeaconAttempts = new AtomicInteger(0);
    private String monitor;
    private String serverUrl;
    private ServerConfigurationParser settingsParser;

    public RequestExecutor(CommHandler commHandler, Configuration configuration, ServerConfigurationParser serverConfigurationParser) {
        this.configuration = configuration;
        this.commHandler = commHandler;
        this.settingsParser = serverConfigurationParser;
        if (configuration.mode == AgentMode.SAAS) {
            this.serverUrl = configuration.getServerUrl();
            return;
        }
        this.monitor = AdkSettings.getInstance().preferencesManager.getBeacon();
        this.serverUrl = configuration.getServerUrl() + "/" + this.monitor;
    }

    String getUriParms(ServerConfiguration serverConfiguration, boolean z, int i, long j, int i2) {
        StringBuilder sb = new StringBuilder(this.serverUrl);
        sb.append("?");
        sb.append("type");
        sb.append("=");
        sb.append("m");
        sb.append("&");
        sb.append("srvid");
        sb.append("=");
        sb.append(i);
        sb.append("&");
        sb.append("app");
        sb.append("=");
        sb.append(AdkSettings.appIdEncoded);
        sb.append("&");
        sb.append("va");
        sb.append("=");
        sb.append(Utility.urlEncode(Version.getFullVersion()));
        sb.append("&");
        sb.append("tt");
        sb.append("=");
        sb.append("maandroid");
        sb.append("&");
        sb.append("pt");
        sb.append("=");
        sb.append("0");
        if (this.configuration.mode == AgentMode.SAAS) {
            sb.append("&");
            sb.append("resp");
            sb.append("=");
            sb.append("json");
            sb.append("&");
            sb.append("cts");
            sb.append("=");
            sb.append(serverConfiguration.getTimestamp());
        }
        if (z) {
            sb.append("&");
            sb.append("ns");
            sb.append("=");
            sb.append("1");
        }
        sb.append("&");
        sb.append("si");
        sb.append("=");
        sb.append(j);
        sb.append("_");
        sb.append(i2);
        return sb.toString();
    }

    public ServerConfiguration sendBeacon(ServerConfiguration serverConfiguration, boolean z, int i, Session session) {
        return handleBeaconRequest(serverConfiguration, z, null, i, session.visitorId, session.sessionId, false);
    }

    public ServerConfiguration sendData(ServerConfiguration serverConfiguration, String str, int i, long j, int i2, boolean z) {
        return handleBeaconRequest(serverConfiguration, false, str, i, j, i2, z);
    }

    private ServerConfiguration handleBeaconRequest(ServerConfiguration serverConfiguration, boolean z, String str, int i, long j, int i2, boolean z2) {
        HttpResponse executeRequest = this.commHandler.executeRequest(getUriParms(serverConfiguration, z, i, j, i2), str, z2);
        if (executeRequest.isSuccessful()) {
            return processConfigResponse(serverConfiguration, executeRequest);
        }
        if (executeRequest.responseCode == 404) {
            handleInvalidBeacon();
        }
        throw new InvalidResponseException("invalid response code " + executeRequest.responseCode, executeRequest);
    }

    ServerConfiguration processConfigResponse(ServerConfiguration serverConfiguration, HttpResponse httpResponse) {
        String str;
        if (httpResponse == null || (str = httpResponse.body) == null) {
            throw new InvalidResponseException("no message body", httpResponse);
        }
        if (str.startsWith("{")) {
            if (this.configuration.mode == AgentMode.APP_MON) {
                throw new InvalidResponseException("invalid configuration format", httpResponse);
            }
            try {
                return this.settingsParser.fromJSON(serverConfiguration, httpResponse.body);
            } catch (InvalidConfigurationException | ClassCastException | JSONException e) {
                throw new InvalidResponseException("invalid message protocol", e, httpResponse);
            }
        }
        Map<String, String> parseKeyValueString = Utility.parseKeyValueString(httpResponse.body);
        if (parseKeyValueString == null || !"m".equals(parseKeyValueString.get("type"))) {
            throw new InvalidResponseException("invalid message protocol", httpResponse);
        }
        ServerConfiguration fromMap = this.settingsParser.fromMap(parseKeyValueString, this.configuration.mode);
        if (this.configuration.mode == AgentMode.APP_MON) {
            setMonitor(parseKeyValueString.get("bn"));
        }
        return fromMap;
    }

    private void setMonitor(String str) {
        if (str == null || str.length() <= 0 || this.failedBeaconAttempts.get() > 3) {
            str = "dynaTraceMonitor";
        } else if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Setting dtMonitor: %s attempt: %s ", str, Integer.valueOf(this.failedBeaconAttempts.get())));
        }
        if (str.equals(this.monitor)) {
            return;
        }
        this.monitor = str;
        this.serverUrl = this.configuration.getServerUrl() + "/" + this.monitor;
        AdkSettings.getInstance().preferencesManager.setBeacon(this.monitor);
    }

    public void resetBeaconRetries() {
        this.failedBeaconAttempts.set(0);
    }

    private void handleInvalidBeacon() {
        if (this.configuration.mode != AgentMode.APP_MON || "dynaTraceMonitor".equals(this.monitor)) {
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Resetting beacon signal (%s) to (%s)", this.monitor, "dynaTraceMonitor"));
        }
        this.monitor = "dynaTraceMonitor";
        AdkSettings.getInstance().preferencesManager.removeBeacon();
        this.failedBeaconAttempts.incrementAndGet();
    }
}
