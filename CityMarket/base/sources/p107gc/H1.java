package p107gc;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class H1 extends ArrayList<Object> implements List<Object> {
    @Override // java.util.AbstractCollection
    public final String toString() {
        return new Gson().toJson(this);
    }
}
