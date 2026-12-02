package com.freshchat.consumer.sdk.beans;

import android.os.Parcel;
import android.os.Parcelable;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.q;

/* loaded from: classes3.dex */
public class BotFAQ implements Parcelable {
    public static final Parcelable.Creator<BotFAQ> CREATOR = new Parcelable.Creator<BotFAQ>() { // from class: com.freshchat.consumer.sdk.beans.BotFAQ.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BotFAQ createFromParcel(Parcel parcel) {
            return new BotFAQ(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BotFAQ[] newArray(int i) {
            return new BotFAQ[i];
        }
    };
    private String alias;
    private String contentType;
    private String created;
    private String id;
    private TemplateContentPayloads templateContentPayloads;
    private String templateHash;
    private String updated;

    protected BotFAQ(Parcel parcel) {
        this.id = parcel.readString();
        this.alias = parcel.readString();
        this.contentType = parcel.readString();
        try {
            String readString = parcel.readString();
            if (as.isEmpty(readString)) {
                this.templateContentPayloads = (TemplateContentPayloads) ab.in().fromJson(readString, TemplateContentPayloads.class);
            }
        } catch (Exception e) {
            q.a(e);
        }
        this.created = parcel.readString();
        this.updated = parcel.readString();
        this.templateHash = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAlias() {
        return this.alias;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getCreated() {
        return this.created;
    }

    public String getId() {
        return this.id;
    }

    public TemplateContentPayloads getTemplateContentPayloads() {
        return this.templateContentPayloads;
    }

    public String getTemplateHash() {
        return this.templateHash;
    }

    public String getUpdated() {
        return this.updated;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.alias);
        parcel.writeString(this.contentType);
        parcel.writeString(this.templateContentPayloads != null ? ab.in().toJson(this.templateContentPayloads) : null);
        parcel.writeString(this.created);
        parcel.writeString(this.updated);
        parcel.writeString(this.templateHash);
    }
}
