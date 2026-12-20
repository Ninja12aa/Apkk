package com.usdk.android;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* JADX INFO: renamed from: com.usdk.android.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2655b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JsonObject f26129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f26130b;

    /* JADX INFO: renamed from: com.usdk.android.b$a */
    public class a implements C2670q.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f26131a;

        public a(c cVar) {
            this.f26131a = cVar;
        }

        @Override // com.usdk.android.C2670q.b
        public final void a(Bitmap bitmap) {
            c cVar = this.f26131a;
            C2655b c2655b = C2655b.this;
            if (bitmap == null) {
                c2655b.c(cVar);
            } else {
                c2655b.f26130b = bitmap;
                ((m0) cVar).a();
            }
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.b$b, reason: collision with other inner class name */
    public class C0305b implements C2670q.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f26133a;

        public C0305b(c cVar) {
            this.f26133a = cVar;
        }

        @Override // com.usdk.android.C2670q.b
        public final void a(Bitmap bitmap) {
            C2655b.this.f26130b = bitmap;
            ((m0) this.f26133a).a();
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.b$c */
    public interface c {
    }

    private C2655b() {
    }

    public static C2655b a(JsonElement jsonElement) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (!asJsonObject.has("extraHigh") && !asJsonObject.has("high") && !asJsonObject.has("medium")) {
            return null;
        }
        C2655b c2655b = new C2655b();
        c2655b.f26129a = jsonElement.getAsJsonObject();
        return c2655b;
    }

    public final void b(c cVar) {
        try {
            if (this.f26129a.has("high") && this.f26129a.get("high").isJsonPrimitive()) {
                new r(this.f26129a.get("high").getAsString(), new a(cVar)).execute(new Void[0]);
            } else {
                c(cVar);
            }
        } catch (Exception e10) {
            Log.d("A", "Can't get high image", e10);
            c(cVar);
        }
    }

    public final void c(c cVar) {
        try {
            if (this.f26130b == null && this.f26129a.has("medium") && this.f26129a.get("medium").isJsonPrimitive()) {
                new r(this.f26129a.get("medium").getAsString(), new C0305b(cVar)).execute(new Void[0]);
            } else {
                ((m0) cVar).a();
            }
        } catch (Exception e10) {
            Log.d("A", "Can't get medium image", e10);
            ((m0) cVar).a();
        }
    }

    public final void d(m0 m0Var) {
        try {
            if (this.f26129a.has("extraHigh") && this.f26129a.get("extraHigh").isJsonPrimitive()) {
                new r(this.f26129a.get("extraHigh").getAsString(), new C2654a(this, m0Var)).execute(new Void[0]);
            } else {
                b(m0Var);
            }
        } catch (Exception e10) {
            Log.d("A", "Can't get extra high image", e10);
            b(m0Var);
        }
    }
}
