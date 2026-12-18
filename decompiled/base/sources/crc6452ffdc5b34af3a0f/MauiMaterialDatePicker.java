package crc6452ffdc5b34af3a0f;

import android.content.Context;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MauiMaterialDatePicker extends TextInputEditText implements IGCUserPeer, View.OnClickListener {
    private ArrayList refList;

    private native MovementMethod n_getDefaultMovementMethod();

    private native void n_onClick(View view);

    public MauiMaterialDatePicker(Context context) {
        super(context);
        if (getClass() == MauiMaterialDatePicker.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialDatePicker, Microsoft.Maui", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    public MauiMaterialDatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (getClass() == MauiMaterialDatePicker.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialDatePicker, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android", this, new Object[]{context, attributeSet});
        }
    }

    public MauiMaterialDatePicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getClass() == MauiMaterialDatePicker.class) {
            TypeManager.Activate("Microsoft.Maui.Platform.MauiMaterialDatePicker, Microsoft.Maui", "Android.Content.Context, Mono.Android:Android.Util.IAttributeSet, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, attributeSet, Integer.valueOf(i)});
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public MovementMethod getDefaultMovementMethod() {
        return n_getDefaultMovementMethod();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback.onClick_enter(view);
        try {
            n_onClick(view);
        } finally {
            Callback.onClick_exit();
        }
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
