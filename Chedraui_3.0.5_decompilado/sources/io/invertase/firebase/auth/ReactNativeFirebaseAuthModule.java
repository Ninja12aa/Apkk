package io.invertase.firebase.auth;

import android.app.Activity;
import android.net.Uri;
import android.os.Parcel;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseException;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.ActionCodeResult;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FacebookAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthProvider;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.GithubAuthProvider;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.auth.OAuthProvider;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.SignInMethodQueryResult;
import com.google.firebase.auth.TwitterAuthProvider;
import com.google.firebase.auth.UserInfo;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.messaging.Constants;
import io.invertase.firebase.auth.ReactNativeFirebaseAuthModule;
import io.invertase.firebase.common.ReactNativeFirebaseEvent;
import io.invertase.firebase.common.ReactNativeFirebaseEventEmitter;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import io.invertase.firebase.common.SharedUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class ReactNativeFirebaseAuthModule extends ReactNativeFirebaseModule {
    private static final String TAG = "Auth";
    private static HashMap<String, FirebaseAuth.AuthStateListener> mAuthListeners = new HashMap<>();
    private static HashMap<String, FirebaseAuth.IdTokenListener> mIdTokenListeners = new HashMap<>();
    private PhoneAuthCredential mCredential;
    private PhoneAuthProvider.ForceResendingToken mForceResendingToken;
    private String mLastPhoneNumber;
    private String mVerificationId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReactNativeFirebaseAuthModule(ReactApplicationContext reactContext) {
        super(reactContext, TAG);
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        Log.d(TAG, "instance-initialized");
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        super.onCatalystInstanceDestroy();
        Log.d(TAG, "instance-destroyed");
        Iterator<Map.Entry<String, FirebaseAuth.AuthStateListener>> it = mAuthListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, FirebaseAuth.AuthStateListener> next = it.next();
            FirebaseAuth.getInstance(FirebaseApp.getInstance(next.getKey())).removeAuthStateListener(next.getValue());
            it.remove();
        }
        Iterator<Map.Entry<String, FirebaseAuth.IdTokenListener>> it2 = mIdTokenListeners.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, FirebaseAuth.IdTokenListener> next2 = it2.next();
            FirebaseAuth.getInstance(FirebaseApp.getInstance(next2.getKey())).removeIdTokenListener(next2.getValue());
            it2.remove();
        }
    }

    @ReactMethod
    public void addAuthStateListener(final String appName) {
        Log.d(TAG, "addAuthStateListener");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        if (mAuthListeners.get(appName) == null) {
            FirebaseAuth.AuthStateListener authStateListener = new FirebaseAuth.AuthStateListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$3LES0pIezWfVbMdAymxrWGMvRsA
                @Override // com.google.firebase.auth.FirebaseAuth.AuthStateListener
                public final void onAuthStateChanged(FirebaseAuth firebaseAuth2) {
                    ReactNativeFirebaseAuthModule.this.lambda$addAuthStateListener$0$ReactNativeFirebaseAuthModule(appName, firebaseAuth2);
                }
            };
            firebaseAuth.addAuthStateListener(authStateListener);
            mAuthListeners.put(appName, authStateListener);
        }
    }

    public /* synthetic */ void lambda$addAuthStateListener$0$ReactNativeFirebaseAuthModule(String str, FirebaseAuth firebaseAuth) {
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        WritableMap createMap = Arguments.createMap();
        ReactNativeFirebaseEventEmitter sharedInstance = ReactNativeFirebaseEventEmitter.getSharedInstance();
        if (currentUser != null) {
            createMap.putString("appName", str);
            createMap.putMap("user", firebaseUserToMap(currentUser));
        } else {
            createMap.putString("appName", str);
        }
        Log.d(TAG, "addAuthStateListener:eventBody " + createMap.toString());
        sharedInstance.sendEvent(new ReactNativeFirebaseEvent("auth_state_changed", createMap, str));
    }

    @ReactMethod
    public void removeAuthStateListener(String appName) {
        Log.d(TAG, "removeAuthStateListener");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseAuth.AuthStateListener authStateListener = mAuthListeners.get(appName);
        if (authStateListener != null) {
            firebaseAuth.removeAuthStateListener(authStateListener);
            mAuthListeners.remove(appName);
        }
    }

    @ReactMethod
    public void addIdTokenListener(final String appName) {
        Log.d(TAG, "addIdTokenListener");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        if (mIdTokenListeners.containsKey(appName)) {
            return;
        }
        FirebaseAuth.IdTokenListener idTokenListener = new FirebaseAuth.IdTokenListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$0sGV_gySlJ2impzgzgPA-PRsabI
            @Override // com.google.firebase.auth.FirebaseAuth.IdTokenListener
            public final void onIdTokenChanged(FirebaseAuth firebaseAuth2) {
                ReactNativeFirebaseAuthModule.this.lambda$addIdTokenListener$1$ReactNativeFirebaseAuthModule(appName, firebaseAuth2);
            }
        };
        firebaseAuth.addIdTokenListener(idTokenListener);
        mIdTokenListeners.put(appName, idTokenListener);
    }

    public /* synthetic */ void lambda$addIdTokenListener$1$ReactNativeFirebaseAuthModule(String str, FirebaseAuth firebaseAuth) {
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        ReactNativeFirebaseEventEmitter sharedInstance = ReactNativeFirebaseEventEmitter.getSharedInstance();
        WritableMap createMap = Arguments.createMap();
        if (currentUser != null) {
            createMap.putBoolean("authenticated", true);
            createMap.putString("appName", str);
            createMap.putMap("user", firebaseUserToMap(currentUser));
        } else {
            createMap.putString("appName", str);
            createMap.putBoolean("authenticated", false);
        }
        sharedInstance.sendEvent(new ReactNativeFirebaseEvent("auth_id_token_changed", createMap, str));
    }

    @ReactMethod
    public void removeIdTokenListener(String appName) {
        Log.d(TAG, "removeIdTokenListener");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseAuth.IdTokenListener idTokenListener = mIdTokenListeners.get(appName);
        if (idTokenListener != null) {
            firebaseAuth.removeIdTokenListener(idTokenListener);
            mIdTokenListeners.remove(appName);
        }
    }

    @ReactMethod
    public void setAutoRetrievedSmsCodeForPhoneNumber(String appName, String phoneNumber, String smsCode, Promise promise) {
        Log.d(TAG, "setAutoRetrievedSmsCodeForPhoneNumber");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).getFirebaseAuthSettings().setAutoRetrievedSmsCodeForPhoneNumber(phoneNumber, smsCode);
        promise.resolve(null);
    }

    @ReactMethod
    public void signOut(String appName, Promise promise) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        Log.d(TAG, "signOut");
        if (firebaseAuth == null || firebaseAuth.getCurrentUser() == null) {
            promiseNoUser(promise, true);
        } else {
            firebaseAuth.signOut();
            promiseNoUser(promise, false);
        }
    }

    @ReactMethod
    private void signInAnonymously(String appName, final Promise promise) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        Log.d(TAG, "signInAnonymously");
        firebaseAuth.signInAnonymously().addOnSuccessListener(new OnSuccessListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$EX-ccvCqKGahv5sh7Nt5FbTqb54
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                ReactNativeFirebaseAuthModule.this.lambda$signInAnonymously$2$ReactNativeFirebaseAuthModule(promise, (AuthResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$JjWtljwHaZCo_q8nE0CNY3LTt6A
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                ReactNativeFirebaseAuthModule.this.lambda$signInAnonymously$3$ReactNativeFirebaseAuthModule(promise, exc);
            }
        });
    }

    public /* synthetic */ void lambda$signInAnonymously$2$ReactNativeFirebaseAuthModule(Promise promise, AuthResult authResult) {
        Log.d(TAG, "signInAnonymously:onComplete:success");
        promiseWithAuthResult(authResult, promise);
    }

    public /* synthetic */ void lambda$signInAnonymously$3$ReactNativeFirebaseAuthModule(Promise promise, Exception exc) {
        Log.e(TAG, "signInAnonymously:onComplete:failure", exc);
        promiseRejectAuthException(promise, exc);
    }

    @ReactMethod
    private void createUserWithEmailAndPassword(String appName, final String email, final String password, final Promise promise) {
        Log.d(TAG, "createUserWithEmailAndPassword");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).createUserWithEmailAndPassword(email, password).addOnSuccessListener(new OnSuccessListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$cmiS19Y3qlgDPWgBVoW2SeLUOow
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                ReactNativeFirebaseAuthModule.this.lambda$createUserWithEmailAndPassword$4$ReactNativeFirebaseAuthModule(promise, (AuthResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$gHmhSkXY7xfQKcien4XKLwJjOlE
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                ReactNativeFirebaseAuthModule.this.lambda$createUserWithEmailAndPassword$5$ReactNativeFirebaseAuthModule(promise, exc);
            }
        });
    }

    public /* synthetic */ void lambda$createUserWithEmailAndPassword$4$ReactNativeFirebaseAuthModule(Promise promise, AuthResult authResult) {
        Log.d(TAG, "createUserWithEmailAndPassword:onComplete:success");
        promiseWithAuthResult(authResult, promise);
        Log.d(TAG, "createUserWithEmailAndPassword:onComplete:promiseResolved");
    }

    public /* synthetic */ void lambda$createUserWithEmailAndPassword$5$ReactNativeFirebaseAuthModule(Promise promise, Exception exc) {
        Log.e(TAG, "createUserWithEmailAndPassword:onComplete:failure", exc);
        promiseRejectAuthException(promise, exc);
    }

    @ReactMethod
    private void signInWithEmailAndPassword(String appName, final String email, final String password, final Promise promise) {
        Log.d(TAG, "signInWithEmailAndPassword");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).signInWithEmailAndPassword(email, password).addOnSuccessListener(new OnSuccessListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$WYX3JIkWxtBcfumHW7hUvn1svxQ
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                ReactNativeFirebaseAuthModule.this.lambda$signInWithEmailAndPassword$6$ReactNativeFirebaseAuthModule(promise, (AuthResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$GTm-BZlyyFlvugZuIWIv2qzjbpA
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                ReactNativeFirebaseAuthModule.this.lambda$signInWithEmailAndPassword$7$ReactNativeFirebaseAuthModule(promise, exc);
            }
        });
    }

    public /* synthetic */ void lambda$signInWithEmailAndPassword$6$ReactNativeFirebaseAuthModule(Promise promise, AuthResult authResult) {
        Log.d(TAG, "signInWithEmailAndPassword:onComplete:success");
        promiseWithAuthResult(authResult, promise);
    }

    public /* synthetic */ void lambda$signInWithEmailAndPassword$7$ReactNativeFirebaseAuthModule(Promise promise, Exception exc) {
        Log.e(TAG, "signInWithEmailAndPassword:onComplete:failure", exc);
        promiseRejectAuthException(promise, exc);
    }

    @ReactMethod
    private void signInWithEmailLink(String appName, final String email, final String emailLink, final Promise promise) {
        Log.d(TAG, "signInWithEmailLink");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).signInWithEmailLink(email, emailLink).addOnSuccessListener(new OnSuccessListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$WYnaUkANYdS58pYDaI2cr_UEgCU
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                ReactNativeFirebaseAuthModule.this.lambda$signInWithEmailLink$8$ReactNativeFirebaseAuthModule(promise, (AuthResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$28qxOydvRR9-OInO1zPQnrhXbng
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                ReactNativeFirebaseAuthModule.this.lambda$signInWithEmailLink$9$ReactNativeFirebaseAuthModule(promise, exc);
            }
        });
    }

    public /* synthetic */ void lambda$signInWithEmailLink$8$ReactNativeFirebaseAuthModule(Promise promise, AuthResult authResult) {
        Log.d(TAG, "signInWithEmailLink:onComplete:success");
        promiseWithAuthResult(authResult, promise);
    }

    public /* synthetic */ void lambda$signInWithEmailLink$9$ReactNativeFirebaseAuthModule(Promise promise, Exception exc) {
        Log.e(TAG, "signInWithEmailLink:onComplete:failure", exc);
        promiseRejectAuthException(promise, exc);
    }

    @ReactMethod
    private void signInWithCustomToken(String appName, final String token, final Promise promise) {
        Log.d(TAG, "signInWithCustomToken");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).signInWithCustomToken(token).addOnSuccessListener(new OnSuccessListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$GjMOJg9T_hS7GaUPlACz8HtYtP0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                ReactNativeFirebaseAuthModule.this.lambda$signInWithCustomToken$10$ReactNativeFirebaseAuthModule(promise, (AuthResult) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$kaqTyXOoprYhzIFQuyPJ2iGTGU4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                ReactNativeFirebaseAuthModule.this.lambda$signInWithCustomToken$11$ReactNativeFirebaseAuthModule(promise, exc);
            }
        });
    }

    public /* synthetic */ void lambda$signInWithCustomToken$10$ReactNativeFirebaseAuthModule(Promise promise, AuthResult authResult) {
        Log.d(TAG, "signInWithCustomToken:onComplete:success");
        promiseWithAuthResult(authResult, promise);
    }

    public /* synthetic */ void lambda$signInWithCustomToken$11$ReactNativeFirebaseAuthModule(Promise promise, Exception exc) {
        Log.e(TAG, "signInWithCustomToken:onComplete:failure", exc);
        promiseRejectAuthException(promise, exc);
    }

    @ReactMethod
    public void sendPasswordResetEmail(String appName, final String email, ReadableMap actionCodeSettings, final Promise promise) {
        Log.d(TAG, "sendPasswordResetEmail");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        OnCompleteListener<Void> onCompleteListener = new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$OWqK2MYnBQjhoxADmmlkUMYx4NE
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$sendPasswordResetEmail$12$ReactNativeFirebaseAuthModule(promise, task);
            }
        };
        if (actionCodeSettings == null) {
            firebaseAuth.sendPasswordResetEmail(email).addOnCompleteListener(getExecutor(), onCompleteListener);
        } else {
            firebaseAuth.sendPasswordResetEmail(email, buildActionCodeSettings(actionCodeSettings)).addOnCompleteListener(getExecutor(), onCompleteListener);
        }
    }

    public /* synthetic */ void lambda$sendPasswordResetEmail$12$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "sendPasswordResetEmail:onComplete:success");
            promiseNoUser(promise, false);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "sendPasswordResetEmail:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void sendSignInLinkToEmail(String appName, String email, ReadableMap actionCodeSettings, final Promise promise) {
        Log.d(TAG, "sendSignInLinkToEmail");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        firebaseAuth.sendSignInLinkToEmail(email, buildActionCodeSettings(actionCodeSettings)).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$vFfvx0BvHhys0SeGeSrIPkg31Gc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$sendSignInLinkToEmail$13$ReactNativeFirebaseAuthModule(promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$sendSignInLinkToEmail$13$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "sendSignInLinkToEmail:onComplete:success");
            promiseNoUser(promise, false);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "sendSignInLinkToEmail:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void delete(String appName, final Promise promise) {
        FirebaseUser currentUser = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).getCurrentUser();
        Log.d(TAG, "delete");
        if (currentUser != null) {
            currentUser.delete().addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$hslkXAWBumMGw4w-fU_kI9voVFc
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$delete$14$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        } else {
            Log.e(TAG, "delete:failure:noCurrentUser");
            promiseNoUser(promise, true);
        }
    }

    public /* synthetic */ void lambda$delete$14$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "delete:onComplete:success");
            promiseNoUser(promise, false);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "delete:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void reload(String appName, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "reload");
        if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "reload:failure:noCurrentUser");
        } else {
            currentUser.reload().addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$mEEB51Yb7sY4Wbd1OsR0HVdo2RQ
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$reload$15$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$reload$15$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "reload:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "reload:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void sendEmailVerification(String appName, ReadableMap actionCodeSettings, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "sendEmailVerification");
        if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "sendEmailVerification:failure:noCurrentUser");
            return;
        }
        OnCompleteListener<Void> onCompleteListener = new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$w4k_ET65RHM91vj3-4k0fjgy0m8
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$sendEmailVerification$16$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
            }
        };
        if (actionCodeSettings == null) {
            currentUser.sendEmailVerification().addOnCompleteListener(getExecutor(), onCompleteListener);
        } else {
            currentUser.sendEmailVerification(buildActionCodeSettings(actionCodeSettings)).addOnCompleteListener(getExecutor(), onCompleteListener);
        }
    }

    public /* synthetic */ void lambda$sendEmailVerification$16$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "sendEmailVerification:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "sendEmailVerification:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void verifyBeforeUpdateEmail(String appName, String email, ReadableMap actionCodeSettings, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "verifyBeforeUpdateEmail");
        if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "verifyBeforeUpdateEmail:failure:noCurrentUser");
            return;
        }
        OnCompleteListener<Void> onCompleteListener = new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$-2IJYj4m_dcpC26L99cdV2ZiV6g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$verifyBeforeUpdateEmail$17$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
            }
        };
        if (actionCodeSettings == null) {
            currentUser.verifyBeforeUpdateEmail(email).addOnCompleteListener(getExecutor(), onCompleteListener);
        } else {
            currentUser.verifyBeforeUpdateEmail(email, buildActionCodeSettings(actionCodeSettings)).addOnCompleteListener(getExecutor(), onCompleteListener);
        }
    }

    public /* synthetic */ void lambda$verifyBeforeUpdateEmail$17$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "verifyBeforeUpdateEmail:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "verifyBeforeUpdateEmail:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void updateEmail(String appName, final String email, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "updateEmail");
        if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "updateEmail:failure:noCurrentUser");
        } else {
            currentUser.updateEmail(email).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$hpdV9_AweCSvingKXmNLUcUbhIU
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$updateEmail$18$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$updateEmail$18$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "updateEmail:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "updateEmail:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void updatePassword(String appName, final String password, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "updatePassword");
        if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "updatePassword:failure:noCurrentUser");
        } else {
            currentUser.updatePassword(password).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$9uxGqb1rzBwVcO6Sarx2dh6ZbYw
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$updatePassword$19$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$updatePassword$19$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "updatePassword:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "updatePassword:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    private void updatePhoneNumber(String appName, String provider, String authToken, String authSecret, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        if (!provider.equals("phone")) {
            rejectPromiseWithCodeAndMessage(promise, "invalid-credential", "The supplied auth credential does not have a phone provider.");
        }
        PhoneAuthCredential phoneAuthCredential = getPhoneAuthCredential(authToken, authSecret);
        if (phoneAuthCredential == null) {
            rejectPromiseWithCodeAndMessage(promise, "invalid-credential", "The supplied auth credential is malformed, has expired or is not currently supported.");
        } else if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "updatePhoneNumber:failure:noCurrentUser");
        } else {
            Log.d(TAG, "updatePhoneNumber");
            currentUser.updatePhoneNumber(phoneAuthCredential).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$8ltfjWGMf8xR5KYZT6o3LsYqwOQ
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$updatePhoneNumber$20$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$updatePhoneNumber$20$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "updatePhoneNumber:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "updatePhoneNumber:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void updateProfile(String appName, ReadableMap props, final Promise promise) {
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "updateProfile");
        if (currentUser == null) {
            promiseNoUser(promise, false);
            Log.e(TAG, "updateProfile:failure:noCurrentUser");
            return;
        }
        UserProfileChangeRequest.Builder builder = new UserProfileChangeRequest.Builder();
        if (props.hasKey("displayName")) {
            builder.setDisplayName(props.getString("displayName"));
        }
        if (props.hasKey("photoURL")) {
            String string = props.getString("photoURL");
            builder.setPhotoUri(string == null ? null : Uri.parse(string));
        }
        currentUser.updateProfile(builder.build()).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$UgYFJq5hE3zoJuGpg6ZMvEoqGTk
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$updateProfile$21$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$updateProfile$21$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "updateProfile:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "updateProfile:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    private void signInWithCredential(String appName, String provider, String authToken, String authSecret, final Promise promise) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        AuthCredential credentialForProvider = getCredentialForProvider(provider, authToken, authSecret);
        if (credentialForProvider == null) {
            rejectPromiseWithCodeAndMessage(promise, "invalid-credential", "The supplied auth credential is malformed, has expired or is not currently supported.");
        } else {
            Log.d(TAG, "signInWithCredential");
            firebaseAuth.signInWithCredential(credentialForProvider).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$Z3EKjdwCJdV8Pg7oyjW83mwXZyI
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$signInWithCredential$22$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$signInWithCredential$22$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "signInWithCredential:onComplete:success");
            promiseWithAuthResult((AuthResult) task.getResult(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "signInWithCredential:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void signInWithPhoneNumber(String appName, final String phoneNumber, final boolean forceResend, final Promise promise) {
        Log.d(TAG, "signInWithPhoneNumber");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        Activity currentActivity = getCurrentActivity();
        if (!phoneNumber.equals(this.mLastPhoneNumber)) {
            this.mForceResendingToken = null;
            this.mLastPhoneNumber = phoneNumber;
        }
        this.mVerificationId = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(firebaseAuth, promise);
        if (currentActivity != null) {
            if (forceResend && this.mForceResendingToken != null) {
                PhoneAuthProvider.getInstance(firebaseAuth).verifyPhoneNumber(phoneNumber, 60L, TimeUnit.SECONDS, currentActivity, anonymousClass1, this.mForceResendingToken);
            } else {
                PhoneAuthProvider.getInstance(firebaseAuth).verifyPhoneNumber(phoneNumber, 60L, TimeUnit.SECONDS, currentActivity, anonymousClass1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.invertase.firebase.auth.ReactNativeFirebaseAuthModule$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 extends PhoneAuthProvider.OnVerificationStateChangedCallbacks {
        private boolean promiseResolved = false;
        final /* synthetic */ FirebaseAuth val$firebaseAuth;
        final /* synthetic */ Promise val$promise;

        AnonymousClass1(final FirebaseAuth val$firebaseAuth, final Promise val$promise) {
            this.val$firebaseAuth = val$firebaseAuth;
            this.val$promise = val$promise;
        }

        @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
        public void onVerificationCompleted(final PhoneAuthCredential phoneAuthCredential) {
            Task<AuthResult> signInWithCredential = this.val$firebaseAuth.signInWithCredential(phoneAuthCredential);
            ExecutorService executor = ReactNativeFirebaseAuthModule.this.getExecutor();
            final Promise promise = this.val$promise;
            signInWithCredential.addOnCompleteListener(executor, new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$1$bD6C9a0qRiEIWxaqwP2Yu6fBhJI
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.AnonymousClass1.this.lambda$onVerificationCompleted$0$ReactNativeFirebaseAuthModule$1(phoneAuthCredential, promise, task);
                }
            });
        }

        public /* synthetic */ void lambda$onVerificationCompleted$0$ReactNativeFirebaseAuthModule$1(PhoneAuthCredential phoneAuthCredential, Promise promise, Task task) {
            if (task.isSuccessful()) {
                Log.d(ReactNativeFirebaseAuthModule.TAG, "signInWithPhoneNumber:autoVerified:signInWithCredential:onComplete:success");
                if (this.promiseResolved) {
                    return;
                }
                WritableMap createMap = Arguments.createMap();
                Parcel obtain = Parcel.obtain();
                phoneAuthCredential.writeToParcel(obtain, 0);
                obtain.setDataPosition(16);
                String readString = obtain.readString();
                ReactNativeFirebaseAuthModule.this.mVerificationId = readString;
                obtain.recycle();
                createMap.putString("verificationId", readString);
                promise.resolve(createMap);
                return;
            }
            Exception exception = task.getException();
            Log.e(ReactNativeFirebaseAuthModule.TAG, "signInWithPhoneNumber:autoVerified:signInWithCredential:onComplete:failure", exception);
            if (this.promiseResolved) {
                return;
            }
            ReactNativeFirebaseAuthModule.this.promiseRejectAuthException(promise, exception);
        }

        @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
        public void onVerificationFailed(FirebaseException e) {
            Log.d(ReactNativeFirebaseAuthModule.TAG, "signInWithPhoneNumber:verification:failed");
            ReactNativeFirebaseAuthModule.this.promiseRejectAuthException(this.val$promise, e);
        }

        @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
        public void onCodeSent(String verificationId, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
            ReactNativeFirebaseAuthModule.this.mVerificationId = verificationId;
            ReactNativeFirebaseAuthModule.this.mForceResendingToken = forceResendingToken;
            WritableMap createMap = Arguments.createMap();
            createMap.putString("verificationId", verificationId);
            this.val$promise.resolve(createMap);
            this.promiseResolved = true;
        }

        @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
        public void onCodeAutoRetrievalTimeOut(String verificationId) {
            super.onCodeAutoRetrievalTimeOut(verificationId);
        }
    }

    @ReactMethod
    public void confirmationResultConfirm(String appName, final String verificationCode, final Promise promise) {
        try {
            FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).signInWithCredential(PhoneAuthProvider.getCredential(this.mVerificationId, verificationCode)).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$yg5npSydX9gZ_KSo52sEA9obh-k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$confirmationResultConfirm$23$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        } catch (Exception e) {
            Log.d(TAG, "confirmationResultConfirm::getCredential::failure", e);
            promiseRejectAuthException(promise, e);
        }
    }

    public /* synthetic */ void lambda$confirmationResultConfirm$23$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "confirmationResultConfirm:signInWithCredential:onComplete:success");
            AuthResult authResult = (AuthResult) task.getResult();
            Objects.requireNonNull(authResult);
            promiseWithAuthResult(authResult, promise);
            return;
        }
        Exception exception = task.getException();
        Log.e(TAG, "confirmationResultConfirm:signInWithCredential:onComplete:failure", exception);
        promiseRejectAuthException(promise, exception);
    }

    @ReactMethod
    public void verifyPhoneNumber(final String appName, final String phoneNumber, final String requestKey, final int timeout, final boolean forceResend) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        Activity currentActivity = getCurrentActivity();
        Log.d(TAG, "verifyPhoneNumber:" + phoneNumber);
        if (!phoneNumber.equals(this.mLastPhoneNumber)) {
            this.mForceResendingToken = null;
            this.mLastPhoneNumber = phoneNumber;
        }
        this.mCredential = null;
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks = new PhoneAuthProvider.OnVerificationStateChangedCallbacks() { // from class: io.invertase.firebase.auth.ReactNativeFirebaseAuthModule.2
            @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
            public void onVerificationCompleted(final PhoneAuthCredential phoneAuthCredential) {
                ReactNativeFirebaseAuthModule.this.mCredential = phoneAuthCredential;
                Log.d(ReactNativeFirebaseAuthModule.TAG, "verifyPhoneNumber:verification:onVerificationCompleted");
                WritableMap createMap = Arguments.createMap();
                Parcel obtain = Parcel.obtain();
                phoneAuthCredential.writeToParcel(obtain, 0);
                obtain.setDataPosition(16);
                String readString = obtain.readString();
                obtain.setDataPosition(obtain.dataPosition() + 8);
                createMap.putString("code", obtain.readString());
                createMap.putString("verificationId", readString);
                obtain.recycle();
                ReactNativeFirebaseAuthModule.this.sendPhoneStateEvent(appName, requestKey, "onVerificationComplete", createMap);
            }

            @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
            public void onVerificationFailed(FirebaseException e) {
                Log.d(ReactNativeFirebaseAuthModule.TAG, "verifyPhoneNumber:verification:onVerificationFailed");
                WritableMap createMap = Arguments.createMap();
                createMap.putMap(Constants.IPC_BUNDLE_KEY_SEND_ERROR, ReactNativeFirebaseAuthModule.this.getJSError(e));
                ReactNativeFirebaseAuthModule.this.sendPhoneStateEvent(appName, requestKey, "onVerificationFailed", createMap);
            }

            @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
            public void onCodeSent(String verificationId, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                Log.d(ReactNativeFirebaseAuthModule.TAG, "verifyPhoneNumber:verification:onCodeSent");
                ReactNativeFirebaseAuthModule.this.mForceResendingToken = forceResendingToken;
                WritableMap createMap = Arguments.createMap();
                createMap.putString("verificationId", verificationId);
                createMap.putString("verificationId", verificationId);
                ReactNativeFirebaseAuthModule.this.sendPhoneStateEvent(appName, requestKey, "onCodeSent", createMap);
            }

            @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
            public void onCodeAutoRetrievalTimeOut(String verificationId) {
                super.onCodeAutoRetrievalTimeOut(verificationId);
                Log.d(ReactNativeFirebaseAuthModule.TAG, "verifyPhoneNumber:verification:onCodeAutoRetrievalTimeOut");
                WritableMap createMap = Arguments.createMap();
                createMap.putString("verificationId", verificationId);
                ReactNativeFirebaseAuthModule.this.sendPhoneStateEvent(appName, requestKey, "onCodeAutoRetrievalTimeout", createMap);
            }
        };
        if (currentActivity != null) {
            if (forceResend && this.mForceResendingToken != null) {
                PhoneAuthProvider.getInstance(firebaseAuth).verifyPhoneNumber(phoneNumber, timeout, TimeUnit.SECONDS, currentActivity, onVerificationStateChangedCallbacks, this.mForceResendingToken);
            } else {
                PhoneAuthProvider.getInstance(firebaseAuth).verifyPhoneNumber(phoneNumber, timeout, TimeUnit.SECONDS, currentActivity, onVerificationStateChangedCallbacks);
            }
        }
    }

    @ReactMethod
    public void confirmPasswordReset(String appName, String code, String newPassword, final Promise promise) {
        Log.d(TAG, "confirmPasswordReset");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).confirmPasswordReset(code, newPassword).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$mWNeSEZFYg-X_g5wOkBvjta2l0E
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$confirmPasswordReset$24$ReactNativeFirebaseAuthModule(promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$confirmPasswordReset$24$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "confirmPasswordReset:onComplete:success");
            promiseNoUser(promise, false);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "confirmPasswordReset:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void applyActionCode(String appName, String code, final Promise promise) {
        Log.d(TAG, "applyActionCode");
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        firebaseAuth.applyActionCode(code).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$NBeJUsXPHtYN6Uwa9jtTS_dKLLU
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$applyActionCode$25$ReactNativeFirebaseAuthModule(firebaseAuth, promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$applyActionCode$25$ReactNativeFirebaseAuthModule(FirebaseAuth firebaseAuth, Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "applyActionCode:onComplete:success");
            promiseWithUser(firebaseAuth.getCurrentUser(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "applyActionCode:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void checkActionCode(String appName, String code, final Promise promise) {
        Log.d(TAG, "checkActionCode");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).checkActionCode(code).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$6JWzEkLLbZHgS0ZxZhXv2EvIFdU
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$checkActionCode$26$ReactNativeFirebaseAuthModule(promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$checkActionCode$26$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "checkActionCode:onComplete:success");
            ActionCodeResult actionCodeResult = (ActionCodeResult) task.getResult();
            Objects.requireNonNull(actionCodeResult);
            ActionCodeResult actionCodeResult2 = actionCodeResult;
            WritableMap createMap = Arguments.createMap();
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("email", actionCodeResult2.getData(0));
            createMap2.putString("fromEmail", actionCodeResult2.getData(1));
            createMap.putMap("data", createMap2);
            int operation = actionCodeResult2.getOperation();
            createMap.putString("operation", operation != 0 ? operation != 1 ? operation != 2 ? operation != 3 ? operation != 4 ? "UNKNOWN" : "EMAIL_SIGNIN" : "ERROR" : "RECOVER_EMAIL" : "VERIFY_EMAIL" : "PASSWORD_RESET");
            promise.resolve(createMap);
            return;
        }
        Exception exception = task.getException();
        Log.e(TAG, "checkActionCode:onComplete:failure", exception);
        promiseRejectAuthException(promise, exception);
    }

    @ReactMethod
    private void linkWithCredential(String appName, String provider, String authToken, String authSecret, final Promise promise) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        AuthCredential credentialForProvider = getCredentialForProvider(provider, authToken, authSecret);
        if (credentialForProvider == null) {
            rejectPromiseWithCodeAndMessage(promise, "invalid-credential", "The supplied auth credential is malformed, has expired or is not currently supported.");
            return;
        }
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "link");
        if (currentUser != null) {
            currentUser.linkWithCredential(credentialForProvider).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$46sRUDoaM59V8Bu59VqrSCl-7Vg
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$linkWithCredential$27$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        } else {
            promiseNoUser(promise, true);
        }
    }

    public /* synthetic */ void lambda$linkWithCredential$27$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "link:onComplete:success");
            promiseWithAuthResult((AuthResult) task.getResult(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "link:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void unlink(final String appName, final String providerId, final Promise promise) {
        FirebaseUser currentUser = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).getCurrentUser();
        Log.d(TAG, "unlink");
        if (currentUser != null) {
            currentUser.unlink(providerId).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$FjoTPCtaTeYjPoJFWvRRiuXgrNU
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$unlink$28$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        } else {
            promiseNoUser(promise, true);
        }
    }

    public /* synthetic */ void lambda$unlink$28$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "unlink:onComplete:success");
            AuthResult authResult = (AuthResult) task.getResult();
            Objects.requireNonNull(authResult);
            promiseWithUser(authResult.getUser(), promise);
            return;
        }
        Exception exception = task.getException();
        Log.e(TAG, "unlink:onComplete:failure", exception);
        promiseRejectAuthException(promise, exception);
    }

    @ReactMethod
    private void reauthenticateWithCredential(String appName, String provider, String authToken, String authSecret, final Promise promise) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        AuthCredential credentialForProvider = getCredentialForProvider(provider, authToken, authSecret);
        if (credentialForProvider == null) {
            rejectPromiseWithCodeAndMessage(promise, "invalid-credential", "The supplied auth credential is malformed, has expired or is not currently supported.");
            return;
        }
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        Log.d(TAG, "reauthenticate");
        if (currentUser != null) {
            currentUser.reauthenticateAndRetrieveData(credentialForProvider).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$Nsma7ZJ9zUvBcdcyl46ZtLPnLF8
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$reauthenticateWithCredential$29$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        } else {
            promiseNoUser(promise, true);
        }
    }

    public /* synthetic */ void lambda$reauthenticateWithCredential$29$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "reauthenticate:onComplete:success");
            promiseWithAuthResult((AuthResult) task.getResult(), promise);
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "reauthenticate:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    private AuthCredential getCredentialForProvider(String provider, String authToken, String authSecret) {
        provider.hashCode();
        char c = 65535;
        switch (provider.hashCode()) {
            case -2095271699:
                if (provider.equals("apple.com")) {
                    c = 0;
                    break;
                }
                break;
            case -1830313082:
                if (provider.equals("twitter.com")) {
                    c = 1;
                    break;
                }
                break;
            case -1536293812:
                if (provider.equals("google.com")) {
                    c = 2;
                    break;
                }
                break;
            case -364826023:
                if (provider.equals("facebook.com")) {
                    c = 3;
                    break;
                }
                break;
            case 105516695:
                if (provider.equals("oauth")) {
                    c = 4;
                    break;
                }
                break;
            case 106642798:
                if (provider.equals("phone")) {
                    c = 5;
                    break;
                }
                break;
            case 1216985755:
                if (provider.equals("password")) {
                    c = 6;
                    break;
                }
                break;
            case 1985010934:
                if (provider.equals("github.com")) {
                    c = 7;
                    break;
                }
                break;
            case 2120171958:
                if (provider.equals(EmailAuthProvider.EMAIL_LINK_SIGN_IN_METHOD)) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return OAuthProvider.newCredentialBuilder(provider).setIdTokenWithRawNonce(authToken, authSecret).build();
            case 1:
                return TwitterAuthProvider.getCredential(authToken, authSecret);
            case 2:
                return GoogleAuthProvider.getCredential(authToken, authSecret);
            case 3:
                return FacebookAuthProvider.getCredential(authToken);
            case 4:
                return OAuthProvider.getCredential(provider, authToken, authSecret);
            case 5:
                return getPhoneAuthCredential(authToken, authSecret);
            case 6:
                return EmailAuthProvider.getCredential(authToken, authSecret);
            case 7:
                return GithubAuthProvider.getCredential(authToken);
            case '\b':
                return EmailAuthProvider.getCredentialWithLink(authToken, authSecret);
            default:
                return null;
        }
    }

    private PhoneAuthCredential getPhoneAuthCredential(String authToken, String authSecret) {
        PhoneAuthCredential phoneAuthCredential;
        if (authToken == null && (phoneAuthCredential = this.mCredential) != null) {
            this.mCredential = null;
            return phoneAuthCredential;
        }
        if (authToken != null) {
            return PhoneAuthProvider.getCredential(authToken, authSecret);
        }
        return null;
    }

    @ReactMethod
    public void getIdToken(String appName, Boolean forceRefresh, final Promise promise) {
        Log.d(TAG, "getIdToken");
        FirebaseUser currentUser = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).getCurrentUser();
        if (currentUser == null) {
            promiseNoUser(promise, true);
        } else {
            currentUser.getIdToken(forceRefresh.booleanValue()).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$5xS-oMNp3RW_k15_FffTnsZpg5o
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$getIdToken$30$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$getIdToken$30$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "getIdToken:onComplete:success");
            GetTokenResult getTokenResult = (GetTokenResult) task.getResult();
            Objects.requireNonNull(getTokenResult);
            promise.resolve(getTokenResult.getToken());
            return;
        }
        Exception exception = task.getException();
        Log.e(TAG, "getIdToken:onComplete:failure", exception);
        promiseRejectAuthException(promise, exception);
    }

    @ReactMethod
    public void getIdTokenResult(String appName, Boolean forceRefresh, final Promise promise) {
        Log.d(TAG, "getIdTokenResult");
        FirebaseUser currentUser = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).getCurrentUser();
        if (currentUser == null) {
            promiseNoUser(promise, true);
        } else {
            currentUser.getIdToken(forceRefresh.booleanValue()).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$VnVLJyeUTSUx8kV47LxTiYwwVns
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ReactNativeFirebaseAuthModule.this.lambda$getIdTokenResult$31$ReactNativeFirebaseAuthModule(promise, task);
                }
            });
        }
    }

    public /* synthetic */ void lambda$getIdTokenResult$31$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "getIdTokenResult:onComplete:success");
            GetTokenResult getTokenResult = (GetTokenResult) task.getResult();
            WritableMap createMap = Arguments.createMap();
            Objects.requireNonNull(getTokenResult);
            SharedUtils.mapPutValue("authTime", SharedUtils.timestampToUTC(getTokenResult.getAuthTimestamp()), createMap);
            SharedUtils.mapPutValue("expirationTime", SharedUtils.timestampToUTC(getTokenResult.getExpirationTimestamp()), createMap);
            SharedUtils.mapPutValue("issuedAtTime", SharedUtils.timestampToUTC(getTokenResult.getIssuedAtTimestamp()), createMap);
            SharedUtils.mapPutValue("claims", getTokenResult.getClaims(), createMap);
            SharedUtils.mapPutValue("signInProvider", getTokenResult.getSignInProvider(), createMap);
            SharedUtils.mapPutValue("token", getTokenResult.getToken(), createMap);
            promise.resolve(createMap);
            return;
        }
        Exception exception = task.getException();
        Log.e(TAG, "getIdTokenResult:onComplete:failure", exception);
        promiseRejectAuthException(promise, exception);
    }

    @ReactMethod
    public void fetchSignInMethodsForEmail(String appName, String email, final Promise promise) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        Log.d(TAG, "fetchProvidersForEmail");
        firebaseAuth.fetchSignInMethodsForEmail(email).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$BeOHn7qKJ6l67LQZE1HrHG_52Cc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$fetchSignInMethodsForEmail$32$ReactNativeFirebaseAuthModule(promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$fetchSignInMethodsForEmail$32$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "fetchProvidersForEmail:onComplete:success");
            SignInMethodQueryResult signInMethodQueryResult = (SignInMethodQueryResult) task.getResult();
            Objects.requireNonNull(signInMethodQueryResult);
            List<String> signInMethods = signInMethodQueryResult.getSignInMethods();
            WritableArray createArray = Arguments.createArray();
            if (signInMethods != null) {
                Iterator<String> it = signInMethods.iterator();
                while (it.hasNext()) {
                    createArray.pushString(it.next());
                }
            }
            promise.resolve(createArray);
            return;
        }
        Exception exception = task.getException();
        Log.d(TAG, "fetchProvidersForEmail:onComplete:failure", exception);
        promiseRejectAuthException(promise, exception);
    }

    @ReactMethod
    public void setLanguageCode(String appName, String code) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        if (code == null) {
            firebaseAuth.useAppLanguage();
        } else {
            firebaseAuth.setLanguageCode(code);
        }
    }

    @ReactMethod
    public void setTenantId(String appName, String tenantId) {
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).setTenantId(tenantId);
    }

    @ReactMethod
    public void useDeviceLanguage(String appName) {
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).useAppLanguage();
    }

    @ReactMethod
    public void verifyPasswordResetCode(String appName, String code, final Promise promise) {
        Log.d(TAG, "verifyPasswordResetCode");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).verifyPasswordResetCode(code).addOnCompleteListener(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.auth.-$$Lambda$ReactNativeFirebaseAuthModule$bBB6JkYN5nqq_XsZU_1zi7-RxPg
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseAuthModule.this.lambda$verifyPasswordResetCode$33$ReactNativeFirebaseAuthModule(promise, task);
            }
        });
    }

    public /* synthetic */ void lambda$verifyPasswordResetCode$33$ReactNativeFirebaseAuthModule(Promise promise, Task task) {
        if (task.isSuccessful()) {
            Log.d(TAG, "verifyPasswordResetCode:onComplete:success");
            promise.resolve(task.getResult());
        } else {
            Exception exception = task.getException();
            Log.e(TAG, "verifyPasswordResetCode:onComplete:failure", exception);
            promiseRejectAuthException(promise, exception);
        }
    }

    @ReactMethod
    public void useEmulator(String appName, String host, int port) {
        Log.d(TAG, "useEmulator");
        FirebaseAuth.getInstance(FirebaseApp.getInstance(appName)).useEmulator(host, port);
    }

    private void promiseNoUser(Promise promise, Boolean isError) {
        if (isError.booleanValue()) {
            rejectPromiseWithCodeAndMessage(promise, "no-current-user", "No user currently signed in.");
        } else {
            promise.resolve(null);
        }
    }

    private void promiseWithUser(@Nullable FirebaseUser user, final Promise promise) {
        if (user != null) {
            promise.resolve(firebaseUserToMap(user));
        } else {
            promiseNoUser(promise, true);
        }
    }

    private void promiseWithAuthResult(AuthResult authResult, Promise promise) {
        if (authResult != null && authResult.getUser() != null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap firebaseUserToMap = firebaseUserToMap(authResult.getUser());
            if (authResult.getAdditionalUserInfo() != null) {
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putBoolean("isNewUser", authResult.getAdditionalUserInfo().isNewUser());
                if (authResult.getAdditionalUserInfo().getProfile() != null) {
                    SharedUtils.mapPutValue(Scopes.PROFILE, authResult.getAdditionalUserInfo().getProfile(), createMap2);
                }
                if (authResult.getAdditionalUserInfo().getProviderId() != null) {
                    createMap2.putString("providerId", authResult.getAdditionalUserInfo().getProviderId());
                }
                if (authResult.getAdditionalUserInfo().getUsername() != null) {
                    createMap2.putString("username", authResult.getAdditionalUserInfo().getUsername());
                }
                createMap.putMap("additionalUserInfo", createMap2);
            }
            createMap.putMap("user", firebaseUserToMap);
            promise.resolve(createMap);
            return;
        }
        promiseNoUser(promise, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void promiseRejectAuthException(Promise promise, Exception exception) {
        WritableMap jSError = getJSError(exception);
        rejectPromiseWithCodeAndMessage(promise, jSError.getString("code"), jSError.getString("message"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x010b, code lost:
    
        if (r6.equals("INVALID_CREDENTIAL") == false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WritableMap getJSError(Exception exception) {
        String str;
        FirebaseAuthException firebaseAuthException;
        String str2 = "The user's credential is no longer valid. The user must sign in again.";
        String str3 = "INVALID_EMAIL";
        WritableMap createMap = Arguments.createMap();
        String message = exception.getMessage();
        String str4 = "The email address is badly formatted.";
        try {
            firebaseAuthException = (FirebaseAuthException) exception;
            str = firebaseAuthException.getErrorCode();
        } catch (Exception unused) {
            str = "UNKNOWN";
        }
        try {
            createMap.putString("nativeErrorCode", str);
            str2 = firebaseAuthException.getMessage();
        } catch (Exception unused2) {
            Matcher matcher = Pattern.compile("([A-Z]*_[A-Z]*)").matcher(message);
            if (matcher.find()) {
                char c = 1;
                String trim = matcher.group(1).trim();
                trim.hashCode();
                switch (trim.hashCode()) {
                    case -2127468245:
                        if (trim.equals("USER_TOKEN_EXPIRED")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1971163201:
                        break;
                    case -1112393964:
                        if (trim.equals("INVALID_EMAIL")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1035666916:
                        if (trim.equals("CREDENTIAL_ALREADY_IN_USE")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -333672188:
                        if (trim.equals("OPERATION_NOT_ALLOWED")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -324930558:
                        if (trim.equals("CUSTOM_TOKEN_MISMATCH")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -311841705:
                        if (trim.equals("EMAIL_ALREADY_IN_USE")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -75433118:
                        if (trim.equals("USER_NOT_FOUND")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -49749054:
                        if (trim.equals("USER_MISMATCH")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -40686718:
                        if (trim.equals("WEAK_PASSWORD")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 583750925:
                        if (trim.equals("WRONG_PASSWORD")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 748182870:
                        if (trim.equals("REQUIRES_RECENT_LOGIN")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 864281573:
                        if (trim.equals("ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1072360691:
                        if (trim.equals("INVALID_CUSTOM_TOKEN")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1388786705:
                        if (trim.equals("INVALID_IDENTIFIER")) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1433767024:
                        if (trim.equals("USER_DISABLED")) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1563975629:
                        if (trim.equals("INVALID_USER_TOKEN")) {
                            c = 16;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                    case 16:
                        str = trim;
                        break;
                    case 1:
                        str2 = "The supplied auth credential is malformed or has expired.";
                        str = trim;
                        break;
                    case 2:
                        str2 = "The email address is badly formatted.";
                        str = trim;
                        break;
                    case 3:
                        str2 = "This credential is already associated with a different user account.";
                        str = trim;
                        break;
                    case 4:
                        str2 = "This operation is not allowed. You must enable this service in the console.";
                        str = trim;
                        break;
                    case 5:
                        str2 = "The custom token corresponds to a different audience.";
                        str = trim;
                        break;
                    case 6:
                        str2 = "The email address is already in use by another account.";
                        str = trim;
                        break;
                    case 7:
                        str2 = "There is no user record corresponding to this identifier. The user may have been deleted.";
                        str = trim;
                        break;
                    case '\b':
                        str2 = "The supplied credentials do not correspond to the previously signed in user.";
                        str = trim;
                        break;
                    case '\t':
                        str2 = "The given password is invalid.";
                        str = trim;
                        break;
                    case '\n':
                        str2 = "The password is invalid or the user does not have a password.";
                        str = trim;
                        break;
                    case 11:
                        str2 = "This operation is sensitive and requires recent authentication. Log in again before retrying this request.";
                        str = trim;
                        break;
                    case '\f':
                        str2 = "An account already exists with the same email address but different sign-in credentials. Sign in using a provider associated with this email address.";
                        str = trim;
                        break;
                    case '\r':
                        str2 = "The custom token format is incorrect. Please check the documentation.";
                        str = trim;
                        break;
                    case 14:
                        str = "INVALID_EMAIL";
                        str2 = "The email address is badly formatted.";
                        break;
                    case 15:
                        str2 = "The user account has been disabled by an administrator.";
                        str = trim;
                        break;
                    default:
                        str2 = message;
                        str = trim;
                        break;
                }
            } else {
                str2 = message;
            }
            if (str.equals("UNKNOWN")) {
            }
            str4 = str2;
            str3 = str;
            createMap.putString("code", str3.toLowerCase(Locale.ROOT).replace("error_", "").replace('_', '-'));
            createMap.putString("message", str4);
            createMap.putString("nativeErrorMessage", exception.getMessage());
            return createMap;
        }
        if (str.equals("UNKNOWN")) {
            if (!(exception instanceof FirebaseAuthInvalidCredentialsException)) {
                if (!(exception instanceof FirebaseNetworkException)) {
                    str3 = exception instanceof FirebaseTooManyRequestsException ? "TOO_MANY_REQUESTS" : "NETWORK_REQUEST_FAILED";
                }
                str4 = str2;
            }
            createMap.putString("code", str3.toLowerCase(Locale.ROOT).replace("error_", "").replace('_', '-'));
            createMap.putString("message", str4);
            createMap.putString("nativeErrorMessage", exception.getMessage());
            return createMap;
        }
        str4 = str2;
        str3 = str;
        createMap.putString("code", str3.toLowerCase(Locale.ROOT).replace("error_", "").replace('_', '-'));
        createMap.putString("message", str4);
        createMap.putString("nativeErrorMessage", exception.getMessage());
        return createMap;
    }

    private WritableArray convertProviderData(List<? extends UserInfo> providerData, FirebaseUser user) {
        WritableArray createArray = Arguments.createArray();
        for (UserInfo userInfo : providerData) {
            if (!FirebaseAuthProvider.PROVIDER_ID.equals(userInfo.getProviderId())) {
                WritableMap createMap = Arguments.createMap();
                createMap.putString("providerId", userInfo.getProviderId());
                createMap.putString("uid", userInfo.getUid());
                createMap.putString("displayName", userInfo.getDisplayName());
                Uri photoUrl = userInfo.getPhotoUrl();
                if (photoUrl != null && !"".equals(photoUrl.toString())) {
                    createMap.putString("photoURL", photoUrl.toString());
                } else {
                    createMap.putNull("photoURL");
                }
                String phoneNumber = userInfo.getPhoneNumber();
                if ("phone".equals(userInfo.getProviderId()) && (userInfo.getPhoneNumber() == null || "".equals(userInfo.getPhoneNumber()))) {
                    createMap.putString("phoneNumber", user.getPhoneNumber());
                } else if (phoneNumber != null && !"".equals(phoneNumber)) {
                    createMap.putString("phoneNumber", phoneNumber);
                } else {
                    createMap.putNull("phoneNumber");
                }
                if ("password".equals(userInfo.getProviderId()) && (userInfo.getEmail() == null || "".equals(userInfo.getEmail()))) {
                    createMap.putString("email", userInfo.getUid());
                } else if (userInfo.getEmail() != null && !"".equals(userInfo.getEmail())) {
                    createMap.putString("email", userInfo.getEmail());
                } else {
                    createMap.putNull("email");
                }
                createArray.pushMap(createMap);
            }
        }
        return createArray;
    }

    private WritableMap firebaseUserToMap(FirebaseUser user) {
        WritableMap createMap = Arguments.createMap();
        String uid = user.getUid();
        String email = user.getEmail();
        Uri photoUrl = user.getPhotoUrl();
        String displayName = user.getDisplayName();
        String providerId = user.getProviderId();
        boolean isEmailVerified = user.isEmailVerified();
        String phoneNumber = user.getPhoneNumber();
        String tenantId = user.getTenantId();
        createMap.putString("uid", uid);
        createMap.putString("providerId", providerId);
        createMap.putBoolean("emailVerified", isEmailVerified);
        createMap.putBoolean("isAnonymous", user.isAnonymous());
        if (email != null && !"".equals(email)) {
            createMap.putString("email", email);
        } else {
            createMap.putNull("email");
        }
        if (displayName != null && !"".equals(displayName)) {
            createMap.putString("displayName", displayName);
        } else {
            createMap.putNull("displayName");
        }
        if (photoUrl != null && !"".equals(photoUrl.toString())) {
            createMap.putString("photoURL", photoUrl.toString());
        } else {
            createMap.putNull("photoURL");
        }
        if (phoneNumber != null && !"".equals(phoneNumber)) {
            createMap.putString("phoneNumber", phoneNumber);
        } else {
            createMap.putNull("phoneNumber");
        }
        if (tenantId != null && !"".equals(tenantId)) {
            createMap.putString("tenantId", tenantId);
        } else {
            createMap.putNull("tenantId");
        }
        createMap.putArray("providerData", convertProviderData(user.getProviderData(), user));
        WritableMap createMap2 = Arguments.createMap();
        if (user.getMetadata() != null) {
            createMap2.putDouble("creationTime", r11.getCreationTimestamp());
            createMap2.putDouble("lastSignInTime", r11.getLastSignInTimestamp());
        }
        createMap.putMap("metadata", createMap2);
        return createMap;
    }

    private ActionCodeSettings buildActionCodeSettings(ReadableMap actionCodeSettings) {
        ActionCodeSettings.Builder newBuilder = ActionCodeSettings.newBuilder();
        String string = actionCodeSettings.getString(ImagesContract.URL);
        Objects.requireNonNull(string);
        ActionCodeSettings.Builder url = newBuilder.setUrl(string);
        if (actionCodeSettings.hasKey("handleCodeInApp")) {
            url = url.setHandleCodeInApp(actionCodeSettings.getBoolean("handleCodeInApp"));
        }
        if (actionCodeSettings.hasKey("dynamicLinkDomain")) {
            url = url.setDynamicLinkDomain(actionCodeSettings.getString("dynamicLinkDomain"));
        }
        if (actionCodeSettings.hasKey("android")) {
            ReadableMap map = actionCodeSettings.getMap("android");
            Objects.requireNonNull(map);
            boolean z = map.hasKey("installApp") && map.getBoolean("installApp");
            String string2 = map.hasKey("minimumVersion") ? map.getString("minimumVersion") : null;
            String string3 = map.getString("packageName");
            Objects.requireNonNull(string3);
            url = url.setAndroidPackageName(string3, z, string2);
        }
        if (actionCodeSettings.hasKey("iOS")) {
            String string4 = actionCodeSettings.getMap("iOS").getString("bundleId");
            Objects.requireNonNull(string4);
            url = url.setIOSBundleId(string4);
        }
        return url.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPhoneStateEvent(String appName, String requestKey, String type, WritableMap state) {
        WritableMap createMap = Arguments.createMap();
        ReactNativeFirebaseEventEmitter sharedInstance = ReactNativeFirebaseEventEmitter.getSharedInstance();
        createMap.putString("appName", appName);
        createMap.putString("requestKey", requestKey);
        createMap.putString("type", type);
        createMap.putMap("state", state);
        sharedInstance.sendEvent(new ReactNativeFirebaseEvent("phone_auth_state_changed", createMap, appName));
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        List<FirebaseApp> apps = FirebaseApp.getApps(getReactApplicationContext());
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        Iterator<FirebaseApp> it = apps.iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(FirebaseApp.getInstance(name));
            FirebaseUser currentUser = firebaseAuth.getCurrentUser();
            hashMap2.put(name, firebaseAuth.getLanguageCode());
            if (currentUser != null) {
                hashMap3.put(name, firebaseUserToMap(currentUser));
            }
        }
        hashMap.put("APP_LANGUAGE", hashMap2);
        hashMap.put("APP_USER", hashMap3);
        return hashMap;
    }
}
