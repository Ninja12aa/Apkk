package zendesk.messaging.ui;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.view.GravityCompat;
import java.util.Set;
import zendesk.messaging.R;

/* loaded from: classes3.dex */
class MessagePopUpHelper {
    private static final int COPY_MENU_ITEM_INDEX = 0;
    private static final int DELETE_MENU_ITEM_INDEX = 2;
    private static final int RETRY_MENU_ITEM_INDEX = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum Option {
        COPY,
        RETRY,
        DELETE
    }

    MessagePopUpHelper() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void showPopUpMenu(View view, Set<Option> set, MessageActionListener messageActionListener, String str) {
        PopupMenu createPopUpMenu = createPopUpMenu(view, R.menu.zui_message_options_copy_retry_delete, createOnMenuItemClickListener(messageActionListener, str));
        createPopUpMenu.getMenu().getItem(0).setVisible(set.contains(Option.COPY));
        createPopUpMenu.getMenu().getItem(1).setVisible(set.contains(Option.RETRY));
        createPopUpMenu.getMenu().getItem(2).setVisible(set.contains(Option.DELETE));
        createPopUpMenu.show();
    }

    private static PopupMenu createPopUpMenu(View view, int i, PopupMenu.OnMenuItemClickListener onMenuItemClickListener) {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
        popupMenu.inflate(i);
        popupMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        popupMenu.setGravity(GravityCompat.END);
        return popupMenu;
    }

    private static PopupMenu.OnMenuItemClickListener createOnMenuItemClickListener(final MessageActionListener messageActionListener, final String str) {
        if (messageActionListener == null) {
            return null;
        }
        return new PopupMenu.OnMenuItemClickListener() { // from class: zendesk.messaging.ui.MessagePopUpHelper.1
            @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.zui_failed_message_retry) {
                    MessageActionListener.this.retry(str);
                    return true;
                }
                if (menuItem.getItemId() == R.id.zui_failed_message_delete) {
                    MessageActionListener.this.delete(str);
                    return true;
                }
                if (menuItem.getItemId() != R.id.zui_message_copy) {
                    return false;
                }
                MessageActionListener.this.copy(str);
                return true;
            }
        };
    }
}
