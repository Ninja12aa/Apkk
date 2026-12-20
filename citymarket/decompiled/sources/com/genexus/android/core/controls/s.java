package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Rect;
import com.genexus.android.websockets.WebSocketClient;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public class s extends q {
    private String A;
    private String B;
    private boolean C;

    /* renamed from: y, reason: collision with root package name */
    private final String f6987y;

    /* renamed from: z, reason: collision with root package name */
    private final int f6988z;

    public s(Context context, d5.c cVar, k3.w wVar) {
        super(context, cVar, wVar);
        this.A = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        this.B = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        setInputType(2);
        e3.h b12 = wVar.b1();
        int length = b12.getLength();
        int l10 = b12.l();
        boolean Y0 = b12.Y0();
        String T0 = b12.T0();
        this.f6987y = T0;
        this.f6988z = (length <= 0 || l10 <= 0) ? length : (length - l10) - 1;
        i0(length, l10, Y0, T0);
        this.f6922a = getInputType();
        setUpPasswordInput(getInputType());
        setMaxEms(10);
        if (!wVar.o1().equals("Float") || (wVar.Q0() == 0 && wVar.getThemeClass() != null && wVar.getThemeClass().q1() == 8388613)) {
            setGravity(8388613);
        }
    }

    private void g0(String str) {
        BigDecimal d10;
        if (!u3.g0.f34473r.i(str)) {
            str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        }
        if (u3.g0.f34473r.i(this.f6987y)) {
            try {
                d10 = new BigDecimal(str);
            } catch (NumberFormatException unused) {
                d10 = g3.t.d(str);
            }
            this.B = d10.toPlainString();
            if (h0(d10) <= this.f6988z) {
                str = y3.l0.c(d10, this.f6987y);
            }
        } else {
            this.B = str;
        }
        this.A = str;
        if (this.A.length() == 0) {
            this.B = "";
        }
        setTextPreservingSelection(this.C ? this.B : this.A);
    }

    private static int h0(BigDecimal bigDecimal) {
        long longValue = bigDecimal.abs().longValue();
        if (longValue == 0) {
            return 1;
        }
        int i10 = 0;
        while (longValue > 0) {
            longValue /= 10;
            i10++;
        }
        return i10;
    }

    private void i0(int i10, int i11, boolean z10, String str) {
        int i12;
        if (i10 <= 0 || i11 <= 0) {
            i12 = i10;
        } else {
            setInputType(getInputType() | 8192);
            i12 = i10 + 1;
        }
        if (i10 > 0 && z10) {
            setInputType(getInputType() | 4096);
            i12++;
        }
        if (x3.v.d(str) && str.length() > i12) {
            i12 = str.length();
        }
        setMaximumLength(i12);
    }

    @Override // com.genexus.android.core.controls.q, d3.f
    public void F() {
        g0(getText().toString());
        super.F();
    }

    @Override // com.genexus.android.core.controls.q, com.genexus.android.core.controls.c1
    public String getGxValue() {
        return u3.g0.f34473r.i(this.B) ? this.B : WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
    }

    @Override // com.genexus.android.core.controls.q
    public boolean getIsPassword() {
        return (getInputType() & 16) == 16;
    }

    @Override // com.genexus.android.core.controls.q, android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        this.C = z10;
        if (z10) {
            setText(this.B);
            selectAll();
        } else {
            g0(getText().toString());
        }
        super.onFocusChanged(z10, i10, rect);
    }

    @Override // com.genexus.android.core.controls.q, com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        super.setGxValue(str);
        this.f6939r = true;
        g0(str);
        Y();
        this.f6939r = false;
    }

    @Override // com.genexus.android.core.controls.q
    public void setIsPassword(boolean z10) {
        setInputType(z10 ? this.f6922a | 16 : this.f6922a);
    }
}
