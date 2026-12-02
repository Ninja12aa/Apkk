package zendesk.messaging.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class MessagingCellProps {
    private final int avatarVisibility;
    private final int cellSpacing;
    private final int labelVisibility;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessagingCellProps(int i, int i2, int i3) {
        this.labelVisibility = i;
        this.cellSpacing = i2;
        this.avatarVisibility = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void apply(View view) {
        apply(view, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void apply(View view, View view2) {
        apply(view, view2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void apply(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(this.labelVisibility);
        }
        if (view3 != null) {
            view3.setVisibility(this.avatarVisibility);
        }
        ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin = this.cellSpacing;
        view.requestLayout();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MessagingCellProps messagingCellProps = (MessagingCellProps) obj;
        return this.labelVisibility == messagingCellProps.labelVisibility && this.cellSpacing == messagingCellProps.cellSpacing;
    }

    public int hashCode() {
        return (this.labelVisibility * 31) + this.cellSpacing;
    }
}
