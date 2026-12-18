package com.dynatrace.android.agent;

import android.content.Context;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PreferencesManager;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationManager;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class AdkSettings {
    private AgentStateListener agentStateListener;
    private Configuration configuration;
    private Context context;
    private volatile ServerConfiguration serverConfiguration;
    private static final String LOGTAG = Global.LOG_PREFIX + "AdkSettings";
    public static String appIdEncoded = "";
    public static String applName = "";
    public static String applIdentifier = "";
    public static volatile Map customBeaconHeaders = null;
    private static AdkSettings theInstance = new AdkSettings();
    public AtomicBoolean newVisitorSentPending = new AtomicBoolean(false);
    public AtomicBoolean newVisitorSent = new AtomicBoolean(true);
    public int serverId = 1;
    public PreferencesManager preferencesManager = null;
    boolean hybridApp = false;

    private AdkSettings() {
        switchServerConfiguration(new ServerConfiguration.Builder().withServerId(1).build());
    }

    public static AdkSettings getInstance() {
        return theInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getADKName() {
        return "Dynatrace OneAgent (Android)";
    }

    public Context getContext() {
        return this.context;
    }

    public void setup(Configuration configuration, Context context) {
        this.configuration = configuration;
        this.hybridApp = configuration.hybridApp;
        if (context == null || this.context == context.getApplicationContext()) {
            return;
        }
        this.context = context;
        applName = Utility.truncateString(context.getApplicationInfo().loadLabel(this.context.getPackageManager()).toString(), ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        applIdentifier = Utility.truncateString(this.context.getPackageName(), ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        PreferencesManager createPreferencesManager = PreferencesManager.createPreferencesManager(this.context, new ServerConfigurationManager(configuration.appIdEncoded));
        this.preferencesManager = createPreferencesManager;
        this.newVisitorSent.set(createPreferencesManager.getNewVisitorFlag());
    }

    public void setNewVisitorSent(boolean z) {
        this.newVisitorSent.set(z);
        this.preferencesManager.setNewVisitorSent(z);
    }

    public Configuration getConfiguration() {
        return this.configuration;
    }

    public ServerConfiguration getServerConfiguration() {
        return this.serverConfiguration;
    }

    public void switchServerConfiguration(ServerConfiguration serverConfiguration) {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "switching settings: " + serverConfiguration);
        }
        this.serverConfiguration = serverConfiguration;
    }

    public SessionSplitConfiguration getSessionSplitConfiguration() {
        return this.serverConfiguration.getSessionSplitConfiguration();
    }

    public AgentStateListener getAgentStateListener() {
        return this.agentStateListener;
    }

    public void setAgentStateListener(AgentStateListener agentStateListener) {
        this.agentStateListener = agentStateListener;
    }
}
