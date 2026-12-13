package X3;

import V.g;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import b0.AbstractC0418b;
import com.google.android.material.chip.Chip;
import com.linn.datcel.R;
import java.util.ArrayList;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class d extends AbstractC0418b {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Chip f7416q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Chip chip, Chip chip2) {
        super(chip2);
        this.f7416q = chip;
    }

    @Override // b0.AbstractC0418b
    public final void l(ArrayList arrayList) {
        f fVar;
        arrayList.add(0);
        Rect rect = Chip.f10340J;
        Chip chip = this.f7416q;
        if (!chip.c() || (fVar = chip.f10352e) == null || !fVar.f7449X || chip.f10355u == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // b0.AbstractC0418b
    public final void o(int i9, g gVar) {
        Rect closeIconTouchBoundsInt;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        CharSequence charSequence = StringUtils.EMPTY;
        if (i9 != 1) {
            accessibilityNodeInfo.setContentDescription(StringUtils.EMPTY);
            accessibilityNodeInfo.setBoundsInParent(Chip.f10340J);
            return;
        }
        Chip chip = this.f7416q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            if (!TextUtils.isEmpty(text)) {
                charSequence = text;
            }
            accessibilityNodeInfo.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, charSequence).trim());
        }
        closeIconTouchBoundsInt = chip.getCloseIconTouchBoundsInt();
        accessibilityNodeInfo.setBoundsInParent(closeIconTouchBoundsInt);
        gVar.b(V.e.f6889e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
