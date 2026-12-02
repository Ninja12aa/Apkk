package zendesk.chat;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.zendesk.util.StringUtils;
import javax.inject.Inject;

/* loaded from: classes3.dex */
class SharedPreferencesStorage implements BaseStorage {
    private final Gson gson;
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public SharedPreferencesStorage(SharedPreferences sharedPreferences, Gson gson) {
        this.sharedPreferences = sharedPreferences;
        this.gson = gson;
    }

    @Override // zendesk.chat.BaseStorage
    public void put(String str, String str2) {
        if (StringUtils.hasLength(str)) {
            this.sharedPreferences.edit().putString(str, str2).apply();
        }
    }

    @Override // zendesk.chat.BaseStorage
    public void put(String str, Object obj) {
        if (StringUtils.hasLength(str)) {
            put(str, obj != null ? this.gson.toJson(obj) : null);
        }
    }

    @Override // zendesk.chat.BaseStorage
    public String get(String str) {
        return this.sharedPreferences.getString(str, null);
    }

    @Override // zendesk.chat.BaseStorage
    public <E> E get(String str, Class<E> cls) {
        return (E) this.gson.fromJson(get(str), (Class) cls);
    }

    @Override // zendesk.chat.BaseStorage
    public void remove(String str) {
        if (StringUtils.hasLength(str)) {
            this.sharedPreferences.edit().remove(str).apply();
        }
    }

    @Override // zendesk.chat.BaseStorage
    public void clear() {
        this.sharedPreferences.edit().clear().apply();
    }
}
