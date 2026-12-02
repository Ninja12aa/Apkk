package zendesk.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.zendesk.util.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import zendesk.configurations.Configuration;
import zendesk.configurations.ConfigurationHelper;

/* loaded from: classes3.dex */
public class MessagingConfiguration implements Configuration {
    private static final String DEFAULT_AGENT_ID = "ANSWER_BOT";
    private AgentDetails botAgentDetails;
    private final int botAvatarDrawable;
    private final String botLabelString;
    private final int botLabelStringRes;
    private final List<Configuration> configurations;
    private final String engineRegistryKey;
    private final boolean multilineResponseOptionsEnabled;
    private final String toolbarTitle;
    private final int toolbarTitleRes;

    private MessagingConfiguration(Builder builder, String str) {
        this.configurations = builder.configurations;
        this.engineRegistryKey = str;
        this.toolbarTitle = builder.toolbarTitle;
        this.toolbarTitleRes = builder.toolbarTitleRes;
        this.botLabelString = builder.botLabelString;
        this.botLabelStringRes = builder.botLabelStringRes;
        this.botAvatarDrawable = builder.botAvatarDrawable;
        this.multilineResponseOptionsEnabled = builder.multilineResponseOptionsEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Engine> getEngines() {
        return EngineListRegistry.INSTANCE.retrieveEngineList(this.engineRegistryKey);
    }

    @Override // zendesk.configurations.Configuration
    public List<Configuration> getConfigurations() {
        return ConfigurationHelper.get().addSelfIfNotInList(this.configurations, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getToolbarTitle(Resources resources) {
        return StringUtils.hasLength(this.toolbarTitle) ? this.toolbarTitle : resources.getString(this.toolbarTitleRes);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AgentDetails getBotAgentDetails(Resources resources) {
        if (this.botAgentDetails == null) {
            this.botAgentDetails = new AgentDetails(getBotLabelString(resources), DEFAULT_AGENT_ID, true, Integer.valueOf(this.botAvatarDrawable));
        }
        return this.botAgentDetails;
    }

    private String getBotLabelString(Resources resources) {
        return StringUtils.hasLength(this.botLabelString) ? this.botLabelString : resources.getString(this.botLabelStringRes);
    }

    int getBotAvatarDrawable() {
        return this.botAvatarDrawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isMultilineResponseOptionsEnabled() {
        return this.multilineResponseOptionsEnabled;
    }

    /* loaded from: classes3.dex */
    public static class Builder {
        private String botLabelString;
        private String toolbarTitle;
        private List<Configuration> configurations = new ArrayList();
        private List<Engine> engines = new ArrayList();
        private int toolbarTitleRes = R.string.zui_toolbar_title;
        private int botLabelStringRes = R.string.zui_default_bot_name;
        private boolean multilineResponseOptionsEnabled = false;
        private int botAvatarDrawable = R.drawable.zui_avatar_bot_default;

        public Builder withEngines(List<Engine> list) {
            this.engines = list;
            return this;
        }

        public Builder withEngines(Engine... engineArr) {
            this.engines = Arrays.asList(engineArr);
            return this;
        }

        public Builder withToolbarTitleRes(int i) {
            this.toolbarTitleRes = i;
            return this;
        }

        public Builder withToolbarTitle(String str) {
            this.toolbarTitle = str;
            return this;
        }

        public Builder withBotLabelStringRes(int i) {
            this.botLabelStringRes = i;
            return this;
        }

        public Builder withBotLabelString(String str) {
            this.botLabelString = str;
            return this;
        }

        public Builder withBotAvatarDrawable(int i) {
            this.botAvatarDrawable = i;
            return this;
        }

        public Builder withMultilineResponseOptionsEnabled(boolean z) {
            this.multilineResponseOptionsEnabled = z;
            return this;
        }

        public void show(Context context, Configuration... configurationArr) {
            context.startActivity(intent(context, configurationArr));
        }

        public void show(Context context, List<Configuration> list) {
            context.startActivity(intent(context, list));
        }

        public Configuration config(Context context) {
            return new MessagingConfiguration(this, EngineListRegistry.INSTANCE.register(this.engines));
        }

        public Intent intent(Context context, Configuration... configurationArr) {
            return intent(context, Arrays.asList(configurationArr));
        }

        public Intent intent(Context context, List<Configuration> list) {
            this.configurations = list;
            Configuration config = config(context);
            Intent intent = new Intent(context, (Class<?>) MessagingActivity.class);
            ConfigurationHelper.get().addToIntent(intent, config);
            return intent;
        }
    }
}
