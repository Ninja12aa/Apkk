package com.reactnativecommunity.cookies;

import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.IOException;
import java.net.HttpCookie;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public class CookieManagerModule extends ReactContextBaseJavaModule {
    private static final String CLEAR_BY_NAME_NOT_SUPPORTED = "Cannot remove a single cookie by name on Android";
    private static final String GET_ALL_NOT_SUPPORTED = "Get all cookies not supported for Android (iOS only)";
    private static final boolean HTTP_ONLY_SUPPORTED;
    private static final String INVALID_COOKIE_VALUES = "Unable to add cookie - invalid values";
    private static final String INVALID_DOMAINS = "Cookie URL host %s and domain %s mismatched. The cookie won't set correctly.";
    private static final String INVALID_URL_MISSING_HTTP = "Invalid URL: It may be missing a protocol (ex. http:// or https://).";
    private static final boolean USES_LEGACY_STORE;
    private CookieSyncManager mCookieSyncManager;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCookieManagerAndroid";
    }

    static {
        USES_LEGACY_STORE = Build.VERSION.SDK_INT < 21;
        HTTP_ONLY_SUPPORTED = Build.VERSION.SDK_INT >= 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CookieManagerModule(ReactApplicationContext context) {
        super(context);
        this.mCookieSyncManager = CookieSyncManager.createInstance(context);
    }

    private CookieManager getCookieManager() throws Exception {
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            return cookieManager;
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    @ReactMethod
    public void set(String url, ReadableMap cookie, Boolean useWebKit, final Promise promise) {
        try {
            String rFC6265string = toRFC6265string(makeHTTPCookieObject(url, cookie));
            if (rFC6265string == null) {
                promise.reject(new Exception(INVALID_COOKIE_VALUES));
            } else {
                addCookies(url, rFC6265string, promise);
            }
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    @ReactMethod
    public void setFromResponse(String url, String cookie, final Promise promise) {
        if (cookie == null) {
            promise.reject(new Exception(INVALID_COOKIE_VALUES));
        } else {
            addCookies(url, cookie, promise);
        }
    }

    @ReactMethod
    public void flush(Promise promise) {
        try {
            getCookieManager().flush();
            promise.resolve(true);
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    @ReactMethod
    public void removeSessionCookies(final Promise promise) {
        try {
            getCookieManager().removeSessionCookies(new ValueCallback<Boolean>() { // from class: com.reactnativecommunity.cookies.CookieManagerModule.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(Boolean data) {
                    promise.resolve(data);
                }
            });
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    @ReactMethod
    public void getFromResponse(String url, Promise promise) throws URISyntaxException, IOException {
        promise.resolve(url);
    }

    @ReactMethod
    public void getAll(Boolean useWebKit, Promise promise) {
        promise.reject(new Exception(GET_ALL_NOT_SUPPORTED));
    }

    @ReactMethod
    public void get(String url, Boolean useWebKit, Promise promise) {
        if (isEmpty(url)) {
            promise.reject(new Exception(INVALID_URL_MISSING_HTTP));
            return;
        }
        try {
            promise.resolve(createCookieList(getCookieManager().getCookie(url)));
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    @ReactMethod
    public void clearByName(String url, String name, Boolean useWebKit, final Promise promise) {
        promise.reject(new Exception(CLEAR_BY_NAME_NOT_SUPPORTED));
    }

    @ReactMethod
    public void clearAll(Boolean useWebKit, final Promise promise) {
        try {
            CookieManager cookieManager = getCookieManager();
            if (USES_LEGACY_STORE) {
                cookieManager.removeAllCookie();
                cookieManager.removeSessionCookie();
                this.mCookieSyncManager.sync();
                promise.resolve(true);
            } else {
                cookieManager.removeAllCookies(new ValueCallback<Boolean>() { // from class: com.reactnativecommunity.cookies.CookieManagerModule.2
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(Boolean value) {
                        promise.resolve(value);
                    }
                });
                cookieManager.flush();
            }
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    private void addCookies(String url, String cookieString, final Promise promise) {
        try {
            CookieManager cookieManager = getCookieManager();
            if (USES_LEGACY_STORE) {
                cookieManager.setCookie(url, cookieString);
                this.mCookieSyncManager.sync();
                promise.resolve(true);
            } else {
                cookieManager.setCookie(url, cookieString, new ValueCallback<Boolean>() { // from class: com.reactnativecommunity.cookies.CookieManagerModule.3
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(Boolean value) {
                        promise.resolve(value);
                    }
                });
                cookieManager.flush();
            }
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    private WritableMap createCookieList(String allCookies) throws Exception {
        WritableMap createMap = Arguments.createMap();
        if (!isEmpty(allCookies)) {
            for (String str : allCookies.split(";")) {
                for (HttpCookie httpCookie : HttpCookie.parse(str)) {
                    if (httpCookie != null) {
                        String name = httpCookie.getName();
                        String value = httpCookie.getValue();
                        if (!isEmpty(name) && !isEmpty(value)) {
                            createMap.putMap(name, createCookieData(httpCookie));
                        }
                    }
                }
            }
        }
        return createMap;
    }

    private HttpCookie makeHTTPCookieObject(String url, ReadableMap cookie) throws Exception {
        Date parseDate;
        try {
            String host = new URL(url).getHost();
            if (isEmpty(host)) {
                throw new Exception(INVALID_URL_MISSING_HTTP);
            }
            HttpCookie httpCookie = new HttpCookie(cookie.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), cookie.getString("value"));
            if (cookie.hasKey("domain") && !isEmpty(cookie.getString("domain"))) {
                String string = cookie.getString("domain");
                if (string.startsWith(".")) {
                    string = string.substring(1);
                }
                if (!host.contains(string) && !host.equals(string)) {
                    throw new Exception(String.format(INVALID_DOMAINS, host, string));
                }
                httpCookie.setDomain(string);
            } else {
                httpCookie.setDomain(host);
            }
            if (cookie.hasKey("path") && !isEmpty(cookie.getString("path"))) {
                httpCookie.setPath(cookie.getString("path"));
            }
            if (cookie.hasKey("expires") && !isEmpty(cookie.getString("expires")) && (parseDate = parseDate(cookie.getString("expires"))) != null) {
                httpCookie.setMaxAge(parseDate.getTime());
            }
            if (cookie.hasKey("secure") && cookie.getBoolean("secure")) {
                httpCookie.setSecure(true);
            }
            if (HTTP_ONLY_SUPPORTED && cookie.hasKey("httpOnly") && cookie.getBoolean("httpOnly")) {
                httpCookie.setHttpOnly(true);
            }
            return httpCookie;
        } catch (Exception unused) {
            throw new Exception(INVALID_URL_MISSING_HTTP);
        }
    }

    private WritableMap createCookieData(HttpCookie cookie) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, cookie.getName());
        createMap.putString("value", cookie.getValue());
        createMap.putString("domain", cookie.getDomain());
        createMap.putString("path", cookie.getPath());
        createMap.putBoolean("secure", cookie.getSecure());
        if (HTTP_ONLY_SUPPORTED) {
            createMap.putBoolean("httpOnly", cookie.isHttpOnly());
        }
        long maxAge = cookie.getMaxAge();
        if (maxAge > 0) {
            String formatDate = formatDate(new Date(maxAge));
            if (!isEmpty(formatDate)) {
                createMap.putString("expires", formatDate);
            }
        }
        return createMap;
    }

    private String toRFC6265string(HttpCookie cookie) {
        StringBuilder sb = new StringBuilder();
        sb.append(cookie.getName());
        sb.append('=');
        sb.append(cookie.getValue());
        if (!cookie.hasExpired()) {
            long maxAge = cookie.getMaxAge();
            if (maxAge > 0) {
                String formatDate = formatDate(new Date(maxAge), true);
                if (!isEmpty(formatDate)) {
                    sb.append("; expires=");
                    sb.append(formatDate);
                }
            }
        }
        if (!isEmpty(cookie.getDomain())) {
            sb.append("; domain=");
            sb.append(cookie.getDomain());
        }
        if (!isEmpty(cookie.getPath())) {
            sb.append("; path=");
            sb.append(cookie.getPath());
        }
        if (cookie.getSecure()) {
            sb.append("; secure");
        }
        if (HTTP_ONLY_SUPPORTED && cookie.isHttpOnly()) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    private boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }

    private DateFormat dateFormatter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private DateFormat RFC1123dateFormatter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private Date parseDate(String dateString) {
        return parseDate(dateString, false);
    }

    private Date parseDate(String dateString, boolean rfc1123) {
        try {
            return (rfc1123 ? RFC1123dateFormatter() : dateFormatter()).parse(dateString);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unable to parse date";
            }
            Log.i("Cookies", message);
            return null;
        }
    }

    private String formatDate(Date date) {
        return formatDate(date, false);
    }

    private String formatDate(Date date, boolean rfc1123) {
        try {
            return (rfc1123 ? RFC1123dateFormatter() : dateFormatter()).format(date);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unable to format date";
            }
            Log.i("Cookies", message);
            return null;
        }
    }
}
