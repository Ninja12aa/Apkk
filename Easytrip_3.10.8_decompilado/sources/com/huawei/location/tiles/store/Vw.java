package com.huawei.location.tiles.store;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.model.PaymentMethodOptionsParams;
import java.util.List;

/* loaded from: classes5.dex */
public class Vw {

    @SerializedName("tileInfoList")
    private List<FB> Vw;

    @SerializedName(PaymentMethodOptionsParams.Blik.PARAM_CODE)
    private String yn;

    public Vw(String str, List<FB> list) {
        this.yn = str;
        this.Vw = list;
    }

    public List<FB> Vw() {
        return this.Vw;
    }

    public String yn() {
        return this.yn;
    }
}
