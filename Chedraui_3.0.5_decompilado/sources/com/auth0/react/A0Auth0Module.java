package com.auth0.react;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.Constants;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class A0Auth0Module extends ReactContextBaseJavaModule implements ActivityEventListener {
    private static final String SHA_256 = "SHA-256";
    private static final String US_ASCII = "US-ASCII";
    private Callback callback;
    private final ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "A0Auth0";
    }

    @ReactMethod
    public void hide() {
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    public A0Auth0Module(ReactApplicationContext reactContext) {
        super(reactContext);
        this.reactContext = reactContext;
        reactContext.addActivityEventListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("bundleIdentifier", this.reactContext.getApplicationInfo().packageName);
        return hashMap;
    }

    @ReactMethod
    public void showUrl(String url, boolean closeOnLoad, Callback callback) {
        Activity currentActivity = getCurrentActivity();
        Uri parse = Uri.parse(url);
        this.callback = callback;
        try {
            if (currentActivity != null) {
                AuthenticationActivity.authenticateUsingBrowser(currentActivity, parse);
            } else {
                WritableMap createMap = Arguments.createMap();
                createMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "a0.activity_not_available");
                createMap.putString("error_description", "Android Activity is null.");
                callback.invoke(createMap);
            }
        } catch (ActivityNotFoundException unused) {
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "a0.browser_not_available");
            createMap2.putString("error_description", "No Browser application is installed.");
            callback.invoke(createMap2);
        }
    }

    @ReactMethod
    public void oauthParameters(Callback callback) {
        String generateRandomValue = generateRandomValue();
        WritableMap createMap = Arguments.createMap();
        createMap.putString("verifier", generateRandomValue);
        createMap.putString("code_challenge", generateCodeChallenge(generateRandomValue));
        createMap.putString("code_challenge_method", "S256");
        createMap.putString("state", generateRandomValue());
        callback.invoke(createMap);
    }

    private String getBase64String(byte[] source) {
        return Base64.encodeToString(source, 11);
    }

    byte[] getASCIIBytes(String value) {
        try {
            return value.getBytes(US_ASCII);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("Could not convert string to an ASCII byte array", e);
        }
    }

    byte[] getSHA256(byte[] input) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SHA_256);
            messageDigest.update(input, 0, input.length);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Failed to get SHA-256 signature", e);
        }
    }

    String generateRandomValue() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return getBase64String(bArr);
    }

    String generateCodeChallenge(String codeVerifier) {
        return getBase64String(getSHA256(getASCIIBytes(codeVerifier)));
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        Callback callback = this.callback;
        if (callback == null) {
            return;
        }
        if (resultCode == -1 && requestCode == 1000 && data.getData() != null) {
            callback.invoke(null, data.getData().toString());
        } else {
            WritableMap createMap = Arguments.createMap();
            createMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "a0.session.user_cancelled");
            createMap.putString("error_description", "User cancelled the Auth");
            callback.invoke(createMap);
        }
        this.callback = null;
    }
}
