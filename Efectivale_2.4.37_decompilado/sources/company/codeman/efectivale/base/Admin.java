package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class Admin extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<Admin> CREATOR = new Parcelable.Creator<Admin>() { // from class: company.codeman.efectivale.base.Admin.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Admin createFromParcel(Parcel parcel) {
            return new Admin(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Admin[] newArray(int i6) {
            return new Admin[i6];
        }
    };
    private String city;
    private String employeeNumber;
    private String jobTitle;
    private String lastName;
    private String name;
    private String number;
    private String street;
    private String suburb;
    private int userType;
    private String zipCode;

    public Admin() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCity() {
        return this.city;
    }

    public String getEmployeeNumber() {
        return this.employeeNumber;
    }

    public String getJobTitle() {
        return this.jobTitle;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getName() {
        return this.name;
    }

    public String getNumber() {
        return this.number;
    }

    public String getStreet() {
        return this.street;
    }

    public String getSuburb() {
        return this.suburb;
    }

    public int getUserType() {
        return this.userType;
    }

    public String getZipCode() {
        return this.zipCode;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setEmployeeNumber(String str) {
        this.employeeNumber = str;
    }

    public void setJobTitle(String str) {
        this.jobTitle = str;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setStreet(String str) {
        this.street = str;
    }

    public void setSuburb(String str) {
        this.suburb = str;
    }

    public void setUserType(int i6) {
        this.userType = i6;
    }

    public void setZipCode(String str) {
        this.zipCode = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.userType);
        parcel.writeString(this.name);
        parcel.writeString(this.lastName);
        parcel.writeString(this.jobTitle);
        parcel.writeString(this.street);
        parcel.writeString(this.number);
        parcel.writeString(this.suburb);
        parcel.writeString(this.zipCode);
        parcel.writeString(this.city);
        parcel.writeString(this.employeeNumber);
    }

    protected Admin(Parcel parcel) {
        this.userType = parcel.readInt();
        this.name = parcel.readString();
        this.lastName = parcel.readString();
        this.jobTitle = parcel.readString();
        this.street = parcel.readString();
        this.number = parcel.readString();
        this.suburb = parcel.readString();
        this.zipCode = parcel.readString();
        this.city = parcel.readString();
        this.employeeNumber = parcel.readString();
    }
}
