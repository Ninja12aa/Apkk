package com.freshchat.consumer.sdk.beans;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.AppEventsConstants;
import com.google.gson.annotations.SerializedName;
import com.huawei.location.nlp.network.OnlineLocationService;

/* loaded from: classes3.dex */
public class BHWorkingDays {

    @SerializedName("5")
    private boolean dayFive;

    @SerializedName(OnlineLocationService.SRC_DEFAULT)
    private boolean dayFour;

    @SerializedName("1")
    private boolean dayOne;

    @SerializedName("6")
    private boolean daySix;

    @SerializedName(ExifInterface.GPS_MEASUREMENT_3D)
    private boolean dayThree;

    @SerializedName(ExifInterface.GPS_MEASUREMENT_2D)
    private boolean dayTwo;

    @SerializedName(AppEventsConstants.EVENT_PARAM_VALUE_NO)
    private boolean dayZero;

    public boolean isWorkingOnDayFive() {
        return this.dayFive;
    }

    public boolean isWorkingOnDayFour() {
        return this.dayFour;
    }

    public boolean isWorkingOnDayOne() {
        return this.dayOne;
    }

    public boolean isWorkingOnDaySix() {
        return this.daySix;
    }

    public boolean isWorkingOnDayThree() {
        return this.dayThree;
    }

    public boolean isWorkingOnDayTwo() {
        return this.dayTwo;
    }

    public boolean isWorkingOnDayZero() {
        return this.dayZero;
    }

    public void setWorkingOnDayFive(boolean z) {
        this.dayFive = z;
    }

    public void setWorkingOnDayFour(boolean z) {
        this.dayFour = z;
    }

    public void setWorkingOnDayOne(boolean z) {
        this.dayOne = z;
    }

    public void setWorkingOnDaySix(boolean z) {
        this.daySix = z;
    }

    public void setWorkingOnDayThree(boolean z) {
        this.dayThree = z;
    }

    public void setWorkingOnDayTwo(boolean z) {
        this.dayTwo = z;
    }

    public void setWorkingOnDayZero(boolean z) {
        this.dayZero = z;
    }
}
