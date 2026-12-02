package zendesk.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import zendesk.messaging.R;

/* loaded from: classes3.dex */
public class ActionOptionsView extends LinearLayout implements Updatable<State> {
    private ViewGroup actionOptionsContainer;
    private TextView actionOptionsHeader;
    private AvatarView avatarView;
    private View botLabel;
    private View labelContainer;
    private TextView labelField;

    public ActionOptionsView(Context context) {
        super(context);
        init();
    }

    public ActionOptionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ActionOptionsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        setOrientation(0);
        inflate(getContext(), R.layout.zui_view_action_options_content, this);
        this.avatarView = (AvatarView) findViewById(R.id.zui_agent_message_avatar);
        this.actionOptionsHeader = (TextView) findViewById(R.id.zui_answer_bot_action_options_header);
        this.labelContainer = findViewById(R.id.zui_cell_status_view);
        this.labelField = (TextView) findViewById(R.id.zui_cell_label_text_field);
        this.botLabel = findViewById(R.id.zui_cell_label_supplementary_label);
        this.actionOptionsContainer = (ViewGroup) findViewById(R.id.zui_cell_action_options_container);
    }

    @Override // zendesk.messaging.ui.Updatable
    public void update(State state) {
        this.actionOptionsHeader.setText(state.getHeader());
        this.labelField.setText(state.getLabel());
        this.botLabel.setVisibility(state.isBot() ? 0 : 8);
        updateActionOptions(state.getActionOptions(), state.isEnabled());
        state.getAvatarStateRenderer().render(state.getAvatarState(), this.avatarView);
        state.getProps().apply(this, this.labelContainer, this.avatarView);
    }

    private void updateActionOptions(List<ActionOptionState> list, boolean z) {
        this.actionOptionsContainer.removeAllViews();
        this.actionOptionsContainer.addView(this.actionOptionsHeader);
        LayoutInflater from = LayoutInflater.from(getContext());
        for (ActionOptionState actionOptionState : list) {
            View inflate = from.inflate(R.layout.zui_view_action_option, this.actionOptionsContainer, false);
            ((TextView) inflate.findViewById(R.id.zui_action_option_name)).setText(actionOptionState.getActionOptionName());
            inflate.setOnClickListener(actionOptionState.getOnClickListener());
            if (list.indexOf(actionOptionState) == list.size() - 1) {
                inflate.setBackgroundResource(R.drawable.zui_background_cell_options_footer);
            }
            inflate.setEnabled(z);
            this.actionOptionsContainer.addView(inflate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class State {
        private final List<ActionOptionState> actionOptions;
        private final AvatarState avatarState;
        private final AvatarStateRenderer avatarStateRenderer;
        private final boolean enabled;
        private final String header;
        private boolean isBot;
        private final String label;
        private final MessagingCellProps props;

        public State(String str, String str2, boolean z, MessagingCellProps messagingCellProps, List<ActionOptionState> list, boolean z2, AvatarState avatarState, AvatarStateRenderer avatarStateRenderer) {
            this.header = str;
            this.label = str2;
            this.isBot = z;
            this.props = messagingCellProps;
            this.actionOptions = list;
            this.enabled = z2;
            this.avatarState = avatarState;
            this.avatarStateRenderer = avatarStateRenderer;
        }

        String getHeader() {
            return this.header;
        }

        String getLabel() {
            return this.label;
        }

        boolean isBot() {
            return this.isBot;
        }

        List<ActionOptionState> getActionOptions() {
            return this.actionOptions;
        }

        MessagingCellProps getProps() {
            return this.props;
        }

        boolean isEnabled() {
            return this.enabled;
        }

        AvatarState getAvatarState() {
            return this.avatarState;
        }

        public AvatarStateRenderer getAvatarStateRenderer() {
            return this.avatarStateRenderer;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class ActionOptionState {
        private final String actionOptionName;
        private final View.OnClickListener onClickListener;

        /* JADX INFO: Access modifiers changed from: package-private */
        public ActionOptionState(String str, View.OnClickListener onClickListener) {
            this.actionOptionName = str;
            this.onClickListener = onClickListener;
        }

        String getActionOptionName() {
            return this.actionOptionName;
        }

        View.OnClickListener getOnClickListener() {
            return this.onClickListener;
        }
    }
}
