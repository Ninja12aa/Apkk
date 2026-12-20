package p357w7;

import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetaDataStore.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends JSONObject {
    public g(String str) throws JSONException {
        put(Constants.USER_ID, str);
    }
}
