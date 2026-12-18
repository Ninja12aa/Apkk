package crc641a3c7a9fa982c507;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class CustomTypeFaceSpan extends MetricAffectingSpan implements IGCUserPeer {
    private ArrayList refList;

    private native void n_updateDrawState(TextPaint textPaint);

    private native void n_updateMeasureState(TextPaint textPaint);

    public CustomTypeFaceSpan() {
        if (getClass() == CustomTypeFaceSpan.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.CustomTypeFaceSpan, Controls.UserDialogs.Maui", "", this, new Object[0]);
        }
    }

    public CustomTypeFaceSpan(Typeface typeface) {
        if (getClass() == CustomTypeFaceSpan.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.CustomTypeFaceSpan, Controls.UserDialogs.Maui", "Android.Graphics.Typeface, Mono.Android", this, new Object[]{typeface});
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        n_updateMeasureState(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        n_updateDrawState(textPaint);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
