package zendesk.chat;

import com.zendesk.util.StringUtils;

/* loaded from: classes3.dex */
public class VisitorInfo {
    private final String email;
    private final String name;
    private final String phoneNumber;

    public static Builder builder() {
        return new Builder();
    }

    public static Builder builder(VisitorInfo visitorInfo) {
        Builder builder = new Builder();
        if (visitorInfo != null) {
            builder.withName(visitorInfo.name);
            builder.withEmail(visitorInfo.email);
            builder.withPhoneNumber(visitorInfo.phoneNumber);
        }
        return builder;
    }

    private VisitorInfo(String str, String str2, String str3) {
        this.name = str;
        this.email = str2;
        this.phoneNumber = str3;
    }

    public String getName() {
        return StringUtils.ensureEmpty(this.name);
    }

    public String getEmail() {
        return StringUtils.ensureEmpty(this.email);
    }

    public String getPhoneNumber() {
        return StringUtils.ensureEmpty(this.phoneNumber);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VisitorInfo visitorInfo = (VisitorInfo) obj;
        String str = this.name;
        if (str == null ? visitorInfo.name != null : !str.equals(visitorInfo.name)) {
            return false;
        }
        String str2 = this.email;
        if (str2 == null ? visitorInfo.email != null : !str2.equals(visitorInfo.email)) {
            return false;
        }
        String str3 = this.phoneNumber;
        String str4 = visitorInfo.phoneNumber;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.email;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.phoneNumber;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* loaded from: classes3.dex */
    public static class Builder {
        private String email;
        private String name;
        private String phoneNumber;

        private Builder() {
        }

        public Builder withName(String str) {
            this.name = str;
            return this;
        }

        public Builder withEmail(String str) {
            this.email = str;
            return this;
        }

        public Builder withPhoneNumber(String str) {
            this.phoneNumber = str;
            return this;
        }

        public VisitorInfo build() {
            return new VisitorInfo(this.name, this.email, this.phoneNumber);
        }
    }
}
