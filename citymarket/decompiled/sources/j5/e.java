package j5;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.i1;

/* loaded from: classes.dex */
public class e extends SwitchCompat implements c1, CompoundButton.OnCheckedChangeListener, i1, d3.g {

    /* renamed from: a, reason: collision with root package name */
    private String f29579a;

    /* renamed from: b, reason: collision with root package name */
    private String f29580b;

    /* renamed from: c, reason: collision with root package name */
    private d5.c f29581c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f29582d;

    /* renamed from: e, reason: collision with root package name */
    private k3.w f29583e;

    public e(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f29579a = "";
        this.f29580b = "";
        this.f29581c = null;
        this.f29579a = wVar.W0().k("@SDSwitchCheckedValue");
        this.f29580b = wVar.W0().k("@SDSwitchUncheckedValue");
        this.f29581c = cVar;
        this.f29582d = true;
        this.f29583e = wVar;
        setOnCheckedChangeListener(this);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        if (jVar == null || f.e(jVar)) {
            return;
        }
        Integer t10 = n5.t.t(f.c(jVar));
        Integer t11 = n5.t.t(f.a(jVar));
        Integer t12 = n5.t.t(f.d(jVar));
        Integer t13 = n5.t.t(f.b(jVar));
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[]{-16842912}};
        if (t12 != null && t13 != null) {
            androidx.core.graphics.drawable.a.o(androidx.core.graphics.drawable.a.r(getThumbDrawable()), new ColorStateList(iArr, new int[]{t12.intValue(), t13.intValue()}));
        }
        if (t10 == null || t11 == null) {
            return;
        }
        androidx.core.graphics.drawable.a.o(androidx.core.graphics.drawable.a.r(getTrackDrawable()), new ColorStateList(iArr, new int[]{t10.intValue(), t11.intValue()}));
    }

    @Override // com.genexus.android.core.controls.i1
    public void d() {
        LinearLayout.LayoutParams layoutParams;
        int Q0 = this.f29583e.Q0() & 7;
        int width = Q0 != 1 ? Q0 != 3 ? -1 : getWidth() - getCompoundPaddingRight() : (getWidth() - getCompoundPaddingRight()) / 2;
        if (width < 0 || (layoutParams = (LinearLayout.LayoutParams) n5.d.a(LinearLayout.LayoutParams.class, getLayoutParams())) == null || width == layoutParams.rightMargin) {
            return;
        }
        layoutParams.rightMargin = width;
        setLayoutParams(layoutParams);
    }

    public String getControlName() {
        return this.f29583e.getName();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return (String) getTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return isChecked() ? this.f29579a : this.f29580b;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        setEnabled(false);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        d5.c cVar = this.f29581c;
        if (cVar != null) {
            cVar.x(this, this.f29582d);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        super.setFocusable(z10);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        boolean isChecked = isChecked();
        boolean z10 = str != null && str.equalsIgnoreCase(this.f29579a);
        if (z10 != isChecked) {
            this.f29582d = false;
            setChecked(z10);
            this.f29582d = true;
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
