package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class BaseResponse extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<BaseResponse> CREATOR = new Parcelable.Creator<BaseResponse>() { // from class: company.codeman.efectivale.base.BaseResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseResponse createFromParcel(Parcel parcel) {
            return new BaseResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseResponse[] newArray(int i6) {
            return new BaseResponse[i6];
        }
    };
    private int codeResponse;
    private List<String> extras;
    private String message;

    public BaseResponse() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCodeResponse() {
        return this.codeResponse;
    }

    public List<String> getExtras() {
        return this.extras;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCodeResponse(int i6) {
        this.codeResponse = i6;
    }

    public void setExtras(List<String> list) {
        this.extras = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.codeResponse);
        parcel.writeString(this.message);
        parcel.writeStringList(this.extras);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseResponse(Parcel parcel) {
        super(parcel);
        this.codeResponse = parcel.readInt();
        this.message = parcel.readString();
        this.extras = parcel.createStringArrayList();
    }
}
