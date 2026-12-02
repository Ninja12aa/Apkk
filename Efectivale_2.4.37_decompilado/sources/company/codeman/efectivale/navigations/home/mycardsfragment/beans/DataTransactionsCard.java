package company.codeman.efectivale.navigations.home.mycardsfragment.beans;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class DataTransactionsCard implements Parcelable {
    public static final Parcelable.Creator<DataTransactionsCard> CREATOR = new Parcelable.Creator<DataTransactionsCard>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataTransactionsCard createFromParcel(Parcel parcel) {
            return new DataTransactionsCard(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataTransactionsCard[] newArray(int i6) {
            return new DataTransactionsCard[i6];
        }
    };
    private float amount;
    private float balance;
    private String date;
    private String descripction;
    private int idProject;
    private int idTransaction;
    private int status;

    public DataTransactionsCard() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAmount() {
        return this.amount;
    }

    public float getBalance() {
        return this.balance;
    }

    public String getDate() {
        return this.date;
    }

    public String getDescripction() {
        return this.descripction;
    }

    public int getIdProject() {
        return this.idProject;
    }

    public int getIdTransaction() {
        return this.idTransaction;
    }

    public int getStatus() {
        return this.status;
    }

    public void setAmount(float f6) {
        this.amount = f6;
    }

    public void setBalance(float f6) {
        this.balance = f6;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDescripction(String str) {
        this.descripction = str;
    }

    public void setIdProject(int i6) {
        this.idProject = i6;
    }

    public void setIdTransaction(int i6) {
        this.idTransaction = i6;
    }

    public void setStatus(int i6) {
        this.status = i6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeFloat(this.amount);
        parcel.writeFloat(this.balance);
        parcel.writeInt(this.idProject);
        parcel.writeInt(this.idTransaction);
        parcel.writeString(this.descripction);
        parcel.writeString(this.date);
        parcel.writeInt(this.status);
    }

    protected DataTransactionsCard(Parcel parcel) {
        this.amount = parcel.readFloat();
        this.balance = parcel.readFloat();
        this.idProject = parcel.readInt();
        this.idTransaction = parcel.readInt();
        this.descripction = parcel.readString();
        this.date = parcel.readString();
        this.status = parcel.readInt();
    }
}
