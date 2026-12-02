package company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
