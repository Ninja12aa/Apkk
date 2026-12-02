package com.freshchat.consumer.sdk.exception;

/* loaded from: classes3.dex */
public class PermissionNotGrantedException extends SecurityException {
    public PermissionNotGrantedException(String str) {
        super("Permission required by Freshchat SDK not granted (Is " + str + " permission present in your manifest? )");
    }
}
