package v6;

import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private JsonReader f34752a;

    public s(InputStream inputStream) {
        try {
            this.f34752a = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
        }
    }

    public s6.m a() {
        s6.m mVar = new s6.m();
        try {
            this.f34752a.beginArray();
            while (this.f34752a.hasNext()) {
                mVar.b(this.f34752a.nextString());
            }
            this.f34752a.endArray();
        } catch (IOException unused) {
        }
        return mVar;
    }

    public boolean b() {
        try {
            this.f34752a.beginArray();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
