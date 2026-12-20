package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.picasso.p;
import com.squareup.picasso.t;
import java.io.InputStream;

/* loaded from: classes3.dex */
class d extends t {

    /* renamed from: b, reason: collision with root package name */
    private static final UriMatcher f25857b;

    /* renamed from: a, reason: collision with root package name */
    private final Context f25858a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f25857b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    d(Context context) {
        this.f25858a = context;
    }

    private InputStream j(r rVar) {
        ContentResolver contentResolver = this.f25858a.getContentResolver();
        Uri uri = rVar.f25959d;
        int match = f25857b.match(uri);
        if (match != 1) {
            if (match != 2) {
                if (match != 3) {
                    if (match != 4) {
                        throw new IllegalStateException("Invalid uri: " + uri);
                    }
                }
            }
            return contentResolver.openInputStream(uri);
        }
        uri = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uri == null) {
            return null;
        }
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        Uri uri = rVar.f25959d;
        return FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f25857b.match(rVar.f25959d) != -1;
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        InputStream j10 = j(rVar);
        if (j10 == null) {
            return null;
        }
        return new t.a(kb.q.k(j10), p.e.DISK);
    }
}
