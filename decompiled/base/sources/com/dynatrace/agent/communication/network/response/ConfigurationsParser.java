package com.dynatrace.agent.communication.network.response;

import com.dynatrace.agent.communication.LocalServerData;
import com.dynatrace.agent.communication.api.ServerDataUpdate;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.android.agent.conf.ReplayConfiguration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationParser;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: ConfigurationsParser.kt */
/* loaded from: classes.dex */
public final class ConfigurationsParser {
    private final ServerConfigurationParser v3configParser;
    private final ServerConfigurationManagerV4 v4configParser;

    public ConfigurationsParser(ServerConfigurationParser v3configParser, ServerConfigurationManagerV4 v4configParser) {
        Intrinsics.checkNotNullParameter(v3configParser, "v3configParser");
        Intrinsics.checkNotNullParameter(v4configParser, "v4configParser");
        this.v3configParser = v3configParser;
        this.v4configParser = v4configParser;
    }

    public final ServerDataUpdate parse$com_dynatrace_agent_release(String jsonBody, LocalServerData serverData, EndPointInfo endPointInfo) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        Intrinsics.checkNotNullParameter(endPointInfo, "endPointInfo");
        ParsedResponse parseResponseOrNull$com_dynatrace_agent_release = this.v4configParser.parseResponseOrNull$com_dynatrace_agent_release(serverData.getConfig().getRevision(), endPointInfo.getApplicationId(), jsonBody);
        if (parseResponseOrNull$com_dynatrace_agent_release == null) {
            return null;
        }
        try {
            return new ServerDataUpdate(parseResponseOrNull$com_dynatrace_agent_release.getState(), parseResponseOrNull$com_dynatrace_agent_release.getConfiguration(), fromJSON(serverData.getConfigV3(), jsonBody));
        } catch (Exception e) {
            Utility.devLog("dtxCommunication", "config v3 parsing: invalid JSON", e);
            return null;
        }
    }

    private final ServerConfiguration fromJSON(ServerConfiguration serverConfiguration, String str) {
        ServerConfiguration.Builder newBuilder;
        Object nextValue = new JSONTokener(str).nextValue();
        Intrinsics.checkNotNull(nextValue, "null cannot be cast to non-null type org.json.JSONObject");
        JSONObject jSONObject = (JSONObject) nextValue;
        JSONObject jSONObject2 = jSONObject.getJSONObject("dynamicConfig");
        if (!jSONObject2.has("bp3Config")) {
            Utility.devLog("dtxCommunication", "config v3 parsing: BPv3 config missing");
            return null;
        }
        boolean z = jSONObject.has("revision") && jSONObject.has("appConfig") && jSONObject.has("environmentConfig");
        Long longOrNull = JsonExtensionKt.getLongOrNull(jSONObject, "revision");
        if (!z || longOrNull == null || longOrNull.longValue() <= serverConfiguration.getTimestamp()) {
            newBuilder = serverConfiguration.newBuilder(true);
        } else {
            newBuilder = ServerConfiguration.builder();
            newBuilder.withTimestamp(longOrNull.longValue());
            ReplayConfiguration.Builder builder = ReplayConfiguration.builder();
            this.v3configParser.parseMobileAgentConfigV3(newBuilder, builder, jSONObject.getJSONObject("environmentConfig").getJSONObject("bp3Config"));
            this.v3configParser.parseAppConfigV3(newBuilder, builder, jSONObject.getJSONObject("appConfig").getJSONObject("bp3Config"));
            newBuilder.withReplayConfiguration(builder.build());
        }
        this.v3configParser.parseDynamicConfigV3(newBuilder, jSONObject2.getJSONObject("bp3Config"));
        return newBuilder.build();
    }
}
