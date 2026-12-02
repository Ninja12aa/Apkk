package company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class ChargeFrequency extends BaseBean {
    private int time;
    private boolean unlimited;

    public int getTime() {
        return this.time;
    }

    public boolean isUnlimited() {
        return this.unlimited;
    }

    public void setTime(int i6) {
        this.time = i6;
    }

    public void setUnlimited(boolean z6) {
        this.unlimited = z6;
    }
}
