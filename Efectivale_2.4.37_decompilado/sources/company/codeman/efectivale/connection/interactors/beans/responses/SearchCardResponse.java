package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.RequestAmount;
import company.codeman.efectivale.connection.interactors.beans.RequestCancellation;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class SearchCardResponse extends BaseResponse {
    private BodyDataSearchCard data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class BodyDataSearchCard extends BaseBean {
        private float balance;
        private String cardNumber;
        private int cardType;
        private int idCard;
        private String image;
        private String maskCard;
        private String name;
        private RequestAmount requestAmount;
        private RequestCancellation requestCancellation;
        private int status;

        public BodyDataSearchCard() {
        }

        public float getBalance() {
            return this.balance;
        }

        public String getCardNumber() {
            return this.cardNumber;
        }

        public int getCardType() {
            return this.cardType;
        }

        public int getIdCard() {
            return this.idCard;
        }

        public String getImage() {
            return this.image;
        }

        public String getMaskCard() {
            return this.maskCard;
        }

        public String getName() {
            return this.name;
        }

        public RequestAmount getRequestAmount() {
            return this.requestAmount;
        }

        public RequestCancellation getRequestCancellation() {
            return this.requestCancellation;
        }

        public int getStatus() {
            return this.status;
        }

        public void setBalance(float f6) {
            this.balance = f6;
        }

        public void setCardNumber(String str) {
            this.cardNumber = str;
        }

        public void setCardType(int i6) {
            this.cardType = i6;
        }

        public void setIdCard(int i6) {
            this.idCard = i6;
        }

        public void setImage(String str) {
            this.image = str;
        }

        public void setMaskCard(String str) {
            this.maskCard = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setRequestAmount(RequestAmount requestAmount) {
            this.requestAmount = requestAmount;
        }

        public void setRequestCancellation(RequestCancellation requestCancellation) {
            this.requestCancellation = requestCancellation;
        }

        public void setStatus(int i6) {
            this.status = i6;
        }
    }

    public BodyDataSearchCard getData() {
        return this.data;
    }

    public void setData(BodyDataSearchCard bodyDataSearchCard) {
        this.data = bodyDataSearchCard;
    }
}
