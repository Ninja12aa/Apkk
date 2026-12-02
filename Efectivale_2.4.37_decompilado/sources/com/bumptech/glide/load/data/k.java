package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k extends i {

    /* renamed from: h, reason: collision with root package name */
    private static final UriMatcher f6037h;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f6037h = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public k(ContentResolver contentResolver, Uri uri, boolean z6) {
        super(contentResolver, uri, z6);
    }

    private InputStream j(Uri uri, ContentResolver contentResolver) {
        int match = f6037h.match(uri);
        if (match != 1) {
            if (match != 3) {
                if (match != 5) {
                    if (this.f6033b && com.bumptech.glide.load.data.mediastore.b.d(uri) && com.bumptech.glide.load.data.mediastore.b.c()) {
                        return l(uri, contentResolver);
                    }
                    return contentResolver.openInputStream(uri);
                }
            } else {
                return k(contentResolver, uri);
            }
        }
        Uri lookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (lookupContact != null) {
            return k(contentResolver, lookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    private InputStream k(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    private InputStream l(Uri uri, ContentResolver contentResolver) {
        AssetFileDescriptor h6 = com.bumptech.glide.load.data.mediastore.b.h(uri, contentResolver);
        if (h6 != null) {
            try {
                return h6.createInputStream();
            } catch (IOException e6) {
                try {
                    h6.close();
                } catch (Exception unused) {
                }
                throw ((FileNotFoundException) new FileNotFoundException("Unable to create stream").initCause(e6));
            }
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.i
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.i
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public InputStream f(Uri uri, ContentResolver contentResolver) {
        InputStream j6 = j(uri, contentResolver);
        if (j6 != null) {
            return j6;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }
}
