package androidx.credentials.provider;

import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.app.slice.SliceSpec;
import android.content.pm.SigningInfo;
import android.credentials.ClearCredentialStateException;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.net.Uri;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialResponse;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.BeginGetCredentialResponse;
import android.service.credentials.CreateCredentialRequest;
import android.service.credentials.GetCredentialRequest;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class Action$Companion$$ExternalSyntheticApiModelOutline1 {
    public static /* synthetic */ Slice.Builder m(Slice.Builder builder) {
        return new Slice.Builder(builder);
    }

    public static /* synthetic */ Slice.Builder m(Uri uri, SliceSpec sliceSpec) {
        return new Slice.Builder(uri, sliceSpec);
    }

    public static /* bridge */ /* synthetic */ SliceItem m(Object obj) {
        return (SliceItem) obj;
    }

    public static /* synthetic */ ClearCredentialStateException m(String str, String str2) {
        return new ClearCredentialStateException(str, str2);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ CreateCredentialException m213m(String str, String str2) {
        return new CreateCredentialException(str, str2);
    }

    public static /* synthetic */ CreateCredentialResponse m(Bundle bundle) {
        return new CreateCredentialResponse(bundle);
    }

    public static /* synthetic */ Credential m(String str, Bundle bundle) {
        return new Credential(str, bundle);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CredentialOption m214m(Object obj) {
        return (CredentialOption) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ GetCredentialException m215m(String str, String str2) {
        return new GetCredentialException(str, str2);
    }

    public static /* synthetic */ GetCredentialResponse m(Credential credential) {
        return new GetCredentialResponse(credential);
    }

    public static /* synthetic */ android.service.credentials.BeginCreateCredentialRequest m(String str, Bundle bundle, android.service.credentials.CallingAppInfo callingAppInfo) {
        return new android.service.credentials.BeginCreateCredentialRequest(str, bundle, callingAppInfo);
    }

    public static /* synthetic */ BeginCreateCredentialResponse.Builder m() {
        return new BeginCreateCredentialResponse.Builder();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ android.service.credentials.BeginGetCredentialOption m216m(Object obj) {
        return (android.service.credentials.BeginGetCredentialOption) obj;
    }

    public static /* synthetic */ android.service.credentials.BeginGetCredentialOption m(String str, String str2, Bundle bundle) {
        return new android.service.credentials.BeginGetCredentialOption(str, str2, bundle);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ BeginGetCredentialRequest.Builder m217m() {
        return new BeginGetCredentialRequest.Builder();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ android.service.credentials.BeginGetCredentialRequest m218m(Object obj) {
        return (android.service.credentials.BeginGetCredentialRequest) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ BeginGetCredentialResponse.Builder m219m() {
        return new BeginGetCredentialResponse.Builder();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ android.service.credentials.BeginGetCredentialResponse m220m(Object obj) {
        return (android.service.credentials.BeginGetCredentialResponse) obj;
    }

    public static /* synthetic */ android.service.credentials.CallingAppInfo m(String str, SigningInfo signingInfo, String str2) {
        return new android.service.credentials.CallingAppInfo(str, signingInfo, str2);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CreateCredentialRequest m223m(Object obj) {
        return (CreateCredentialRequest) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ android.service.credentials.CreateEntry m224m(Slice slice) {
        return new android.service.credentials.CreateEntry(slice);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ android.service.credentials.CreateEntry m225m(Object obj) {
        return (android.service.credentials.CreateEntry) obj;
    }

    public static /* synthetic */ android.service.credentials.CredentialEntry m(android.service.credentials.BeginGetCredentialOption beginGetCredentialOption, Slice slice) {
        return new android.service.credentials.CredentialEntry(beginGetCredentialOption, slice);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ GetCredentialRequest m226m(Object obj) {
        return (GetCredentialRequest) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ android.service.credentials.RemoteEntry m227m(Slice slice) {
        return new android.service.credentials.RemoteEntry(slice);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m229m() {
        return GetCredentialResponse.class;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m239m() {
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return android.service.credentials.BeginGetCredentialResponse.class;
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m242m$1() {
    }

    public static /* synthetic */ void m$10() {
    }

    public static /* synthetic */ void m$11() {
    }

    public static /* synthetic */ void m$12() {
    }

    public static /* bridge */ /* synthetic */ Class m$2() {
        return CreateCredentialException.class;
    }

    /* renamed from: m$2, reason: collision with other method in class */
    public static /* synthetic */ void m243m$2() {
    }

    public static /* bridge */ /* synthetic */ Class m$3() {
        return GetCredentialException.class;
    }

    /* renamed from: m$3, reason: collision with other method in class */
    public static /* synthetic */ void m244m$3() {
    }

    public static /* bridge */ /* synthetic */ Class m$4() {
        return CreateCredentialResponse.class;
    }

    /* renamed from: m$4, reason: collision with other method in class */
    public static /* synthetic */ void m245m$4() {
    }

    public static /* bridge */ /* synthetic */ Class m$5() {
        return GetCredentialRequest.class;
    }

    /* renamed from: m$5, reason: collision with other method in class */
    public static /* synthetic */ void m246m$5() {
    }

    public static /* bridge */ /* synthetic */ Class m$6() {
        return CreateCredentialRequest.class;
    }

    /* renamed from: m$6, reason: collision with other method in class */
    public static /* synthetic */ void m247m$6() {
    }

    public static /* bridge */ /* synthetic */ Class m$7() {
        return android.service.credentials.BeginGetCredentialRequest.class;
    }

    /* renamed from: m$7, reason: collision with other method in class */
    public static /* synthetic */ void m248m$7() {
    }

    public static /* synthetic */ void m$8() {
    }

    public static /* synthetic */ void m$9() {
    }
}
