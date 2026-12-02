package com.freshchat.consumer.sdk.beans;

/* loaded from: classes3.dex */
public class Participant {
    private String alias;
    private String firstName;
    private String lastName;
    private String profilePicUrl;

    public String getAlias() {
        return this.alias;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getProfilePicUrl() {
        return this.profilePicUrl;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setProfilePicUrl(String str) {
        this.profilePicUrl = str;
    }

    public String toString() {
        return "Participant{alias='" + this.alias + "', firstName='" + this.firstName + "', lastName='" + this.lastName + "', profilePicUrl='" + this.profilePicUrl + "'}";
    }
}
