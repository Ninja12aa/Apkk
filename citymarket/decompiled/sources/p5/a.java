package p5;

import aa.g;
import aa.k;
import ha.q;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a implements t3.a {

    /* renamed from: a, reason: collision with root package name */
    private final JSONArray f32656a;

    /* renamed from: p5.a$a, reason: collision with other inner class name */
    public static final class C0273a implements Iterator, ba.a {

        /* renamed from: a, reason: collision with root package name */
        private int f32657a;

        C0273a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public t3.b next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            a aVar = a.this;
            int i10 = this.f32657a;
            this.f32657a = i10 + 1;
            t3.b M = aVar.M(i10);
            k.c(M);
            return M;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f32657a < a.this.l().length() && a.this.M(this.f32657a) == null) {
                this.f32657a++;
            }
            return this.f32657a < a.this.l().length();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // t3.a
    public void F0(String str) {
        k.f(str, "value");
        this.f32656a.put(str);
    }

    @Override // t3.a
    public t3.b M(int i10) {
        try {
            JSONObject jSONObject = this.f32656a.getJSONObject(i10);
            k.e(jSONObject, "inner.getJSONObject(index)");
            return new b(jSONObject);
        } catch (JSONException e10) {
            String message = e10.getMessage();
            if (message == null || !q.B(message, "Value null at", false, 2, null)) {
                throw new IllegalStateException("Exception retrieving INodeObject item from NodeCollection", e10);
            }
            return null;
        }
    }

    @Override // t3.a
    public void b0(t3.b bVar) {
        k.f(bVar, "value");
        this.f32656a.put(((b) bVar).o());
    }

    @Override // t3.a
    public String getString(int i10) {
        try {
            return this.f32656a.getString(i10);
        } catch (JSONException e10) {
            throw new IllegalStateException("Exception retrieving string item from NodeCollection", e10);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C0273a();
    }

    public final JSONArray l() {
        return this.f32656a;
    }

    @Override // t3.a
    public int length() {
        return this.f32656a.length();
    }

    public String toString() {
        String jSONArray = this.f32656a.toString();
        k.e(jSONArray, "inner.toString()");
        return jSONArray;
    }

    public a(JSONArray jSONArray) {
        k.f(jSONArray, "inner");
        this.f32656a = jSONArray;
    }

    public /* synthetic */ a(JSONArray jSONArray, int i10, g gVar) {
        this((i10 & 1) != 0 ? new JSONArray() : jSONArray);
    }
}
