package j5;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class p extends RadioGroup implements c1, d3.g, RadioGroup.OnCheckedChangeListener, d3.d {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f29668a;

    /* renamed from: b, reason: collision with root package name */
    private int f29669b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f29670c;

    /* renamed from: d, reason: collision with root package name */
    private k3.w f29671d;

    /* renamed from: e, reason: collision with root package name */
    private p3.j f29672e;

    public p(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f29668a = cVar;
        this.f29670c = true;
        setOnCheckedChangeListener(this);
        setLayoutDefinition(wVar);
        setLayoutParams(new RadioGroup.LayoutParams(-1, -2));
    }

    private RadioButton f(String str, String str2) {
        androidx.appcompat.widget.w wVar = new androidx.appcompat.widget.w(getContext());
        wVar.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i10 = this.f29669b;
        this.f29669b = i10 + 1;
        wVar.setId(i10);
        wVar.setTag(str);
        g4.q.b(wVar, str2, this.f29671d);
        return wVar;
    }

    private void setLayoutDefinition(k3.w wVar) {
        this.f29671d = wVar;
        g4.m mVar = new g4.m(wVar.b1(), wVar.W0());
        super.setLayoutParams(new RadioGroup.LayoutParams(-1, -1));
        setOrientationFrom(wVar.W0());
        for (int i10 = 0; i10 < mVar.h(); i10++) {
            g4.r b10 = mVar.b(i10);
            addView(f(b10.f28146a, b10.f28147b));
        }
    }

    private void setOrientationFrom(k3.m mVar) {
        setOrientation(0);
        if (mVar != null) {
            String k10 = mVar.k("@ControlDirection");
            if (g0.f34473r.i(k10)) {
                if (k10.equalsIgnoreCase("Vertical")) {
                    setOrientation(1);
                } else if (k10.equalsIgnoreCase("Horizontal")) {
                    setOrientation(0);
                }
            }
        }
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f29672e = jVar;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            n5.t.N((RadioButton) getChildAt(i10), jVar);
        }
    }

    public k3.w getDefinition() {
        return this.f29671d;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return getTag().toString();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        RadioButton radioButton = (RadioButton) findViewById(getCheckedRadioButtonId());
        return radioButton != null ? (String) radioButton.getTag() : "";
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        setFocusable(false);
        setEnabled(false);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i10) {
        d5.c cVar = this.f29668a;
        if (cVar != null) {
            cVar.x(this, this.f29670c);
        }
    }

    @Override // d3.d
    public q.b r(String str) {
        if (PropertiesTypeAPI.PROPERTY_COUNT.equalsIgnoreCase(str)) {
            return q.b.E(getChildCount());
        }
        return null;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            arrayList.add(getChildAt(i10));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setEnabled(z10);
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        RadioButton radioButton = (RadioButton) findViewWithTag(str);
        this.f29670c = false;
        if (radioButton == null) {
            clearCheck();
        } else {
            super.check(radioButton.getId());
        }
        this.f29670c = true;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        int h10;
        String charSequence;
        if ("AddItem".equalsIgnoreCase(str) && list.size() >= 1 && list.size() <= 3) {
            String l10 = ((q.b) list.get(0)).l();
            if (l10 != null) {
                String l11 = list.size() == 1 ? l10 : ((q.b) list.get(1)).l();
                for (int i10 = 0; i10 < getChildCount(); i10++) {
                    RadioButton radioButton = (RadioButton) getChildAt(i10);
                    if (l10.equals(radioButton.getTag())) {
                        g4.q.b(radioButton, l11, this.f29671d);
                        return null;
                    }
                }
                RadioButton f10 = f(l10, l11);
                p3.j jVar = this.f29672e;
                if (jVar != null) {
                    n5.t.N(f10, jVar);
                }
                if (list.size() >= 3) {
                    int h11 = ((q.b) list.get(2)).h() - 1;
                    if (h11 < 0) {
                        addView(f10, 0);
                    } else if (h11 < getChildCount()) {
                        addView(f10, h11);
                    }
                }
                addView(f10);
            }
        } else if ("RemoveItem".equalsIgnoreCase(str) && list.size() == 1) {
            int h12 = ((q.b) list.get(0)).h() - 1;
            if (h12 >= 0 && h12 < getChildCount()) {
                removeViewAt(h12);
            }
        } else if (PropertiesTypeAPI.METHOD_CLEAR.equalsIgnoreCase(str) && list.size() == 0) {
            removeAllViews();
        } else if (PropertyTypeAPI.PROPERTY_VALUE.equalsIgnoreCase(str) && list.size() == 1) {
            int h13 = ((q.b) list.get(0)).h() - 1;
            if (h13 >= 0 && h13 < getChildCount()) {
                charSequence = (String) getChildAt(h13).getTag();
                return q.b.G(charSequence);
            }
        } else if ("Text".equalsIgnoreCase(str) && list.size() == 1 && (h10 = ((q.b) list.get(0)).h() - 1) >= 0 && h10 < getChildCount()) {
            charSequence = ((RadioButton) getChildAt(h10)).getText().toString();
            return q.b.G(charSequence);
        }
        return null;
    }
}
