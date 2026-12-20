package W4;

import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: compiled from: LogResponse.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    @NonNull
    public static i a(@NonNull BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        i iVar = new i(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return iVar;
                    }
                    i iVar2 = new i(jsonReader.nextLong());
                    jsonReader.close();
                    return iVar2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public abstract long b();
}
