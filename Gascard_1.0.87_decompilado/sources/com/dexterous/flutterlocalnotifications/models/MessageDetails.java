package com.dexterous.flutterlocalnotifications.models;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class MessageDetails implements Serializable {
    public String dataMimeType;
    public String dataUri;
    public PersonDetails person;
    public String text;
    public Long timestamp;

    public MessageDetails(String str, Long l4, PersonDetails personDetails, String str2, String str3) {
        this.text = str;
        this.timestamp = l4;
        this.person = personDetails;
        this.dataMimeType = str2;
        this.dataUri = str3;
    }
}
