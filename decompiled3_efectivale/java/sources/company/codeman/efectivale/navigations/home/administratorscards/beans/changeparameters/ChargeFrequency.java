package company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
