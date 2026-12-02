package zendesk.messaging.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.ImageViewCompat;
import zendesk.commonui.UiUtils;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.R;

/* loaded from: classes3.dex */
public class MessageStatusView extends AppCompatImageView {
    private int deliveredIconColor;
    private int failedIconColor;
    private int pendingIconColor;

    public MessageStatusView(Context context) {
        super(context);
        init();
    }

    public MessageStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public MessageStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.deliveredIconColor = UiUtils.themeAttributeToColor(R.attr.colorPrimary, getContext(), R.color.zui_color_primary);
        this.failedIconColor = UiUtils.resolveColor(R.color.zui_error_text_color, getContext());
        this.pendingIconColor = UiUtils.resolveColor(R.color.zui_cell_pending_indicator_color, getContext());
    }

    /* renamed from: zendesk.messaging.ui.MessageStatusView$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$messaging$MessagingItem$Query$Status;

        static {
            int[] iArr = new int[MessagingItem.Query.Status.values().length];
            $SwitchMap$zendesk$messaging$MessagingItem$Query$Status = iArr;
            try {
                iArr[MessagingItem.Query.Status.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem.Query.Status.FAILED_NO_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem.Query.Status.DELIVERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$messaging$MessagingItem$Query$Status[MessagingItem.Query.Status.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void setStatus(MessagingItem.Query.Status status) {
        int i = AnonymousClass1.$SwitchMap$zendesk$messaging$MessagingItem$Query$Status[status.ordinal()];
        if (i == 1 || i == 2) {
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(this.failedIconColor));
            setImageResource(R.drawable.zui_ic_status_fail);
        } else if (i == 3) {
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(this.deliveredIconColor));
            setImageResource(R.drawable.zui_ic_status_sent);
        } else if (i == 4) {
            ImageViewCompat.setImageTintList(this, ColorStateList.valueOf(this.pendingIconColor));
            setImageResource(R.drawable.zui_ic_status_pending);
        } else {
            setImageResource(0);
        }
    }
}
