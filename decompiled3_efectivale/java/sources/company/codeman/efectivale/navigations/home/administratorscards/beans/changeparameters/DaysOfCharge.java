package company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class DaysOfCharge extends BaseBean {
    private boolean allWeek;
    private List<Boolean> days;

    public List<Boolean> getDays() {
        return this.days;
    }

    public boolean isAllWeek() {
        return this.allWeek;
    }

    public void setAllWeek(boolean z6) {
        this.allWeek = z6;
    }

    public void setDays(List<Boolean> list) {
        this.days = list;
    }
}
