package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.comm.InvalidConfigurationException;
import com.dynatrace.android.agent.conf.RageTapConfiguration;
import com.dynatrace.android.agent.conf.ReplayConfiguration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.text.ParseException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public class ServerConfigurationManager implements ServerConfigurationParser {
    private static final ServerConfiguration CONFIG_AGENT_ERROR = new ServerConfiguration.Builder().withCaptureOff().withStatus(ServerConfiguration.Status.ERROR).build();
    private static final ServerConfiguration CONFIG_INIT_MEMORY = new ServerConfiguration.Builder().withTimestamp(-1).build();
    private final String appIdEncoded;

    public ServerConfigurationManager(String str) {
        this.appIdEncoded = str;
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    public ServerConfiguration fromJSON(ServerConfiguration serverConfiguration, String str) {
        ServerConfiguration.Builder newBuilder;
        JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
        if (!jSONObject.has("dynamicConfig")) {
            throw new InvalidConfigurationException("The configuration is missing the dynamicConfig block");
        }
        if (!jSONObject.has("timestamp") || !jSONObject.has("appConfig") || !jSONObject.has("mobileAgentConfig")) {
            newBuilder = serverConfiguration.newBuilder(true);
        } else {
            newBuilder = ServerConfiguration.builder();
            try {
                long j = jSONObject.getLong("timestamp");
                if (j <= serverConfiguration.getTimestamp()) {
                    return serverConfiguration;
                }
                newBuilder.withTimestamp(j);
                ReplayConfiguration.Builder builder = ReplayConfiguration.builder();
                parseMobileAgentConfigV3(newBuilder, builder, jSONObject.getJSONObject("mobileAgentConfig"));
                try {
                    parseAppConfigV3(newBuilder, builder, jSONObject.getJSONObject("appConfig"));
                    newBuilder.withReplayConfiguration(builder.build());
                } catch (ParseException unused) {
                    return CONFIG_AGENT_ERROR;
                }
            } catch (JSONException unused2) {
                Utility.devLog("dtxCommunication", "parsing v3 config: timestamp must be of type long");
                return CONFIG_AGENT_ERROR;
            }
        }
        try {
            parseDynamicConfigV3(newBuilder, jSONObject.getJSONObject("dynamicConfig"));
            return newBuilder.build();
        } catch (ParseException unused3) {
            return CONFIG_AGENT_ERROR;
        }
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    public void parseMobileAgentConfigV3(ServerConfiguration.Builder builder, ReplayConfiguration.Builder builder2, JSONObject jSONObject) {
        ServerConfigurationManager serverConfigurationManager;
        JSONObject jSONObject2;
        if (jSONObject.has("maxBeaconSizeKb")) {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
            builder.withMaxBeaconSizeKb(fitOrClosest(jSONObject, "maxBeaconSizeKb", 10, Integer.MAX_VALUE, 150));
        } else {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
        }
        if (jSONObject2.has("selfmonitoring")) {
            builder.withSelfmonitoring(serverConfigurationManager.tryBooleanOrDefault(jSONObject2, "selfmonitoring", true));
        }
        builder.withSessionSplitConfiguration(serverConfigurationManager.parseSessionSplitConfiguration(jSONObject2));
        if (jSONObject2.has("sendIntervalSec")) {
            builder.withSendIntervalSec(serverConfigurationManager.fitOrClosest(jSONObject2, "sendIntervalSec", 10, 120, 120));
        }
        if (jSONObject2.has("maxCachedCrashesCount")) {
            builder.withMaxCachedCrashesCount(serverConfigurationManager.fitOrClosest(jSONObject2, "maxCachedCrashesCount", 0, 100, 0));
        }
        if (jSONObject2.has("rageTapConfig")) {
            builder.withRageTapConfiguration(serverConfigurationManager.parseRageTapConfiguration(jSONObject2.getJSONObject("rageTapConfig")));
        }
        if (jSONObject2.has("replayConfig")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("replayConfig");
            if (jSONObject3.has("protocolVersion")) {
                builder2.withProtocolVersion(serverConfigurationManager.fitOrClosest(jSONObject3, "protocolVersion", 1, 32767, 1));
            }
            if (jSONObject3.has("selfmonitoring")) {
                builder2.withSelfMonitoring(serverConfigurationManager.fitOrClosest(jSONObject3, "selfmonitoring", 0, Integer.MAX_VALUE, 0));
            }
            if (jSONObject3.has("pixelCopy")) {
                builder2.withPixelCopyEnabled(serverConfigurationManager.tryBooleanOrDefault(jSONObject3, "pixelCopy", false));
            }
            if (jSONObject3.has("colorMasking")) {
                builder2.withColorMaskingEnabled(serverConfigurationManager.tryBooleanOrDefault(jSONObject3, "colorMasking", false));
            }
            if (jSONObject3.has("composeEnabled")) {
                builder2.withComposeEnabled(serverConfigurationManager.tryBooleanOrDefault(jSONObject3, "composeEnabled", true));
            }
        }
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    public void parseAppConfigV3(ServerConfiguration.Builder builder, ReplayConfiguration.Builder builder2, JSONObject jSONObject) {
        ServerConfigurationManager serverConfigurationManager;
        JSONObject jSONObject2;
        if (jSONObject.has("applicationId")) {
            if (!this.appIdEncoded.equals(jSONObject.getString("applicationId"))) {
                throw new ParseException("No application id", 0);
            }
        }
        if (jSONObject.has("capture")) {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
            builder.withCapture(serverConfigurationManager.fitOrDefault(jSONObject2, "capture", 0, 1, 1));
        } else {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
        }
        if (jSONObject2.has("trafficControlPercentage")) {
            builder.withTrafficControlPercentage(serverConfigurationManager.fitOrDefault(jSONObject2, "trafficControlPercentage", 1, 100, 100));
        }
        if (jSONObject2.has("gen3Enabled")) {
            builder.withGen3Enabled(serverConfigurationManager.tryBooleanOrDefault(jSONObject2, "gen3Enabled", false));
        }
        if (jSONObject2.has("replayConfig")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("replayConfig");
            if (jSONObject3.has("capture")) {
                builder2.withCapture(serverConfigurationManager.tryBooleanOrDefault(jSONObject3, "capture", false));
            }
            if (jSONObject3.has("crashesEnabled")) {
                builder2.withCrashesEnabled(serverConfigurationManager.tryBooleanOrDefault(jSONObject3, "crashesEnabled", false));
                builder2.withFullSessionConfigReceived(true);
            }
            if (jSONObject3.has("trafficControlPercentage")) {
                builder2.withTrafficControlPercentage(serverConfigurationManager.fitOrDefault(jSONObject3, "trafficControlPercentage", 0, 100, 0, 100));
            }
            if (jSONObject3.has("imageRetentionTimeInMinutes")) {
                builder2.withRetentionTimeInMinutes(serverConfigurationManager.fitOrClosest(jSONObject3, "imageRetentionTimeInMinutes", 0, Integer.MAX_VALUE, 0));
            }
        }
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    public void parseDynamicConfigV3(ServerConfiguration.Builder builder, JSONObject jSONObject) {
        ServerConfigurationManager serverConfigurationManager;
        JSONObject jSONObject2;
        if (jSONObject.has("status") && jSONObject.getString("status").compareToIgnoreCase("ERROR") == 0) {
            throw new ParseException("Error status detected", 0);
        }
        builder.withStatus(ServerConfiguration.Status.OK);
        if (jSONObject.has("multiplicity")) {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
            builder.withMultiplicity(serverConfigurationManager.fitOrDefault(jSONObject2, "multiplicity", 0, Integer.MAX_VALUE, 1));
        } else {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
        }
        if (jSONObject2.has("serverId")) {
            builder.withServerId(serverConfigurationManager.fitOrDefault(jSONObject2, "serverId", 0, Integer.MAX_VALUE, 1));
        }
        if (jSONObject2.has("switchServer")) {
            builder.withSwitchServer(serverConfigurationManager.tryBooleanOrDefault(jSONObject2, "switchServer", false));
        }
    }

    SessionSplitConfiguration parseSessionSplitConfiguration(JSONObject jSONObject) {
        ServerConfigurationManager serverConfigurationManager;
        JSONObject jSONObject2;
        SessionSplitConfiguration.Builder builder = SessionSplitConfiguration.builder();
        if (jSONObject.has("maxSessionDurationMins")) {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
            builder.withMaxSessionDuration(fitOrClosest(jSONObject, "maxSessionDurationMins", 10, Integer.MAX_VALUE, 360));
        } else {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
        }
        if (jSONObject2.has("sessionTimeoutSec")) {
            builder.withInactivityTimeout(serverConfigurationManager.fitOrClosest(jSONObject2, "sessionTimeoutSec", 30, Integer.MAX_VALUE, 600));
        }
        return builder.build();
    }

    RageTapConfiguration parseRageTapConfiguration(JSONObject jSONObject) {
        ServerConfigurationManager serverConfigurationManager;
        JSONObject jSONObject2;
        RageTapConfiguration.Builder builder = RageTapConfiguration.builder();
        if (jSONObject.has("tapDuration")) {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
            builder.withTapDuration(fitOrClosest(jSONObject, "tapDuration", 0, Integer.MAX_VALUE, 100));
        } else {
            serverConfigurationManager = this;
            jSONObject2 = jSONObject;
        }
        if (jSONObject2.has("dispersionRadius")) {
            builder.withDispersionRadius(serverConfigurationManager.fitOrClosest(jSONObject2, "dispersionRadius", 0, Integer.MAX_VALUE, 100));
        }
        if (jSONObject2.has("timespanDifference")) {
            builder.withTimespanDifference(serverConfigurationManager.fitOrClosest(jSONObject2, "timespanDifference", 0, Integer.MAX_VALUE, 300));
        }
        if (jSONObject2.has("minimumNumberOfTaps")) {
            builder.withMinimumNumberOfTaps(serverConfigurationManager.fitOrClosest(jSONObject2, "minimumNumberOfTaps", 3, Integer.MAX_VALUE, 3));
        }
        return builder.build();
    }

    @Override // com.dynatrace.android.agent.conf.ServerConfigurationParser
    public ServerConfiguration fromMap(Map<String, String> map, AgentMode agentMode) {
        ServerConfiguration.Builder builder = new ServerConfiguration.Builder();
        builder.withCapture(Utility.parseInt(map, "cp", 0, 1, 1, true));
        builder.withSendIntervalSec(Utility.parseInt(map, "si", 60, 540, 120));
        builder.withServerId(Utility.parseInt(map, "id", 0, Integer.MAX_VALUE, 1));
        builder.withMaxBeaconSizeKb(Utility.parseInt(map, "bl", 1, Integer.MAX_VALUE, agentMode == AgentMode.APP_MON ? 30 : 150));
        builder.withSessionSplitConfiguration(SessionSplitConfiguration.builder().withInactivityTimeout(Utility.parseInt(map, "st", 0, Integer.MAX_VALUE, 600)).build());
        builder.withTrafficControlPercentage(Utility.parseInt(map, "tc", 1, 100, 100, true));
        builder.withMultiplicity(Utility.parseInt(map, "mp", 0, Integer.MAX_VALUE, 1, true));
        builder.withSelfmonitoring(Utility.parseInt(map, "sm", 0, 1, 1, true) == 1);
        return builder.build();
    }

    private boolean tryBooleanOrDefault(JSONObject jSONObject, String str, boolean z) {
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException unused) {
            Utility.devLog("dtxCommunication", "parsing v3 config: expected JSON property \"" + str + "\" to be a Boolean, but it was not");
            return z;
        }
    }

    private int fitOrDefault(JSONObject jSONObject, String str, int i, int i2, int i3) {
        return fitOrDefault(jSONObject, str, i, i2, i3, i3);
    }

    private int fitOrDefault(JSONObject jSONObject, String str, int i, int i2, int i3, int i4) {
        if (jSONObject.has(str)) {
            try {
                int i5 = jSONObject.getInt(str);
                if (i5 >= i) {
                    return i5 > i2 ? i4 : i5;
                }
            } catch (JSONException unused) {
                Utility.devLog("dtxCommunication", "parsing v3 config: expected JSON property \"" + str + "\" to be an Integer, but it was not");
            }
        }
        return i3;
    }

    private int fitOrClosest(JSONObject jSONObject, String str, int i, int i2, int i3) {
        if (jSONObject.has(str)) {
            try {
                return Math.max(Math.min(jSONObject.getInt(str), i2), i);
            } catch (JSONException unused) {
                Utility.devLog("dtxCommunication", "parsing v3 config: expected JSON property \"" + str + "\" to be an Integer, but it was not");
            }
        }
        return i3;
    }

    public String generateStorableConfiguration(ServerConfiguration serverConfiguration) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mobileAgentConfig", generateMobileAgentConfiguration(serverConfiguration));
        jSONObject.put("appConfig", generateAppConfiguration(serverConfiguration));
        jSONObject.put("dynamicConfig", generateDynamicConfiguration(serverConfiguration));
        jSONObject.put("timestamp", 0L);
        return jSONObject.toString();
    }

    private JSONObject generateMobileAgentConfiguration(ServerConfiguration serverConfiguration) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("maxBeaconSizeKb", serverConfiguration.getMaxBeaconSizeKb());
        jSONObject.put("selfmonitoring", serverConfiguration.isSelfmonitoring());
        SessionSplitConfiguration sessionSplitConfiguration = serverConfiguration.getSessionSplitConfiguration();
        jSONObject.put("maxSessionDurationMins", sessionSplitConfiguration.getMaxSessionDurationMinutes());
        jSONObject.put("sessionTimeoutSec", sessionSplitConfiguration.getInactivityTimeoutSeconds());
        jSONObject.put("sendIntervalSec", serverConfiguration.getSendIntervalSec());
        jSONObject.put("maxCachedCrashesCount", serverConfiguration.getMaxCachedCrashesCount());
        jSONObject.put("rageTapConfig", generateRageTapConfiguration(serverConfiguration));
        jSONObject.put("replayConfig", generateReplayConfigurationMobileAgent(serverConfiguration));
        return jSONObject;
    }

    private JSONObject generateAppConfiguration(ServerConfiguration serverConfiguration) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("replayConfig", generateReplayConfigurationApp(serverConfiguration));
        jSONObject.put("gen3Enabled", serverConfiguration.isGen3Enabled());
        return jSONObject;
    }

    private JSONObject generateReplayConfigurationMobileAgent(ServerConfiguration serverConfiguration) {
        ReplayConfiguration replayConfiguration = serverConfiguration.getReplayConfiguration();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocolVersion", replayConfiguration.getProtocolVersion());
        jSONObject.put("pixelCopy", replayConfiguration.isPixelCopyEnabled());
        jSONObject.put("colorMasking", replayConfiguration.isColorMaskingEnabled());
        jSONObject.put("composeEnabled", replayConfiguration.isComposeEnabled());
        return jSONObject;
    }

    private JSONObject generateReplayConfigurationApp(ServerConfiguration serverConfiguration) {
        ReplayConfiguration replayConfiguration = serverConfiguration.getReplayConfiguration();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("capture", replayConfiguration.isCaptureOn());
        jSONObject.put("imageRetentionTimeInMinutes", replayConfiguration.getRetentionTimeInMinutes());
        if (replayConfiguration.getFullSessionConfigReceived()) {
            jSONObject.put("trafficControlPercentage", replayConfiguration.getTrafficControlPercentage());
            jSONObject.put("crashesEnabled", replayConfiguration.getCrashesEnabled());
        }
        return jSONObject;
    }

    private JSONObject generateRageTapConfiguration(ServerConfiguration serverConfiguration) {
        RageTapConfiguration rageTapConfiguration = serverConfiguration.getRageTapConfiguration();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tapDuration", rageTapConfiguration.getTapDuration());
        jSONObject.put("dispersionRadius", rageTapConfiguration.getDispersionRadius());
        jSONObject.put("timespanDifference", rageTapConfiguration.getTimespanDifference());
        jSONObject.put("minimumNumberOfTaps", rageTapConfiguration.getMinimumNumberOfTaps());
        return jSONObject;
    }

    private JSONObject generateDynamicConfiguration(ServerConfiguration serverConfiguration) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("serverId", serverConfiguration.getServerId());
        return jSONObject;
    }

    public ServerConfiguration fromMemory(String str) {
        ServerConfiguration fromJSON = fromJSON(CONFIG_INIT_MEMORY, str);
        if (fromJSON.getStatus() == ServerConfiguration.Status.OK) {
            return fromJSON;
        }
        throw new InvalidConfigurationException("unexpected status code: " + fromJSON.getStatus());
    }
}
