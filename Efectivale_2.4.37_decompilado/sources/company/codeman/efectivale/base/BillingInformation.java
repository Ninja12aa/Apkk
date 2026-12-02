package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class BillingInformation extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<BillingInformation> CREATOR = new Parcelable.Creator<BillingInformation>() { // from class: company.codeman.efectivale.base.BillingInformation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BillingInformation createFromParcel(Parcel parcel) {
            return new BillingInformation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BillingInformation[] newArray(int i6) {
            return new BillingInformation[i6];
        }
    };
    private String companyAddress;
    private String companyName;
    private String productMail;
    private String rfc;

    public BillingInformation() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCompanyAddress() {
        return this.companyAddress;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public String getProductMail() {
        return this.productMail;
    }

    public String getRfc() {
        return this.rfc;
    }

    public void setCompanyAddress(String str) {
        this.companyAddress = str;
    }

    public void setCompanyName(String str) {
        this.companyName = str;
    }

    public void setProductMail(String str) {
        this.productMail = str;
    }

    public void setRfc(String str) {
        this.rfc = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.companyName);
        parcel.writeString(this.rfc);
        parcel.writeString(this.companyAddress);
        parcel.writeString(this.productMail);
    }

    protected BillingInformation(Parcel parcel) {
        this.companyName = parcel.readString();
        this.rfc = parcel.readString();
        this.companyAddress = parcel.readString();
        this.productMail = parcel.readString();
    }
}
