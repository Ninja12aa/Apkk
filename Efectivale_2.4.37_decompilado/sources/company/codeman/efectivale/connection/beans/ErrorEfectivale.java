package company.codeman.efectivale.connection.beans;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class ErrorEfectivale extends BaseBean {
    public static final Parcelable.Creator<ErrorEfectivale> CREATOR = new Parcelable.Creator<ErrorEfectivale>() { // from class: company.codeman.efectivale.connection.beans.ErrorEfectivale.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ErrorEfectivale createFromParcel(Parcel parcel) {
            return new ErrorEfectivale(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ErrorEfectivale[] newArray(int i6) {
            return new ErrorEfectivale[i6];
        }
    };
    private ErrorBody body;
    private String status;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Keep
    /* loaded from: classes.dex */
    public static class ErrorBody extends BaseBean {
        public static final Parcelable.Creator<ErrorBody> CREATOR = new Parcelable.Creator<ErrorBody>() { // from class: company.codeman.efectivale.connection.beans.ErrorEfectivale.ErrorBody.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ErrorBody createFromParcel(Parcel parcel) {
                return new ErrorBody(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ErrorBody[] newArray(int i6) {
                return new ErrorBody[i6];
            }
        };
        private String message;
        private int rattempts;
        private int rtime;

        public ErrorBody() {
        }

        public String getMessage() {
            return this.message;
        }

        public int getRattempts() {
            return this.rattempts;
        }

        public int getRtime() {
            return this.rtime;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        public void setRattempts(int i6) {
            this.rattempts = i6;
        }

        public void setRtime(int i6) {
            this.rtime = i6;
        }

        @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeString(this.message);
            parcel.writeInt(this.rattempts);
            parcel.writeInt(this.rtime);
        }

        protected ErrorBody(Parcel parcel) {
            super(parcel);
            this.message = parcel.readString();
            this.rattempts = parcel.readInt();
            this.rtime = parcel.readInt();
        }
    }

    public ErrorEfectivale() {
    }

    public ErrorBody getBody() {
        return this.body;
    }

    public String getStatus() {
        return this.status;
    }

    public void setBody(ErrorBody errorBody) {
        this.body = errorBody;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.status);
        parcel.writeParcelable(this.body, i6);
    }

    protected ErrorEfectivale(Parcel parcel) {
        super(parcel);
        this.status = parcel.readString();
        this.body = (ErrorBody) parcel.readParcelable(ErrorBody.class.getClassLoader());
    }
}
