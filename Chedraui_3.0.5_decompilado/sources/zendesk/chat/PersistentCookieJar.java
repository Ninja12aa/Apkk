package zendesk.chat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* loaded from: classes3.dex */
class PersistentCookieJar implements CookieJar {
    private final BaseStorage baseStorage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PersistentCookieJar(BaseStorage baseStorage) {
        this.baseStorage = baseStorage;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
        this.baseStorage.put(getStorageEntryKey(httpUrl), new Data(list));
    }

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl httpUrl) {
        Data data = (Data) this.baseStorage.get(getStorageEntryKey(httpUrl), Data.class);
        if (data == null || data.cookies == null) {
            return Collections.emptyList();
        }
        List<Cookie> list = data.cookies;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        long currentTimeMillis = System.currentTimeMillis();
        for (Cookie cookie : list) {
            if (cookie.expiresAt() > currentTimeMillis) {
                arrayList.add(cookie);
            } else {
                z = true;
            }
        }
        if (z) {
            this.baseStorage.put(getStorageEntryKey(httpUrl), new Data(arrayList));
        }
        return arrayList;
    }

    private static String getStorageEntryKey(HttpUrl httpUrl) {
        return String.format("host_cookies: %s", httpUrl.host());
    }

    /* loaded from: classes3.dex */
    private static class Data {
        private final List<Cookie> cookies;

        private Data(List<Cookie> list) {
            this.cookies = list;
        }
    }
}
